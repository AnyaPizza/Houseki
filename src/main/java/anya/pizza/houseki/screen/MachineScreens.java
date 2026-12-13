package anya.pizza.houseki.screen;

import anya.pizza.houseki.screen.custom.CrusherScreen;
import anya.pizza.houseki.screen.custom.CrusherScreenHandler;
import anya.pizza.houseki.screen.custom.FoundryScreen;
import anya.pizza.houseki.screen.custom.FoundryScreenHandler;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class MachineScreens {
    private MachineScreens() {}

    public static void register(Registry<MenuScreens.ScreenConstructor<?, ?>> registry) {
        MenuScreens.ScreenConstructor<CrusherScreenHandler, CrusherScreen> crusher = CrusherScreen::new;
        MenuScreens.ScreenConstructor<FoundryScreenHandler, FoundryScreen> foundry = FoundryScreen::new;
        Registry.register(registry, BuiltInRegistries.MENU.getKey(ModScreenHandlers.CRUSHER_SCREEN_HANDLER), crusher);
        Registry.register(registry, BuiltInRegistries.MENU.getKey(ModScreenHandlers.FOUNDRY_SCREEN_HANDLER), foundry);
    }
}
