package com.engine.scene;

public final class Entity {

    private final long id;
    private final Scene scene;
    private String name;
    private boolean active = true;
    private boolean destroyed = false;

    Entity(long id, String name, Scene scene) {
        this.id = id;
        this.name = name;
        this.scene = scene;
    }

    public long getId() {
        return id;
    }

    public Scene getScene() {
        return scene;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public void destroy() {
        scene.destroyEntity(this);
    }

    void markDestroyed() {
        destroyed = true;
    }

    @Override
    public String toString() {
        return "Entity#" + id + "(" + name + ")";
    }
}

