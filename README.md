# Game Engine

A lightweight 3D game engine built from scratch in **Java**, using **LWJGL 3** and modern **OpenGL** for rendering. The project follows a classic renderer architecture — display management, VAO/VBO-based model loading, shader programs, and textured mesh rendering — laying the groundwork for a fully featured real-time engine.

## Features

- **Custom Rendering Pipeline** — A hand-built OpenGL renderer that clears the screen, binds vertex array objects, and draws indexed geometry every frame.
- **Window & Display Management** — GLFW-backed window creation with V-Sync, resizable windows, and a manual frame-rate governor (capped at 60 FPS).
- **VAO/VBO Model Loading** — A `Loader` utility that uploads vertex positions, texture coordinates, and index buffers into GPU memory, with full cleanup of allocated VAOs, VBOs, and textures on shutdown.
- **Texture Mapping** — PNG texture loading via STB Image, complete with mipmap generation and configurable texture wrapping/filtering.
- **Shader Program Abstraction** — An extensible `ShaderProgram` base class for loading, compiling, linking, and validating custom GLSL vertex and fragment shaders, with attribute binding built in.
- **Textured Model System** — `RawModel` and `TexturedModel` abstractions that cleanly separate raw GPU geometry from its associated texture data.
- **Game Loop** — A structured main loop (`MainGameLoop`) demonstrating end-to-end usage: loading a model, applying a texture, and rendering it each frame until the window is closed.
- **Immediate-Mode GUI Ready** — Dependencies wired in for **Dear ImGui** (via `imgui-java`), enabling future debug/tooling overlays.
- **Cross-Platform Native Support** — Maven-managed natives for **Windows, macOS, and Linux**, so the engine can build and run across all three major desktop platforms.
- **Structured Logging** — Integrated SLF4J + Logback logging setup for diagnostics and debugging.
- **Unit Testing Scaffold** — JUnit-based test structure included for engine components.

## Technologies Used

| Category | Technology |
|---|---|
| Language | Java 8 |
| Build Tool | Apache Maven |
| Graphics API | OpenGL (via LWJGL 3) |
| Windowing & Input | LWJGL GLFW |
| Math Library | JOML (Java OpenGL Math Library) |
| Image Loading | LWJGL STB (STB Image) |
| Audio | LWJGL OpenAL |
| GUI | Dear ImGui (imgui-java) |
| Logging | SLF4J + Logback |
| Testing | JUnit 4 |
| Shading Language | GLSL (`#version 400 core`) |

## System Requirements

- **Java Development Kit (JDK) 8** or higher
- **Apache Maven** for dependency management and builds
- A **GPU and graphics driver supporting OpenGL 4.0+**
- Supported OS: **Windows**, **macOS**, or **Linux** (native LWJGL/ImGui binaries are bundled for all three)

## Project Structure

```
engine/
├── pom.xml                     # Maven build configuration and dependencies
├── res/                        # Texture and asset resources
└── src/
    ├── main/java/com/rik/
    │   ├── Main.java                     # Application entry point
    │   ├── engineTester/
    │   │   └── MainGameLoop.java         # Core render/update loop
    │   ├── models/
    │   │   ├── RawModel.java             # Raw VAO/vertex data wrapper
    │   │   └── TexturedModel.java        # Model + texture pairing
    │   ├── renderEngine/
    │   │   ├── DisplayManager.java       # GLFW window & frame timing
    │   │   ├── Loader.java               # VAO/VBO/texture loading & cleanup
    │   │   ├── Renderer.java             # OpenGL draw calls
    │   │   └── TextureLoader.java        # PNG texture loading (STB)
    │   ├── shaders/
    │   │   ├── ShaderProgram.java        # Shader compile/link abstraction
    │   │   ├── StaticShader.java         # Concrete static-mesh shader
    │   │   ├── vertexShader.txt          # GLSL vertex shader
    │   │   └── fragmentShader.txt        # GLSL fragment shader
    │   └── textures/
    │       └── ModelTexture.java         # Texture ID wrapper
    └── test/java/com/rik/
        └── AppTest.java                  # Unit tests
```
