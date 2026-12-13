package io.github.mortuusars.horseman.mixin.switch_inventory;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MouseHandler.class)
public interface MouseHandlerAccessor {
    @Accessor("xpos")
    double horseman$getXpos();

    @Accessor("ypos")
    double horseman$getYpos();
}
