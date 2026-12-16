package com.engine.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LayerStack {
    private final List<Layer> layers = new ArrayList<>();

    public void push(Layer layer) {
        layers.add(layer);
        layer.onAttach();
    }

    public void pop(Layer layer) {
        if (layers.remove(layer))
            layer.onDetach();
    }

    public void update(float dt) {
        for (Layer layer: layers) {
            layer.onUpdate(dt);
        }
    }

    public void render() {
        for (Layer layer: layers) {
            layer.onRender();
        }
    }

    public void imgui() {
        for (Layer layer: layers) {
            layer.onImGui();
        }
    }

    public void clear() {
        for (int i = layers.size() - 1; i >= 0; i--) {
            layers.get(i).onDetach();
        }
        layers.clear();
    }


    public List<Layer> getLayers() {
        return Collections.unmodifiableList(layers);
    }
}
