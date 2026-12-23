package com.engine.input;

import com.engine.core.Layer;

public class InputLayer extends Layer {
    private final long windowHandle;

    public InputLayer(long windowHandle) {
        super("Input");

        this.windowHandle = windowHandle;
    }

    @Override
    public void onAttach() {
        Input.init(windowHandle);
    }

    @Override
    public void onUpdate(float dt) {
        Input.update();
    }
}
