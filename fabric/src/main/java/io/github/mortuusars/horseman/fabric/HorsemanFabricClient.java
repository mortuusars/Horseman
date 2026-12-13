package io.github.mortuusars.horseman.fabric;

import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import io.github.mortuusars.horseman.Horseman;
import io.github.mortuusars.horseman.HorsemanClient;
import io.github.mortuusars.horseman.fabric.client.render.HorseStatsTooltipElement;
import io.github.mortuusars.horseman.network.fabric.FabricS2CPacketHandler;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;

public class HorsemanFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HorsemanClient.init();
        FabricS2CPacketHandler.register();

        ConfigScreenFactoryRegistry.INSTANCE.register(Horseman.ID, ConfigurationScreen::new);
        HudElementRegistry.addLast(Horseman.identifier("horse_stats_tooltip"), new HorseStatsTooltipElement());
    }
}
