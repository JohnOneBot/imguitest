package com.example.imguitest;

import imgui.ImGui;
import imgui.ImGuiIO;
import imgui.flag.ImGuiCond;
import imgui.gl3.ImGuiImplGl3;
import imgui.glfw.ImGuiImplGlfw;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class ImGuiTestClient implements ClientModInitializer {
    private static final ImGuiImplGlfw IM_GUI_GLFW = new ImGuiImplGlfw();
    private static final ImGuiImplGl3 IM_GUI_GL3 = new ImGuiImplGl3();

    private static boolean initialized;
    private static boolean showMenu;

    @Override
    public void onInitializeClient() {
        KeyToggleTracker toggleTracker = new KeyToggleTracker();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) {
                return;
            }

            initImGuiIfNeeded(client);
            toggleTracker.tick(client);
        });

        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> renderOverlay());
    }

    private static void initImGuiIfNeeded(MinecraftClient client) {
        if (initialized) {
            return;
        }

        ImGui.createContext();
        ImGuiIO io = ImGui.getIO();
        io.setIniFilename(null);
        IM_GUI_GLFW.init(client.getWindow().getHandle(), true);
        IM_GUI_GL3.init("#version 150");
        initialized = true;
    }

    private static void renderOverlay() {
        if (!initialized) {
            return;
        }

        IM_GUI_GLFW.newFrame();
        ImGui.newFrame();

        if (showMenu) {
            ImGui.setNextWindowPos(25, 25, ImGuiCond.Once);
            ImGui.setNextWindowSize(280, 120, ImGuiCond.Once);
            ImGui.begin("ImGui Test Menu");
            ImGui.text("Menu is open.");
            ImGui.text("Press Right Shift to toggle.");
            if (ImGui.button("Close")) {
                showMenu = false;
            }
            ImGui.end();
        }

        ImGui.render();
        IM_GUI_GL3.renderDrawData(ImGui.getDrawData());
    }

    private static final class KeyToggleTracker {
        private boolean lastState;

        private void tick(MinecraftClient client) {
            long handle = client.getWindow().getHandle();
            boolean pressed = GLFW.glfwGetKey(handle, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (pressed && !lastState) {
                showMenu = !showMenu;
            }
            lastState = pressed;
        }
    }
}
