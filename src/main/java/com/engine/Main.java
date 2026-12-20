package com.engine;

import com.engine.asset.ResourceLoader;
import com.engine.core.Layer;
import com.engine.core.LayerStack;
import com.engine.core.Log;

public class Main {

    static class PrintLayer extends Layer {
        PrintLayer(String name) {
            super(name);
        }

        @Override
        public void onAttach() {
            Log.info(getName() + ": onAttach");
        }

        @Override
        public void onDetach() {
            Log.info(getName() + ": onDetach");
        }

        @Override
        public void onUpdate(float dt) {
            Log.info(getName() + ": onUpdate dt="+ dt);
        }
    }

    static void main() {
        Log.info("Engine iniciando...");
        Log.info("Recurso: "+ ResourceLoader.readText("/shaders/hello.txt").trim());

        LayerStack stack = new LayerStack();
        stack.push(new PrintLayer("Game"));
        stack.push(new PrintLayer("Editor"));

        for (int frame = 1; frame <= 3; frame++) {
            Log.info("--- Frame "+ frame +" ---");
            stack.update(0.016f);
            stack.render();
            stack.imgui();
        }

        stack.clear();
        Log.info("Engine encerrada...");

    }
}
