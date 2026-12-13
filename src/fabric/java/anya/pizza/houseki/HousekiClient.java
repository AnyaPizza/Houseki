package anya.pizza.houseki;

import anya.pizza.houseki.screen.MachineScreens;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;

public class HousekiClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MachineScreens.register(BuiltInClientRegistries.MENU_SCREEN);
    }
}
