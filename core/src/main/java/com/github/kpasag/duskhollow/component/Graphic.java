package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Stores the visual data for an object
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 *
 * @version 1.0
 */
public class Graphic implements Component {

    /**
     * Mapper for retrieving this component from an object.
     */
    public static final ComponentMapper<Graphic> MAPPER =
        ComponentMapper.getFor(Graphic.class);

    private TextureRegion region;
    private final Color color;

    /**
     * Constructs the graphic component.
     *
     * @param color the color applied when rendered
     * @param region the texture region to be rendered
     */
    public Graphic(Color color, TextureRegion region) {
        this.color = color;
        this.region = region;
    }

    /**
     * Sets the region to be rendered.
     *
     * @param region the texture region to be rendered
     */
    public void setRegion(TextureRegion region) {
        this.region = region;
    }

    /**
     * Gets the region to be rendered.
     *
     * @return the texture region
     */
    public TextureRegion getRegion() {
        return region;
    }

    /**
     * Gets the color to apply to the region.
     *
     * @return the color to apply to the region
     */
    public Color getColor() {
        return color;
    }
}
