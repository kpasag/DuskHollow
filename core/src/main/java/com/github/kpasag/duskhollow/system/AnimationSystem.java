package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureAtlas.AtlasRegion;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.github.kpasag.duskhollow.asset.AssetService;
import com.github.kpasag.duskhollow.asset.AtlasAsset;
import com.github.kpasag.duskhollow.component.Animation2D;
import com.github.kpasag.duskhollow.component.Animation2D.AnimationType;
import com.github.kpasag.duskhollow.component.Facing;
import com.github.kpasag.duskhollow.component.Graphic;

import java.util.HashMap;
import java.util.Map;

/**
 * Handles entity animations.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class AnimationSystem extends IteratingSystem {
    private static final float FRAME_DURATION = 1 / 8f;

    private final AssetService assetService;
    private final Map<CacheKey, Animation<TextureRegion>> animationCache;

    /**
     * Constructs the AnimationSystem with the given assetService.
     *
     * @param assetService the assetService
     */
    public AnimationSystem(final AssetService assetService) {
        super(Family.all(Animation2D.class, Graphic.class, Facing.class).get());
        this.assetService = assetService;
        this.animationCache = new HashMap<>();
    }

    protected void processEntity(Entity entity, float deltaTime) {
        Animation2D animation2D = Animation2D.MAPPER.get(entity);
        Facing.FacingDirection facingDirection = Facing.MAPPER.get(entity).getDirection();
        final float stateTime;
        if (animation2D.isDirty() || facingDirection != animation2D.getDirection()) {
            updateAnimation(animation2D, facingDirection);
            stateTime = 0f;
        } else {
            stateTime = animation2D.incAndGetStateTime(deltaTime);
        }

        Animation<TextureRegion> animation = animation2D.getAnimation();
        animation.setPlayMode(animation2D.getPlayMode());
        TextureRegion keyFrame = animation.getKeyFrame(stateTime);
        Graphic.MAPPER.get(entity).setRegion(keyFrame);
    }

    private void updateAnimation(Animation2D animation2D,
                                 Facing.FacingDirection facingDirection) {
        AtlasAsset atlasAsset = animation2D.getAtlasAsset();
        String atlasKey = animation2D.getAtlasKey();
        AnimationType type = animation2D.getType();
        CacheKey cacheKey = new CacheKey(atlasAsset, atlasKey, type, facingDirection);
        Animation<TextureRegion> animation = animationCache.computeIfAbsent(cacheKey, key -> {
            TextureAtlas textureAtlas = this.assetService.get(atlasAsset);
            String combinedKey = atlasKey + "/" + type.getAtlasKey() + "_" + facingDirection.getAtlasKey();
            Array<AtlasRegion> regions = textureAtlas.findRegions(combinedKey);
            if (regions.isEmpty()) {
                throw new GdxRuntimeException("No regions found for " + key);
            }
            return new Animation<>(FRAME_DURATION, regions);
        });

        animation2D.setAnimation(animation, facingDirection);
    }

    /**
     * Caches and retrieves the animation frames from atlas.
     *
     * @param atlasAsset the atlas asset containing the textures
     * @param atlasKey  the specific name in atlas
     * @param type the type of animation like WALK, IDLE, or ATTACK
     * @param direction the direction where the character is facing
     */
    public record CacheKey(
        AtlasAsset atlasAsset,
        String atlasKey,
        AnimationType type,
        Facing.FacingDirection direction
    ) {

    }
}
