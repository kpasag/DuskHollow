package com.github.kpasag.duskhollow.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Holds and updates all entities in the world.
 * Replaces the role of an ECS Engine + RenderSystem combo with plain Java collections.
 *
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class EntityManager {

    private final List<Entity> entities;

    /**
     * Constructs an empty manager.
     */
    public EntityManager() {
        this.entities = new ArrayList<>();
    }

    /**
     * Adds an entity to be updated and drawn each frame.
     *
     * @param entity the entity to add (must not be null)
     */
    public void add(final Entity entity) {
        entities.add(entity);
    }

    /**
     * Removes an entity. Safe to call from outside the update loop.
     * Avoid calling from inside an entity's update() to prevent ConcurrentModificationException.
     *
     * @param entity the entity to remove
     */
    public void remove(final Entity entity) {
        entities.remove(entity);
    }

    /**
     * Removes all entities. Useful when leaving a screen or restarting the game.
     */
    public void clear() {
        entities.clear();
    }

    /**
     * Updates every entity. Called by GameScreen each frame.
     *
     * @param delta seconds elapsed since the last frame
     */
    public void update(final float delta) {
        for (Entity entity : entities) {
            entity.update(delta);
        }
    }

    /**
     * Sorts entities by depth and draws each one. The batch must already be in a begin/end
     * pair when this is called (the caller controls batching so it can interleave entity
     * draws between background and foreground tile layers).
     *
     * @param batch active sprite batch
     */
    public void draw(final Batch batch) {
        Collections.sort(entities);
        batch.setColor(Color.WHITE);
        for (Entity entity : entities) {
            entity.draw(batch);
        }
    }

    /**
     * @return an unmodifiable view of the entity list (read-only access for callers)
     */
    public List<Entity> getEntities() {
        return Collections.unmodifiableList(entities);
    }
}
