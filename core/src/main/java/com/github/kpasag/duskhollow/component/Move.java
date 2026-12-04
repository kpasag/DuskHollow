package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.gdx.math.Vector2;

/**
 * Stores movement data for an object.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class Move implements Component {
    public static final ComponentMapper<Move> MAPPER = ComponentMapper.getFor(Move.class);

    private float maxSpeed;
    private final Vector2 direction;
    private boolean isRooted;

    /**
     * Constructs the move component.
     *
     * @param maxSpeed the maximum speed
     */
    public Move(float maxSpeed) {
        this.maxSpeed = maxSpeed;
        this.direction = new Vector2();
    }

    /**
     * Gets the maximum speed.
     *
     * @return the maximum speed
     */
    public float getMaxSpeed() {
        return maxSpeed;
    }

    /**
     * Gets the direction.
     *
     * @return the direction
     */
    public Vector2 getDirection() {
        return direction;
    }

    /**
     * Checks if the player is able to move or stuck in place.
     *
     * @return true if stuck, false otherwise
     */
    public boolean isRooted() {
        return isRooted;
    }

    /**
     * Sets whether the enemy is fixed or not.
     *
     * @param rooted true if stuck, false otherwise
     */
    public void setRooted(boolean rooted) {
        this.isRooted = rooted;
    }

}
