package com.Polarice3.goety_spillage.init;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.apache.commons.lang3.ArrayUtils;
import org.lwjgl.glfw.GLFW;

public class GSKeybindings {
    public static KeyMapping[] keyBindings = new KeyMapping[1];

    public static void init() {
        keyBindings[0] = new KeyMapping("key.goety_spillage.freaky", GLFW.GLFW_KEY_V, "key.goety_spillage.category");
        for (KeyMapping keyBinding : keyBindings) {
            Minecraft.getInstance().options.keyMappings = ArrayUtils.add(Minecraft.getInstance().options.keyMappings, keyBinding);
        }

    }

    public static KeyMapping useFreakyRobes() {
        return keyBindings[0] != null ? keyBindings[0] : null;
    }
}
