package io.github.mortuusars.horseman.fabric.client.render;

import io.github.mortuusars.horseman.client.HorseStatsTooltip;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;

public class HorseStatsTooltipElement implements HudElement {
    @Override
    public void extractRenderState(@NotNull GuiGraphicsExtractor graphics) {
        HorseStatsTooltip.extract(graphics);
    }
}
