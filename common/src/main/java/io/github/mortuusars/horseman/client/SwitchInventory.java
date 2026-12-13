package io.github.mortuusars.horseman.client;

import io.github.mortuusars.horseman.Config;
import io.github.mortuusars.horseman.Horseman;
import io.github.mortuusars.horseman.mixin.switch_inventory.MouseHandlerAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.sdl.SDLMouse;

public class SwitchInventory {
    public static final WidgetSprites SWITCH_BUTTON_LEFT_SPRITES = new WidgetSprites(
            Horseman.identifier("switch_inventory_button_left"),
            Horseman.identifier("switch_inventory_button_left_disabled"),
            Horseman.identifier("switch_inventory_button_left_highlighted"));

    public static final WidgetSprites SWITCH_BUTTON_RIGHT_SPRITES = new WidgetSprites(
          Horseman.identifier("switch_inventory_button_right"),
          Horseman.identifier("switch_inventory_button_right_disabled"),
          Horseman.identifier("switch_inventory_button_right_highlighted"));

    public static @Nullable Double mouseX, mouseY;

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public static boolean isEnabled() {
        return Config.Client.INVENTORY_SWITCH_ENABLED.get();
    }

    public static void switchToInventory(AbstractContainerScreen<?> screen) {
        if (Minecraft.getInstance().player == null) return;

        double cursorX = ((MouseHandlerAccessor) Minecraft.getInstance().mouseHandler).horseman$getXpos();
        double cursorY = ((MouseHandlerAccessor) Minecraft.getInstance().mouseHandler).horseman$getYpos();

        screen.onClose();
        Minecraft.getInstance().gui.setScreen(new InventoryScreen(Minecraft.getInstance().player));

        // Move cursor to previous position, as setScreen resets it to center every time:
        Minecraft.getInstance().execute(() ->
                SDLMouse.SDL_WarpMouseInWindow(Minecraft.getInstance().getWindow().handle(), (float) cursorX, (float) cursorY)
        );
    }

    public static void switchToMount(Screen screen) {
        if (Minecraft.getInstance().player == null) return;
        // Cannot move cursor like from mount, because screen is opened later due to it being sent from server.
        // So we remember pos here, and set it when screen is initialized.
        mouseX = ((MouseHandlerAccessor) Minecraft.getInstance().mouseHandler).horseman$getXpos();
        mouseY = ((MouseHandlerAccessor) Minecraft.getInstance().mouseHandler).horseman$getYpos();

        screen.onClose();
        Minecraft.getInstance().player.sendOpenInventory();
    }

    public static void restoreMousePosIfNeeded() {
        if (SwitchInventory.mouseX != null && SwitchInventory.mouseY != null) {
            SDLMouse.SDL_WarpMouseInWindow(
                    Minecraft.getInstance().getWindow().handle(), SwitchInventory.mouseX.floatValue(), SwitchInventory.mouseY.floatValue()
            );
            // Clear remembered cursor pos after setting, to not apply it again when not needed:
            SwitchInventory.mouseX = null;
            SwitchInventory.mouseY = null;
        }
    }
}
