package com.github.kpasag.duskhollow.entity;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * A static, non-interactive entity. Used for trees, houses, fountains, and other map
 * decorations placed in Tiled object layers. Props don't move or react to anything; they
 * just exist so they participate in Y-sort rendering with the player and enemies.
 *
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class Prop extends Entity {

    /**
     * Constructs a static prop.
     *
     * @param x       world x in world units
     * @param y       world y in world units
     * @param width   width in world units
     * @param height  height in world units
     * @param region  sprite region to draw
     */
    public Prop(final float x,
                final float y,
                final float width,
                final float height,
                final TextureRegion region) {
        super(x, y, width, height, region);
    }

    /**
     * Props don't update; they're static.
     *
     * @param delta unused
     */
    @Override
    public void update(final float delta) {
        // intentionally empty
    }
}
