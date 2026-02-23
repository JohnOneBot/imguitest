# ImGui Fabric Example Mod

This is a simple Fabric **client-side** mod for **Minecraft 1.21.11** that embeds Dear ImGui (via `imgui-java`).

## Features

- Initializes ImGui against Minecraft's existing GLFW window and OpenGL context.
- Toggles an ImGui menu with **Right Shift**.
- Renders a small test window and allows closing it via a button.

## Build

```bash
./gradlew build
```

If your environment blocks Maven access, dependency resolution can fail until network access is available.
