package com.engine.scene;

import com.engine.core.Log;

public final class SceneManager {

    private Scene current;
    private Scene pending;

    public void load(Scene scene) {
        pending = scene;
    }

    public Scene getCurrent() {
        return current;
    }

    public void update(float dt) {
        applyPending();
        if (current != null) {
            current.onUpdate(dt);
            current.flushDestroyed();
        }
    }

    public void render() {
        if (current != null) {
            current.onRender();
        }
    }

    public void shutdown() {
        pending = null;
        unloadCurrent();
    }

    private void applyPending() {
        if (pending == null) {
            return;
        }
        unloadCurrent();
        current = pending;
        pending = null;
        Log.info("Cena ativa: " + current.getName());
        current.onLoad();
    }

    private void unloadCurrent() {
        if (current != null) {
            current.onUnload();
            current.clearEntities();
            current = null;
        }
    }
}
