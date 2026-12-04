package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.github.kpasag.duskhollow.DuskHollow;
import com.github.kpasag.duskhollow.component.CameraFollow;
import com.github.kpasag.duskhollow.component.Transform;

/**
 * System that allows the camera to follow specific entity(player).
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 *
 * @version 1.0
 */
public class CameraSystem extends IteratingSystem {
    public static final float CAM_OFFSET_Y = 1f;
    public static final float CAM_OFFSET_X = 1f;

    private final Camera camera;
    private final Vector2 targetPosition;
    private final float smoothingFactor;
    private float mapWidth;
    private float mapHeight;

    /**
     * Constructs the camera system.
     *
     * @param camera the camera to move
     */
    public CameraSystem(Camera camera) {
        super(Family.all(CameraFollow.class, Transform.class).get());
        this.camera = camera;
        this.targetPosition = new Vector2();
        this.smoothingFactor = 3f;
    }

    /**
     * Updates camera position with smooth following.
     */
    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        Transform transform = Transform.MAPPER.get(entity);
        calcTargetPosition(transform.getPosition());

        float progress = smoothingFactor * deltaTime;
        // interpolation
        float smoothedX = MathUtils.lerp(camera.position.x, this.targetPosition.x, progress);
        float smoothedY = MathUtils.lerp(camera.position.y, this.targetPosition.y, progress);
        camera.position.set(smoothedX, smoothedY, camera.position.z);
    }

    /**
     * Calculates target camera position within map boundaries.
     */
    private void calcTargetPosition(Vector2 entityPosition) {

        float targetX = entityPosition.x + CAM_OFFSET_X;
        float camHalfWidth = camera.viewportWidth * 0.5f;
        if (mapWidth > camHalfWidth) {
            float min = Math.min(camHalfWidth, mapWidth - camHalfWidth);
            float max = Math.max(camHalfWidth, mapWidth - camHalfWidth);
            targetX = MathUtils.clamp(targetX, min, max);
        }

        float targetY = entityPosition.y + CAM_OFFSET_Y;
        float camHalfHeight = camera.viewportHeight * 0.5f;
        if (mapHeight > camHalfHeight) {
            float min = Math.min(camHalfHeight, mapHeight - camHalfHeight);
            float max = Math.max(camHalfHeight, mapHeight - camHalfHeight);
            targetY = MathUtils.clamp(targetY, min, max);
        }
        this.targetPosition.set(targetX, targetY);
    }

    /**
     * Updates the boundaries and moves the camera to the correct position.
     * Updates when the map changes.
     *
     * @param tiledMap the tiled map
     */
    public void setMap(TiledMap tiledMap) {
        Integer width = tiledMap.getProperties().get("width", 0, Integer.class);
        Integer tileWidth = tiledMap.getProperties().get("tilewidth", 0, Integer.class);
        Integer height = tiledMap.getProperties().get("height", 0, Integer.class);
        Integer tileHeight = tiledMap.getProperties().get("tileheight", 0, Integer.class);

        this.mapWidth = width * tileWidth * DuskHollow.UNIT_SCALE;
        this.mapHeight = height * tileHeight * DuskHollow.UNIT_SCALE;

        Entity camEntity = getEntities().first();
        if (camEntity == null) {
            return;
        }

        processEntity(camEntity, 0f);
    }
}
