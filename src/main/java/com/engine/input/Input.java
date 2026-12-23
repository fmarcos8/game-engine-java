package com.engine.input;

import static org.lwjgl.glfw.GLFW.*;

public class Input {

    private static final int KEY_COUNT = GLFW_KEY_LAST + 1;
    private static final int BUTTON_COUNT = GLFW_MOUSE_BUTTON_LAST + 1;

    private static long window;

    private static final boolean[] rawKeys = new boolean[KEY_COUNT];
    private static final boolean[] keysNow = new boolean[KEY_COUNT];
    private static final boolean[] keysPrev = new boolean[KEY_COUNT];

    private static final boolean[] rawButtons = new boolean[BUTTON_COUNT];
    private static final boolean[] buttonsNow = new boolean[BUTTON_COUNT];
    private static final boolean[] buttonsPrev = new boolean[BUTTON_COUNT];

    private static double rawMouseX, rawMouseY;
    private static double mouseX, mouseY;
    private static double mouseDeltaX, mouseDeltaY;

    private static double rawScroll;
    private static double scroll;

    private Input() { }

    public static void init(long windowHandle) {
        window = windowHandle;

        double[] x = new double[1];
        double[] y = new double[1];
        glfwGetCursorPos(window, x, y);
        rawMouseX = mouseX = x[0];
        rawMouseY = mouseY = y[0];

        glfwSetKeyCallback(window, (w, key, scancode, action, mods) -> {
            if (key >= 0 && key < KEY_COUNT) {
                rawKeys[key] = action != GLFW_RELEASE;
            }
        });

        glfwSetMouseButtonCallback(window, (w, button, action, mods) -> {
            if (button >= 0 && button < BUTTON_COUNT) {
                rawButtons[button] = action != GLFW_RELEASE;
            }
        });

        glfwSetCursorPosCallback(window, (w, xpos, ypos) -> {
            rawMouseX = xpos;
            rawMouseY = ypos;
        });

        glfwSetScrollCallback(window, (w, xoffset, yoffset) -> {
            rawScroll += yoffset;
        });
    }

    public static void update() {
        System.arraycopy(keysNow, 0, keysPrev, 0, KEY_COUNT);
        System.arraycopy(rawKeys, 0, keysNow, 0, KEY_COUNT);

        System.arraycopy(buttonsNow, 0, buttonsPrev, 0, BUTTON_COUNT);
        System.arraycopy(rawButtons, 0, buttonsNow, 0, BUTTON_COUNT);

        mouseDeltaX = rawMouseX - mouseX;
        mouseDeltaY = rawMouseY - mouseY;
        mouseX = rawMouseX;
        mouseY = rawMouseY;

        scroll = rawScroll;
        rawScroll = 0.0;
    }

    public static boolean isKeyDown(int key) {
        return inRange(key, KEY_COUNT) && keysNow[key];
    }

    public static boolean isKeyPressed(int key) {
        return inRange(key, KEY_COUNT) && keysNow[key] && !keysPrev[key];
    }

    public static boolean isKeyReleased(int key) {
        return inRange(key, KEY_COUNT) && !keysNow[key] && keysPrev[key];
    }

    public static boolean isMouseButtonDown(int button) {
        return inRange(button, BUTTON_COUNT) && buttonsNow[button];
    }

    public static boolean isMouseButtonPressed(int button) {
        return inRange(button, BUTTON_COUNT) && buttonsNow[button] && !buttonsPrev[button];
    }

    public static boolean isMouseButtonReleased(int button) {
        return inRange(button, BUTTON_COUNT) && !buttonsNow[button] && buttonsPrev[button];
    }

    public static double getMouseX()      { return mouseX; }
    public static double getMouseY()      { return mouseY; }
    public static double getMouseDeltaX() { return mouseDeltaX; }
    public static double getMouseDeltaY() { return mouseDeltaY; }
    public static double getScroll()      { return scroll; }

    public static void setCursorLocked(boolean locked) {
        glfwSetInputMode(window, GLFW_CURSOR, locked ? GLFW_CURSOR_DISABLED : GLFW_CURSOR_NORMAL);
    }

    private static boolean inRange(int index, int size) {
        return index >= 0 && index < size;
    }
}