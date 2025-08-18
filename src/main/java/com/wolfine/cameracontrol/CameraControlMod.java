package com.wolfine.cameracontrol;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import org.lwjgl.glfw.GLFW;

public class CameraControlMod implements ClientModInitializer {
    public static KeyBinding lookUpKey;
    public static KeyBinding lookDownKey;
    public static KeyBinding lookLeftKey;
    public static KeyBinding lookRightKey;

    @Override
    public void onInitializeClient() {
        lookUpKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cameracontrol.lookup",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UP, // default arrow key ↑
                "category.cameracontrol"
        ));

        lookDownKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cameracontrol.lookdown",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_DOWN,
                "category.cameracontrol"
        ));

        lookLeftKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cameracontrol.lookleft",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT,
                "category.cameracontrol"
        ));

        lookRightKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cameracontrol.lookright",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT,
                "category.cameracontrol"
        ));

        CameraController.register();
    }
}
