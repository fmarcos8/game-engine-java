package com.engine.core;

public abstract class Layer {
    private final String name;

    public Layer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void onAttach() {}
    public void onDetach() {}
    public void onRender() {}
    public void onUpdate(float dt) {}
    public void onImGui() {}
}
