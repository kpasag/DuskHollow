package com.github.kpasag.duskhollow.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

/**
 * The base class for every game object that lives in the world (player, enemies, props, etc.).
 * Each entity has a position, size, sprite, and a Y-sort offset for top-down depth sorting.
 *
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public abstract class Entity implements Comparable<Entity> {

    /** The world position in world units (not pixels). */
    protected final Vector2 position;

    /** The size in world units. */
    protected final Vector2 size;

    /** Sprite to draw. May be null if the entity is invisible (e.g. trigger zones). */
    protected TextureRegion region;

    /** Tint color applied during draw. White = no tint. */
    protected final Color color;

    /**
     * Layer index for coarse-grained sort order.
     * Lower z draws first (background), higher z draws last (foreground).
     * Most gameplay entities can leave this at 0; use it sparingly.
     */
    protected int z;

    /**
     * Optional offset added to the y position when sorting only.
     * Useful for sprites whose visual "feet" are not at position.y
     * (e.g. a tall tree trunk should sort by its base, not its top).
     */
    protected float sortOffsetY;

    /**
     * Constructs a new entity.
     *
     * @param x       starting x position in world units
     * @param y       starting y position in world units
     * @param width   width in world units
     * @param height  height in world units
     * @param region  sprite region (may be null)
     */
    protected Entity(final float x,
                     final float y,
                     final float width,
                     final float height,
                     final TextureRegion region) {
        this.position = new Vector2(x, y);
        this.size = new Vector2(width, height);
        this.region = region;
        this.color = new Color(Color.WHITE);
        this.z = 0;
        this.sortOffsetY = 0f;
    }

    /**
     * Per-frame update hook. Subclasses override this to implement movement, AI,
     * animation state changes, etc. Called once per frame by the EntityManager.
     *
     * @param delta seconds elapsed since the last frame
     */
    public abstract void update(float delta);

    /**
     * Draws this entity to the screen using the provided batch.
     * Called once per frame by the EntityManager after entities have been Y-sorted.
     *
     * @param batch active sprite batch (already begun by the caller)
     */
    public void draw(final Batch batch) {
        if (region == null) {
            return;
        }
        batch.setColor(color);
        batch.draw(
            region,
            position.x - size.x * 0.5f,
            position.y - size.y * 0.5f,
            size.x,
            size.y
        );
    }

    /**
     * Compares two entities for sort order. Sort order is:
     *   1. lower z first (background layers before foreground)
     *   2. then higher (y + sortOffsetY) first (entities further "back" before entities in front)
     *   3. then lower x as a stable tiebreaker
     *
     * @param other the other entity to compare against
     * @return negative if this should draw before other, positive if after, 0 if equal
     */
    @Override
    public int compareTo(final Entity other) {
        if (this.z != other.z) {
            return Integer.compare(this.z, other.z);
        }
        final float thisDepth = this.position.y + this.sortOffsetY;
        final float otherDepth = other.position.y + other.sortOffsetY;
        if (thisDepth != otherDepth) {
            return Float.compare(otherDepth, thisDepth);
        }
        return Float.compare(this.position.x, other.position.x);
    }

    public Vector2 getPosition() {
        return position;
    }

    public Vector2 getSize() {
        return size;
    }

    public float getX() {
        return position.x;
    }

    public float getY() {
        return position.y;
    }

    public TextureRegion getRegion() {
        return region;
    }

    public void setRegion(final TextureRegion region) {
        this.region = region;
    }

    public Color getColor() {
        return color;
    }

    public int getZ() {
        return z;
    }

    public void setZ(final int z) {
        this.z = z;
    }
}
