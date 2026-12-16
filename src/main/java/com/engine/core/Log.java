package com.engine.core;

public final class Log {
    private Log(){}

    public static void info(String message) {
        print("INFO", message);
    }

    public static void warn(String message) {
        print("WARN", message);
    }

    public static void error(String message) {
        System.err.println("[ERROR] "+message);
    }

    private static void print(String level, String message) {
        IO.println("["+level+"] "+message);
    }
}
