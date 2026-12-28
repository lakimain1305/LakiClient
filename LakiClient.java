package com.lakiclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class LakiClient implements ClientModInitializer {
    private static KeyBinding openGuiKey;
    private static boolean interfaceAnimation = true;

    @Override
    public void onInitializeClient() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.lakiclient.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new LakiScreen());
                } else if (client.currentScreen instanceof LakiScreen) {
                    client.setScreen(null);
                }
            }
        });
    }

    static boolean isInterfaceAnimationEnabled() { return interfaceAnimation; }
    static void toggleInterfaceAnimation() { interfaceAnimation = !interfaceAnimation; }
}
