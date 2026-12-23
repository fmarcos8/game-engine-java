package com.engine.core;

import static org.lwjgl.glfw.GLFW.glfwGetTime;

public class Time {
    private static final float MAX_DELTA = 0.1f;

    private double lastFrameTime;
    private float deltaTime;

    public Time() {
        lastFrameTime = glfwGetTime();
    }

    public void tick() {
        double now = glfwGetTime();
        deltaTime = (float) Math.min(now - lastFrameTime, MAX_DELTA);
        lastFrameTime = now;
    }

    public float getDeltaTime() {
        return deltaTime;
    }

    public double getElapsed() {
        return glfwGetTime();
    }
}
