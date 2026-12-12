package com.example.hitbox;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class HitboxMod implements ClientModInitializer {
    public static boolean enabled = true;
    public static float margin = 0.3f;

    private static KeyBinding reg(String name, int key) {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.hitboxmod." + name, InputUtil.Type.KEYSYM, key, "Hitbox Mod"));
    }

    private static void show(MinecraftClient c) {
        if (c.player != null) {
            c.player.sendMessage(Text.literal("Hitbox: " + (enabled ? "ON" : "OFF")
                    + " +" + String.format("%.1f", margin)), true);
        }
    }

    @Override
    public void onInitializeClient() {
        KeyBinding toggle = reg("toggle", GLFW.GLFW_KEY_H);
        KeyBinding up = reg("up", GLFW.GLFW_KEY_RIGHT_BRACKET);
        KeyBinding down = reg("down", GLFW.GLFW_KEY_LEFT_BRACKET);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggle.wasPressed()) {
                enabled = !enabled;
                show(client);
            }
            while (up.wasPressed()) {
                margin = Math.min(1.0f, Math.round((margin + 0.1f) * 10) / 10f);
                show(client);
            }
            while (down.wasPressed()) {
                margin = Math.max(0.0f, Math.round((margin - 0.1f) * 10) / 10f);
                show(client);
            }
        });
    }
}
