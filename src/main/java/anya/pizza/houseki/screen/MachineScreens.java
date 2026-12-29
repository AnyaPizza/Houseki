package anya.pizza.houseki.screen;

import anya.pizza.houseki.screen.custom.*;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class MachineScreens {
    private MachineScreens() {}

    public static void register(Registry<MenuScreens.ScreenConstructor<?, ?>> registry) {
        MenuScreens.ScreenConstructor<CrusherScreenHandler, CrusherScreen> crusher = CrusherScreen::new;
        MenuScreens.ScreenConstructor<FoundryScreenHandler, FoundryScreen> foundry = FoundryScreen::new;
        MenuScreens.ScreenConstructor<HydroCrafterScreenHandler, HydroCrafterScreen> hydroCrafter = HydroCrafterScreen::new;
        Registry.register(registry, BuiltInRegistries.MENU.getKey(ModScreenHandlers.CRUSHER_SCREEN_HANDLER), crusher);
        Registry.register(registry, BuiltInRegistries.MENU.getKey(ModScreenHandlers.FOUNDRY_SCREEN_HANDLER), foundry);
        Registry.register(registry, BuiltInRegistries.MENU.getKey(ModScreenHandlers.HYDRO_CRAFTER_SCREEN_HANDLER), hydroCrafter);
    }
}
