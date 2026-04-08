package com.github.kpasag.duskhollow.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * The player character. Reads keyboard input directly each frame and updates its position.
 *
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class Player extends Entity {

    /** Movement speed in world units per second. Tune this to taste. */
    private static final float MOVE_SPEED = 4f;

    /**
     * Constructs the player at the given world position.
     *
     * @param x       starting x in world units
     * @param y       starting y in world units
     * @param width   width in world units
     * @param height  height in world units
     * @param region  sprite region to draw
     */
    public Player(final float x,
                  final float y,
                  final float width,
                  final float height,
                  final TextureRegion region) {
        super(x, y, width, height, region);
    }

    /**
     * Polls keyboard input and applies movement. Diagonal movement is normalized so
     * pressing W+D doesn't move ~1.4x faster than W alone.
     *
     * @param delta seconds elapsed since the last frame
     */
    @Override
    public void update(final float delta) {
        float dx = 0f;
        float dy = 0f;

        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            dy += 1f;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            dy -= 1f;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            dx -= 1f;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            dx += 1f;
        }

        // Normalize so diagonal movement isn't faster than cardinal movement.
        if (dx != 0f && dy != 0f) {
            final float invSqrt2 = 0.7071068f;
            dx *= invSqrt2;
            dy *= invSqrt2;
        }

        position.x += dx * MOVE_SPEED * delta;
        position.y += dy * MOVE_SPEED * delta;
    }
}
