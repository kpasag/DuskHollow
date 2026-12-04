package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.github.kpasag.duskhollow.asset.AtlasAsset;
import com.github.kpasag.duskhollow.component.Facing.FacingDirection;


import java.util.Locale;

/**
 * Handles the 2D animation for the player.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class Animation2D implements Component {
    public static final ComponentMapper<Animation2D> MAPPER = ComponentMapper.getFor(Animation2D.class);

    private final AtlasAsset atlasAsset;
    private final String atlasKey;
    private AnimationType type;
    private FacingDirection direction;
    private Animation.PlayMode playMode;
    private float speed;

    /*
     * Tracks the current time an object has spent in an animation state
     * like walk, idle, attack, etc.
     */
    private float stateTime;

    private Animation<TextureRegion> animation;

    /*
     * Changes to true if any of the instance variable changes.
     */
    private boolean dirty;

    /**
     * Constructs an Animation2D object with the given atlasAsset,
     * atlasKey, type, direction, playMode, and speed.
     *
     * @param atlasAsset the AtlasAsset to use
     * @param atlasKey   the atlasKey to use
     * @param type       the animation type
     * @param playMode   the animation playMode
     * @param speed      the speed of the animation as a float
     */
    public Animation2D(AtlasAsset atlasAsset,
                       String atlasKey,
                       AnimationType type,
                       Animation.PlayMode playMode,
                       float speed) {
        this.atlasAsset = atlasAsset;
        this.atlasKey = atlasKey;
        this.type = type;
        this.direction = null;
        this.playMode = playMode;
        this.speed = speed;
        this.stateTime = 0f;
        this.animation = null;
    }

    /**
     * Sets the current animation with the given animation region and direction.
     *
     * @param animation the animation to set
     * @param direction the direction to set
     */
    public void setAnimation(Animation<TextureRegion> animation,
                             FacingDirection direction) {
        this.animation = animation;
        this.direction = direction;
        this.stateTime = 0f;
        this.dirty = false;
    }

    public FacingDirection getDirection() {
        return direction;
    }

    public Animation<TextureRegion> getAnimation() {
        return animation;
    }

    public AtlasAsset getAtlasAsset() {
        return atlasAsset;
    }

    public String getAtlasKey() {
        return atlasKey;
    }

    public AnimationType getType() {
        return type;
    }

    public void setType(AnimationType type) {
        this.type = type;
        this.dirty = true;

    }

    public Animation.PlayMode getPlayMode() {
        return playMode;
    }

    public void setPlayMode(Animation.PlayMode playMode) {
        this.playMode = playMode;
    }

    public boolean isDirty() {
        return dirty;
    }

    public boolean isFinished() {
        return animation.isAnimationFinished(stateTime);
    }

    public float incAndGetStateTime(float deltaTime) {
        this.stateTime += deltaTime * speed;
        return this.stateTime;
    }

    /**
     * Represents the animation types for the player such as idle, walk, or attack.
     */
    public enum AnimationType {
        IDLE, WALK, ATTACK;

        private final String atlasKey;

        /**
         * Constructs an AnimationType with a lowercase atlasKey.
         */
        AnimationType() {
            this.atlasKey = name().toLowerCase();
        }

        /**
         * Gets the atlasKey.
         *
         * @return the atlasKey as a string
         */
        public String getAtlasKey() {
            return atlasKey;
        }
    }

}
