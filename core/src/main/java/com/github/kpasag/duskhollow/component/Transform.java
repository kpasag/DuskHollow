package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.gdx.math.Vector2;

/**
 * Stores the position, size, scaling , z-order, and rotation of an object.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class Transform implements Component, Comparable<Transform> {

    /**
     * Mapper for retrieving this component from an object.
     */
    public static final ComponentMapper<Transform> MAPPER =
        ComponentMapper.getFor(Transform.class);

    private final Vector2 position;
    private final int z;
    private final Vector2 size;
    private final Vector2 scaling;
    private float rotationDeg;

    /**
     * Constructs the transform component.
     *
     * @param position the objects position on the map.
     * @param z the z order used for sorting
     * @param size the objects size
     * @param scaling the objects scale factors
     * @param rotationDeg the rotation of the object
     */
    public Transform(
        Vector2 position,
        int z,
        Vector2 size,
        Vector2 scaling,
        float rotationDeg
    ) {
        this.position = position;
        this.z = z;
        this.size = size;
        this.scaling = scaling;
        this.rotationDeg = rotationDeg;
    }

    /**
     * Compares to another object for depth sorting.
     *
     * @param other the object to be compared.
     * @return a negative, zero , or a positive integer
     */
    @Override
    public int compareTo(Transform other) {
        if (this.z != other.z) {
            return Float.compare(this.z, other.z);

        }
        if (this.position.y != other.position.y) {
            return Float.compare(other.position.y, this.position.y);
        }
        return Float.compare(this.position.x, other.position.x);
    }

    /**
     * Gets the objects position.
     *
     * @return the objects position
     */
    public Vector2 getPosition() {
        return position;
    }

    /**
     * Gets the objects size.
     *
     * @return the objects size
     */
    public Vector2 getSize() {
        return size;
    }

    /**
     * Gets the objects scaling factor.
     *
     * @return the objects scaling factor
     */
    public Vector2 getScaling() {
        return scaling;
    }

    /**
     * Gets the objects rotational degrees.
     *
     * @return the objects rotational degree
     */
    public float getRotationDeg() {
        return rotationDeg;
    }

}
