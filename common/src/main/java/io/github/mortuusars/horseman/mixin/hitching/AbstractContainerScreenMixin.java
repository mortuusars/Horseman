package io.github.mortuusars.horseman.mixin.hitching;

import io.github.mortuusars.horseman.client.LeadOnHorse;
import io.github.mortuusars.horseman.world.HitchableHorse;
import io.github.mortuusars.horseman.world.menu.LeadSlot;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractMountInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin<T extends AbstractContainerMenu> extends Screen {
    @Shadow @Final protected T menu;
    @Shadow protected int leftPos;
    @Shadow protected int topPos;

    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "extractContents", at = @At("TAIL"))
    private void onExtractContents(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (!((Object) this instanceof AbstractMountInventoryScreen<?> screen)) return;
        if (!(((AbstractMountInventoryScreenAccessor) screen).getMount() instanceof HitchableHorse hitchableHorse)
              || !HitchableHorse.shouldHaveLeadSlot(hitchableHorse)) return;

        for (Slot slot : menu.slots) {
            if (slot instanceof LeadSlot) {
                // Disabled slot overlay
                if (slot.getItem().is(Items.LEAD) && HitchableHorse.isHitched(hitchableHorse)) {
                    graphics.blit(GuiPipeline.TEXTURED, LeadOnHorse.LEAD_SLOT_TEXTURE, leftPos + slot.x - 1, topPos + slot.y - 1,
                          0, 18, 18, 18, 256, 256);
                }
            }
        }
    }
}
