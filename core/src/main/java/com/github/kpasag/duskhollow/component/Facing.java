package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;

/**
 * Sets where the player should be facing.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class Facing implements Component {
    public static final ComponentMapper<Facing> MAPPER = ComponentMapper.getFor(Facing.class);

    private FacingDirection direction;

    /**
     * Constructs a Facing object with the given direction.
     *
     * @param direction the direction
     */
    public Facing(FacingDirection direction) {
        this.direction = direction;
    }

    /**
     * Gets the facing direction.
     *
     * @return the facing direction
     */
    public FacingDirection getDirection() {
        return direction;
    }

    /**
     * Sets the FacingDirection to the given direction.
     *
     * @param direction the given direction
     */
    public void setDirection(FacingDirection direction) {
        this.direction = direction;
    }

    /**
     * Represents the FacingDirection of the character.
     */
    public enum FacingDirection {
        UP, DOWN, LEFT, RIGHT;

        private final String atlasKey;

        FacingDirection() {
            this.atlasKey = name().toLowerCase();
        }

        public String getAtlasKey() {
            return atlasKey;
        }
    }
}
