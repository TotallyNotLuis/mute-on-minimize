package me.explode.mom;

import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class MuteOnMinimize {

    public static boolean shouldKeepItDown() {
        var client = Minecraft.getInstance();
        return !client.isWindowActive() || GLFW.glfwGetWindowAttrib(client.getWindow().handle(), GLFW.GLFW_ICONIFIED) == GLFW.GLFW_TRUE;
    }
}
