package com.wolfine.cameracontrol;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public class CameraControlMod implements ClientModInitializer {
    public static KeyBinding keyLookUp;
    public static KeyBinding keyLookDown;
    public static KeyBinding keyLookLeft;
    public static KeyBinding keyLookRight;
    float newPitch;
    float currentYaw;
    float targetYaw;
    float smoothedYaw;

    @Override
    public void onInitializeClient() {
        ModConfig.init();

        keyLookUp = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Look up",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UP, // default arrow key ↑
                "Camera Control"
        ));

        keyLookDown = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Look down",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_DOWN,
                "Camera Control"
        ));

        keyLookLeft = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Look left",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT,
                "Camera Control"
        ));

        keyLookRight = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Look right",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT,
                "Camera Control"
        ));

        // Listen each client tick
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
           if (client.player != null) {
               if (keyLookUp.isPressed()) {
                   newPitch = MathHelper.clamp(client.player.getPitch() - ModConfig.instance.rotationSpeed, -90.0F, 90.0F);
                   client.player.setPitch(newPitch);
               }
               if (keyLookDown.isPressed()) {
                   newPitch = MathHelper.clamp(client.player.getPitch() + ModConfig.instance.rotationSpeed, -90.0F, 90.0F);
                   client.player.setPitch(newPitch);
               }
               if (keyLookLeft.isPressed()) {
                   currentYaw = client.player.getYaw();
                   targetYaw = currentYaw - ModConfig.instance.rotationSpeed;
                   smoothedYaw = MathHelper.lerp(0.2F, currentYaw, targetYaw);
                   client.player.setYaw(smoothedYaw);
               }
               if (keyLookRight.isPressed()) {
                   currentYaw = client.player.getYaw();
                   targetYaw = currentYaw + ModConfig.instance.rotationSpeed;
                   smoothedYaw = MathHelper.lerp(0.2F, currentYaw, targetYaw);
                   client.player.setYaw(smoothedYaw);
               }
           }
        });
    }
}
