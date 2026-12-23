package com.engine.scene;

import com.engine.core.Layer;

public class GameLayer extends Layer {
    private final SceneManager scenes = new SceneManager();

    public GameLayer() {
        super("Game");
    }

    public SceneManager getScenes() {
        return scenes;
    }

    @Override
    public void onUpdate(float dt) {
        scenes.update(dt);
    }

    @Override
    public void onRender() {
        scenes.render();
    }

    @Override
    public void onDetach() {
        scenes.shutdown();
    }
}
