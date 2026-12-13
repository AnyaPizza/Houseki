package anya.pizza.houseki;

import anya.pizza.houseki.platform.ClientMachineRecipes;
import anya.pizza.houseki.screen.MachineScreens;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = Houseki.MOD_ID, dist = Dist.CLIENT)
public final class HousekiNeoForgeClient {
    public HousekiNeoForgeClient(IEventBus modBus) {
        ClientMachineRecipes.register();
        modBus.addListener(HousekiNeoForgeClient::registerScreens);
    }

    private static void registerScreens(RegisterEvent event) {
        var registry = event.getRegistry(ClientRegistries.MENU_SCREEN);
        if (registry != null) MachineScreens.register(registry);
    }
}
