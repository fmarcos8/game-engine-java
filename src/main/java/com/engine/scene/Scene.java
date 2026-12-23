package com.engine.scene;

import java.util.*;
import java.util.Iterator;
import java.util.function.Consumer;

public abstract class Scene {
    private final String name;

    private final List<Entity> entities = new ArrayList<>();
    private final Map<Long, Entity> byId = new HashMap<>();
    private long nextId = 1;
    private int aliveCount = 0;
    private boolean hasDestroyed = false;

    protected Scene(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Entity createEntity(String entityName) {
        Entity entity = new Entity(nextId++, entityName, this);
        entities.add(entity);
        byId.put(entity.getId(), entity);
        aliveCount++;
        return entity;
    }

    public void destroyEntity(Entity entity) {
        if (entity.getScene() != this) {
            throw new IllegalArgumentException(entity + " nao pertence a cena " + name);
        }

        if (entity.isDestroyed()) return;

        entity.markDestroyed();
        aliveCount--;
        hasDestroyed = true;
    }

    public Entity getEntity(long id) {
        Entity entity = byId.get(id);
        return (entity == null || entity.isDestroyed()) ? null : entity;
    }

    public Entity findByName(String entityName) {
        for (Entity entity: entities) {
            if (!entity.isDestroyed() && entity.getName().equals(entityName)) {
                return entity;
            }
        }
        return  null;
    }

    public void forEachActive(Consumer<Entity> action) {
        int count = entities.size();
        for (int i = 0; i < count; i++) {
            Entity entity = entities.get(i);
            if (entity.isActive() && !entity.isDestroyed()) {
                action.accept(entity);
            }
        }
    }

    public List<Entity> getEntities() {
        return Collections.unmodifiableList(entities);
    }

    public int getEntityCount() {
        return aliveCount;
    }

    void flushDestroyed() {
        if (!hasDestroyed) {
            return;
        }

        Iterator<Entity> it = entities.iterator();
        while (it.hasNext()) {
            Entity entity = it.next();
            if (entity.isDestroyed()) {
                it.remove();
                byId.remove(entity.getId());
            }
        }
        hasDestroyed = false;
    }

    void clearEntities() {
        for (Entity entity: entities) {
            entity.markDestroyed();
        }
        entities.clear();
        byId.clear();
        aliveCount = 0;
        hasDestroyed = false;
    }

    public void onLoad() { }
    public void onUnload() { }
    public void onUpdate(float dt) { }
    public void onRender() {}
}
