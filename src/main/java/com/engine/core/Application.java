package com.engine.core;

import static org.lwjgl.glfw.GLFW.glfwGetTime;
import static org.lwjgl.opengl.GL11.*;

public final class Application {

    private final String title;
    private final Window window;
    private final Time time;
    private final LayerStack layers = new LayerStack();
    private boolean running = true;

    public Application(String title, int width, int height) {
        this.title = title;
        this.window = new Window(title, width, height);
        this.window.create();
        this.time = new Time();
        glClearColor(0.10f, 0.12f, 0.16f, 1.0f);
    }

    public void pushLayer(Layer layer) {
        layers.push(layer);
    }

    public Window getWindow() {
        return window;
    }

    public void close() {
        running = false;
    }

    public void run() {
        int frames = 0;
        double lastFpsTime = time.getElapsed();

        try {
            // descarta o tempo gasto na inicializacao, para o primeiro dt nao ser enorme
            time.tick();

            while (running && !window.shouldClose()) {
                time.tick();
                window.pollEvents();

                layers.update(time.getDeltaTime());

                glClear(GL_COLOR_BUFFER_BIT);
                layers.render();
                layers.imgui();

                window.swapBuffers();

                frames++;
                double now = time.getElapsed();
                if (now - lastFpsTime >= 1.0) {
                    window.setTitle(title + " | " + frames + " FPS");
                    frames = 0;
                    lastFpsTime = now;
                }
            }
        } finally {
            layers.clear();
            window.destroy();
        }
    }
}
