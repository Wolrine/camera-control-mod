package com.wolfine.cameracontrol;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class CameraController {
    private static final float ROTATION_SPEED = 2.0f; // degrees per tick

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                if (CameraControlMod.lookUpKey.isPressed()) {
                    client.player.setPitch(client.player.getPitch() - ROTATION_SPEED);
                }
                if (CameraControlMod.lookDownKey.isPressed()) {
                    client.player.setPitch(client.player.getPitch() + ROTATION_SPEED);
                }
                if (CameraControlMod.lookLeftKey.isPressed()) {
                    client.player.setYaw(client.player.getYaw() - ROTATION_SPEED);
                }
                if (CameraControlMod.lookRightKey.isPressed()) {
                    client.player.setYaw(client.player.getYaw() + ROTATION_SPEED);
                }
            }
        });
    }
}

