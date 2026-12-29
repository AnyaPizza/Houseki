package anya.pizza.houseki.screen;

import anya.pizza.houseki.Houseki;
import anya.pizza.houseki.screen.custom.CrusherScreenHandler;
import anya.pizza.houseki.screen.custom.FoundryScreenHandler;
import anya.pizza.houseki.screen.custom.HydroCrafterScreenHandler;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.minecraft.world.inventory.MenuType;
import net.minecraft.resources.Identifier;

public class ModScreenHandlers {
    public static final MenuType<CrusherScreenHandler> CRUSHER_SCREEN_HANDLER =
            Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "crusher"),
                 IMenuTypeExtension.create((id, inventory, buffer) -> new CrusherScreenHandler(id, inventory, buffer.readBlockPos())));

    public static final MenuType<FoundryScreenHandler> FOUNDRY_SCREEN_HANDLER =
            Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "foundry_screen_handler"),
                    IMenuTypeExtension.create((id, inventory, buffer) -> new FoundryScreenHandler(id, inventory, buffer.readBlockPos())));

    public static final MenuType<HydroCrafterScreenHandler> HYDRO_CRAFTER_SCREEN_HANDLER =
            Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(Houseki.MOD_ID, "hydro_crafter_screen_handler"),
                    IMenuTypeExtension.create((id, inventory, buffer) -> new HydroCrafterScreenHandler(id, inventory, buffer.readBlockPos())));

    public static void registerScreenHandlers() {
        Houseki.LOGGER.info("Registering Screen Handlers for " + Houseki.MOD_ID);
    }
}