package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Disposable;

/**
 * Renders the collision boxes for the tilemap and objects.
 * Used for debugging / testing purposes.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class PhysicDebugRenderSystem extends EntitySystem implements Disposable {
    private final World physicWorld;
    private final Box2DDebugRenderer box2DDebugRenderer;
    private final Camera camera;

    /**
     * Creates the render system for the world.
     *
     * @param physicWorld the Tiled map with collision boxes
     * @param camera The live render of the entire map
     */
    public PhysicDebugRenderSystem(World physicWorld, Camera camera) {
        this.box2DDebugRenderer = new Box2DDebugRenderer();
        this.physicWorld = physicWorld;
        this.camera = camera;
    }

    /**
     * Updates each frame, rendering the collision boxes
     *
     * @param deltaTime the time passed each frame
     */
    @Override
    public void update (float deltaTime) {
        this.box2DDebugRenderer.render(physicWorld, camera.combined);
    }

    /**
     * Disposes of the rendered boxes.
     */
    @Override
    public void dispose() {
        this.box2DDebugRenderer.dispose();
    }
}
