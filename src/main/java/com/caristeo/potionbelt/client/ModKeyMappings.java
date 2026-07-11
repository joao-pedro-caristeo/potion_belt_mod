package com.caristeo.potionbelt.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class ModKeyMappings {
    private static final int[] DEFAULTS = {GLFW.GLFW_KEY_Z, GLFW.GLFW_KEY_X, GLFW.GLFW_KEY_C, GLFW.GLFW_KEY_V, GLFW.GLFW_KEY_B};
    public static final KeyMapping[] USE_SLOT = new KeyMapping[5];
    static {
        for (int i = 0; i < 5; i++) USE_SLOT[i] = new KeyMapping("key.potionbelt.use_slot_" + (i + 1), InputConstants.Type.KEYSYM, DEFAULTS[i], "key.categories.potionbelt");
    }
    private ModKeyMappings() {}
}
