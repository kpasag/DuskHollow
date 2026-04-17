package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

/**
 * Gets the basic physics for both objects and tiles.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class Physic implements Component {
    public static final ComponentMapper<Physic> MAPPER = ComponentMapper.getFor(Physic.class);

    private final Body body;
    private final Vector2 prevPosition;

    /**
     * Creates a physic system for entity's.
     * Tracking the previous position and the colliding box.
     *
     * @param body the colliding box defined in tiled
     * @param prevPosition the entity's last position
     */
    public Physic(Body body, Vector2 prevPosition) {
        this.body = body;
        this.prevPosition = prevPosition;
    }

    /**
     * Gets the body.
     *
     * @returns the body
     */
    public Body getBody(){
        return body;
    }

    /**
     * Gets the previous position.
     *
     * @return the objects previous position
     */
    public Vector2 getPrevPosition() {
        return prevPosition;
    }
}
