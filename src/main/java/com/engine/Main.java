package com.engine;

import com.engine.core.Application;
import com.engine.core.Layer;
import com.engine.core.Log;
import com.engine.input.Input;
import com.engine.input.InputLayer;
import com.engine.input.Key;
import com.engine.input.Mouse;
import com.engine.scene.Entity;
import com.engine.scene.GameLayer;
import com.engine.scene.Scene;
import com.engine.scene.SceneManager;

import static org.lwjgl.opengl.GL11.glClearColor;

public class Main {

    static class MenuScene extends Scene {
        private final SceneManager scenes;

        MenuScene(SceneManager scenes) {
            super("Menu");
            this.scenes = scenes;
        }

        @Override
        public void onLoad() {
            glClearColor(0.10f, 0.12f, 0.25f, 1.0f);
            Log.info("Menu: aperte ESPACO para jogar, ESC para sair");
        }

        @Override
        public void onUpdate(float dt) {
            if (Input.isKeyPressed(Key.SPACE)) {
                scenes.load(new LevelScene(scenes));
            }
        }

        @Override
        public void onUnload() {
            Log.info("Menu: descarregado");
        }
    }

    static class LevelScene extends Scene {
        private final SceneManager scenes;
        private float elapsed = 0.0f;
        private boolean destroyedOne = false;
        private boolean spawnedEchoes = false;

        LevelScene(SceneManager scenes) {
            super("Fase 1");
            this.scenes = scenes;
        }

        @Override
        public void onLoad() {
            glClearColor(0.08f, 0.22f, 0.12f, 1.0f);

            createEntity("Jogador");
            createEntity("Inimigo 1");
            createEntity("Inimigo 2");
            createEntity("Inimigo 3");
            createEntity("Moeda");

            Log.info("Fase 1: " + getEntityCount() + " entidades");
            forEachActive(e -> Log.info(" "+ e));
        }

        @Override
        public void onUpdate(float dt) {
            elapsed += dt;

            if (!destroyedOne && elapsed >= 2.0f) {
                destroyedOne = true;
                Entity enemy = findByName("Inimigo 1");
                enemy.destroy();
                Log.info("Destruiu " + enemy + ": agora " + getEntityCount() + " entidades");
                Log.info("findByName(Inimigo 1) = " + findByName("Inimigo 1"));
            }

            if (!spawnedEchoes && elapsed >= 4.0f) {
                spawnedEchoes = true;
                forEachActive(e -> {
                    if (e.getName().startsWith("Inimigo")) {
                        createEntity("Eco de "+ e.getName());
                    }
                });
                Log.info("Ecos criados: agora " + getEntityCount() + " entidades");
            }

            if (elapsed >= 5.0f || Input.isKeyPressed(Key.SPACE)) {
                scenes.load(new MenuScene(scenes));
            }
        }

        @Override
        public void onUnload() {
            Log.info("Fase 1: descarregada com " + getEntityCount() + " entidades");
        }
    }

    static class QuitLayer extends Layer {
        private final Application app;

        QuitLayer(Application app) {
            super("Quit");
            this.app = app;
        }

        @Override
        public void onUpdate(float dt) {
            if (Input.isKeyPressed(Key.ESCAPE)) {
                app.close();
            }
        }
    }

    static void main() {
        Log.info("Engine Iniciando...");

        Application app = new Application("Minha Engine", 1280, 720);

        GameLayer game = new GameLayer();
        SceneManager scenes = game.getScenes();
        scenes.load(new MenuScene(scenes));

        app.pushLayer(new InputLayer(app.getWindow().getHandle()));
        app.pushLayer(new QuitLayer(app));
        app.pushLayer(game);
        app.run();

        Log.info("Engine Encerrada...");

    }
}
