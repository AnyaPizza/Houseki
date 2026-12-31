package anya.pizza.houseki.block.entity.custom;

import anya.pizza.houseki.block.custom.HydroCrafterBlock;
import anya.pizza.houseki.block.entity.ImplementedInventory;
import anya.pizza.houseki.block.entity.ModBlockEntities;
import anya.pizza.houseki.recipe.HydroCrafterRecipe;
import anya.pizza.houseki.recipe.HydroCrafterRecipeInput;
import anya.pizza.houseki.recipe.ModTypes;
import anya.pizza.houseki.screen.MachineMenuProvider;
import anya.pizza.houseki.screen.custom.HydroCrafterScreenHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class HydroCrafterBlockEntity extends BlockEntity implements MachineMenuProvider, ImplementedInventory {
    private final NonNullList<ItemStack> inventory = NonNullList.withSize(4, ItemStack.EMPTY);

    private static final int WATER_SLOT = 0;
    private static final int INPUT_SLOT = 1;
    private static final int INPUT2_SLOT = 2;
    private static final int OUTPUT_SLOT = 3;
    protected final ContainerData propertyDelegate;
    private int progress = 0;
    private int maxProgress = HydroCrafterRecipe.DEFAULT_H_CRAFTING_TIME;
    private int waterUse = 0;
    private int maxWaterUse = 0;
    private final int lastValidWaterUse = 0;
    private boolean isCrafting = false;
    private ItemStack lastInput = ItemStack.EMPTY;

    public HydroCrafterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.HYDRO_CRAFTER_BE, pos, state);
        this.propertyDelegate = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> progress;
                    case 1 -> maxProgress;
                    case 2 -> waterUse > 0 ? waterUse : lastValidWaterUse;
                    case 3 -> maxWaterUse;
                    case 4 -> isCrafting ? 1 : 0;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> progress = value;
                    case 1 -> maxProgress = value;
                    case 2 -> waterUse = value;
                    case 3 -> maxWaterUse = value;
                }
            }

            @Override
            public int getCount() {
                return 5;
            }
        };
    }

    //TEMP INPUT TILL GET WATER TANK FIGURED OUT
    public int getWaterUse(ItemStack fuel) {
        return fuel.is(Items.WATER_BUCKET) ? 1600 : 0;
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayer serverPlayerEntity) {
        return this.worldPosition;
    }

    @Override
    public @Nullable Component getDisplayName() {
        return Component.translatable("gui.houseki.hydro_crafter");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int syncId, @Nullable Inventory playerInventory, @Nullable Player player) {
        return new HydroCrafterScreenHandler(syncId, playerInventory, this, propertyDelegate);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState oldState) {
        assert level != null;
        if (level != null) {
            Containers.dropContents(level, pos, this);
        }
        super.preRemoveSideEffects(pos, oldState);
    }

    @Override
    protected void saveAdditional(ValueOutput view) {
        super.saveAdditional(view);
        ContainerHelper.saveAllItems(view, inventory);
        view.putInt("progress", progress);
        view.putInt("max_progress", maxProgress);
        view.putInt("water_use", waterUse);
        view.putInt("max_water_use", maxWaterUse);
    }

    @Override
    protected void loadAdditional(ValueInput view) {
        super.loadAdditional(view);
        ContainerHelper.loadAllItems(view, inventory);
        progress = view.getIntOr("progress", 0);
        maxProgress = view.getIntOr("max_progress", 0);
        waterUse = view.getIntOr("water_use", 0);
        maxWaterUse = view.getIntOr("max_water_use", 0);
    }

    public void tick(Level world, BlockPos pos, BlockState state) {
        if (world.isClientSide()) return;
        boolean dirty = false;
        ItemStack input = inventory.getFirst();
        if (!ItemStack.isSameItemSameComponents(input, lastInput)) {
            lastInput = input.copy();
            updateMaxProgress(world);
            if (progress > 0 && !canCraft()) {
                progress = 0;
                dirty = true;
            }
        }

        if (waterUse > 0) {
            waterUse--;
            dirty = true;
        } else if (canCraft()) {
            ItemStack waterStack = inventory.get(WATER_SLOT);
            int waterVal = getWaterUse(waterStack);
            if (waterVal > 0) {
                waterUse = maxWaterUse = waterVal;
                waterStack.shrink(1);
                dirty = true;
            }
        }

        boolean canCraftNow = waterUse > 0 && canCraft();
        isCrafting = canCraftNow || (waterUse > 0 && progress > 0);
        world.setBlockAndUpdate(pos, state.setValue(HydroCrafterBlock.LIT, waterUse > 0));
        if (canCraftNow) {
            progress++;
            dirty = true;
            if (progress >= maxProgress) {
                craftItem();
                progress = 0;
            }
        }
        if (dirty) setChanged(world, pos, state);
    }

    private void updateMaxProgress(Level world) {
        Optional<RecipeHolder<HydroCrafterRecipe>> recipe = getCurrentRecipe();
        maxProgress = recipe.map(entry -> entry.value().hCraftingTime())
                .orElse(HydroCrafterRecipe.DEFAULT_H_CRAFTING_TIME);
    }

    private boolean canCraft() {
        Optional<RecipeHolder<HydroCrafterRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return false;
        HydroCrafterRecipe hydroCrafterRecipe = recipe.get().value();
        ItemStack output = hydroCrafterRecipe.getResult(null);

        return canInsertIntoSlot(OUTPUT_SLOT, output);
    }

    private boolean canInsertIntoSlot(int slot, ItemStack stack) {
        if (stack.isEmpty()) return true;
        ItemStack slotStack = inventory.get(slot);
        int maxCount = slotStack.isEmpty() ? stack.getMaxStackSize() : slotStack.getMaxStackSize();
        return (slotStack.isEmpty() || ItemStack.isSameItemSameComponents(slotStack, stack))
                && slotStack.getCount() + stack.getCount() <= maxCount;
    }

    public void craftItem() {
        Optional<RecipeHolder<HydroCrafterRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return;
        HydroCrafterRecipe hydroCrafterRecipe = recipe.get().value();
        insertOrIncrement(OUTPUT_SLOT, hydroCrafterRecipe.getResult(null));
        inventory.get(INPUT_SLOT).shrink(1);
        inventory.get(INPUT2_SLOT).shrink(1);
    }

    private void insertOrIncrement(int slot, ItemStack result) {
        if (result.isEmpty()) return;
        ItemStack slotStack = inventory.get(slot);
        if (slotStack.isEmpty()) {
            inventory.set(slot, result);
        } else {
            slotStack.grow(result.getCount());
        }
    }

    private Optional<RecipeHolder<HydroCrafterRecipe>> getCurrentRecipe() {
        Level level = this.getLevel();
        if (!(level instanceof ServerLevel serverlevel)) {
            return Optional.empty();
        }

        return serverlevel.recipeAccess()
                .getRecipeFor(ModTypes.HYDRO_CRAFTER_TYPE, new HydroCrafterRecipeInput(inventory.getFirst()), level);
    }

    @Override
    public int @NonNull [] getSlotsForFace(@NonNull Direction side) {
        return side == Direction.DOWN ? new int[]{OUTPUT_SLOT} : new int[]{INPUT_SLOT, INPUT2_SLOT, WATER_SLOT};
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, @NonNull ItemStack stack, @Nullable Direction side) {
        if (slot == WATER_SLOT) return getWaterUse(stack) > 0;
        if (slot == INPUT_SLOT) {
            Level level = getLevel();
            if (level instanceof ServerLevel serverlevel) {
                return serverlevel.recipeAccess()
                        .getRecipeFor(ModTypes.HYDRO_CRAFTER_TYPE, new HydroCrafterRecipeInput(stack), level)
                        .isPresent();
            }
            return false;
        }
        if (slot == INPUT2_SLOT) {
            Level level = getLevel();
            if (level instanceof ServerLevel serverlevel) {
                return serverlevel.recipeAccess()
                        .getRecipeFor(ModTypes.HYDRO_CRAFTER_TYPE, new HydroCrafterRecipeInput(stack), level)
                        .isPresent();
            }
            return false;
        }
        return false;
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, @NonNull ItemStack stack, @NonNull Direction side) {
        return slot == OUTPUT_SLOT;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public boolean stillValid(@NonNull Player player) {
        return level != null
                && level.getBlockEntity(worldPosition) == this
                && player.distanceToSqr(
                        worldPosition.getX() + 0.5,
                        worldPosition.getY() + 0.5,
                        worldPosition.getZ() + 0.5
        ) <= 4.5 * 4.5;
    }

    @Override
    public void clearContent() {
        inventory.clear();
        setChanged();
    }
}
