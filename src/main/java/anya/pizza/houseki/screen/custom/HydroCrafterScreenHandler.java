package anya.pizza.houseki.screen.custom;

import anya.pizza.houseki.block.entity.custom.HydroCrafterBlockEntity;
import anya.pizza.houseki.recipe.HydroCrafterRecipeInput;
import anya.pizza.houseki.recipe.ModTypes;
import anya.pizza.houseki.screen.ModScreenHandlers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class HydroCrafterScreenHandler extends AbstractContainerMenu {
    private final Container inventory;
    private final ContainerData propertyDelegate;
    public final HydroCrafterBlockEntity blockEntity;

    public HydroCrafterScreenHandler(int syncId, Inventory playerInventory, BlockPos pos) {
        this(syncId, playerInventory, playerInventory.player.level().getBlockEntity(pos), new SimpleContainerData(5));
    }

    public HydroCrafterScreenHandler(int syncId, Inventory playerInventory, BlockEntity entity, ContainerData data) {
        super(ModScreenHandlers.HYDRO_CRAFTER_SCREEN_HANDLER, syncId);
        this.blockEntity = (entity instanceof HydroCrafterBlockEntity) ? (HydroCrafterBlockEntity) entity : null;
        this.inventory = (entity instanceof Container container) ? container : new SimpleContainer(4);
        checkContainerSize(this.inventory, 4);
        this.propertyDelegate = data;
        this.addSlot(new Slot(inventory, 0, 26, 47, Slot.Section.INPUT)); //Water Slot
        this.addSlot(new Slot(inventory, 1, 81, 24, Slot.Section.INPUT)); //Input 1 Slot
        this.addSlot(new Slot(inventory, 1, 81, 42, Slot.Section.INPUT)); //Input 2 Slot
        this.addSlot(new Slot(inventory, 3, 143, 33, Slot.Section.RESULT) { //Output Slot
            @Override public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });
        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);
        addDataSlots(data);
    }

    public boolean isCrafting() {
        return propertyDelegate.get(4) > 0;
    }

    public int getScaledArrowProgress() {
        int progress = propertyDelegate.get(0);
        int maxProgress = propertyDelegate.get(1);
        int arrowPixelSize = 24;

        return maxProgress > 0 && progress > 0 ? (progress * arrowPixelSize) / maxProgress : 0;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int invSlot) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(invSlot);
        if (slot != null && slot.hasItem()) {
            ItemStack originalStack = slot.getItem();
            newStack = originalStack.copy();
            if (invSlot < inventory.getContainerSize()) {
                if (!moveItemStackTo(originalStack, inventory.getContainerSize(), slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (blockEntity != null && blockEntity.getWaterUse(originalStack) > 0) {
                    if (!moveItemStackTo(originalStack, 0, 3, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (player.level() instanceof ServerLevel serverWorld) {
                    HydroCrafterRecipeInput recipeInput = new HydroCrafterRecipeInput(originalStack);
                    boolean hasHydroCrafterRecipe = serverWorld.recipeAccess()
                            .getRecipeFor(ModTypes.HYDRO_CRAFTER_TYPE, recipeInput, serverWorld)
                            .isPresent();
                    if (hasHydroCrafterRecipe) {
                        if (!moveItemStackTo(originalStack, 1, 0, false)) {
                            return ItemStack.EMPTY;
                        }
                    } else {
                        return ItemStack.EMPTY;
                    }
                } else {
                    return ItemStack.EMPTY;
                }
            }
            if (originalStack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return newStack;
    }

    @Override
    public boolean stillValid(Player player) {
        return inventory.stillValid(player);
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18, Slot.Section.INVENTORY));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142, Slot.Section.HOTBAR));
        }
    }

    public ContainerData getPropertyDelegate() {
        return propertyDelegate;
    }
}