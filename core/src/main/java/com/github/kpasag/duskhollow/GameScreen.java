package com.github.kpasag.duskhollow;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.github.kpasag.duskhollow.asset.AssetService;
import com.github.kpasag.duskhollow.asset.MapAssets;
import com.github.kpasag.duskhollow.entity.EntityFactory;
import com.github.kpasag.duskhollow.entity.EntityManager;
import com.github.kpasag.duskhollow.entity.Player;

import java.util.ArrayList;
import java.util.List;

import static com.github.kpasag.duskhollow.DuskHollow.UNIT_SCALE;

/**
 * The main gameplay screen. Loads the map, spawns entities from the map's object layer
 * via the EntityFactory, and runs the per-frame update + render loop.
 *
 * <p>Render order each frame:</p>
 * <ol>
 *   <li>Background tile layers (every tile layer before the "object" layer in Tiled)</li>
 *   <li>All entities, Y-sorted by the EntityManager (player, props, enemies)</li>
 *   <li>Foreground tile layers (every tile layer after the "object" layer in Tiled)</li>
 * </ol>
 *
 * <p>Note: the object layer itself is read for entity spawning but not rendered as tiles.
 * Each tile object becomes a Prop or Player entity, which is what gets drawn.</p>
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class GameScreen extends ScreenAdapter {

    /** Caps delta time to prevent physics/movement breakage on lag spikes. */
    private static final float MAX_DELTA = 1f / 30f;

    private final DuskHollow game;
    private final Batch batch;
    private final AssetService assetService;
    private final Viewport viewport;
    private final OrthographicCamera camera;

    private final OrthogonalTiledMapRenderer mapRenderer;
    private final EntityManager entityManager;
    private final EntityFactory entityFactory;

    private final List<MapLayer> backgroundLayers;
    private final List<MapLayer> foregroundLayers;

    private Player player;
    private float mapWidthWorld;
    private float mapHeightWorld;

    /**
     * Constructs the GameScreen but does not load anything yet. Heavy work happens in show().
     *
     * @param game the main game instance (provides batch, viewport, camera, assets)
     */
    public GameScreen(final DuskHollow game) {
        this.game = game;
        this.assetService = game.getAssetService();
        this.viewport = game.getViewport();
        this.camera = game.getCamera();
        this.batch = game.getBatch();
        this.mapRenderer = new OrthogonalTiledMapRenderer(null, UNIT_SCALE, this.batch);
        this.entityManager = new EntityManager();
        this.entityFactory = new EntityFactory();
        this.backgroundLayers = new ArrayList<>();
        this.foregroundLayers = new ArrayList<>();
    }

    /**
     * Called when this screen becomes active. Loads the map, splits its layers into
     * background and foreground, reads the map size, and spawns all entities defined
     * in the map's object layer.
     */
    @Override
    public void show() {
        this.assetService.load(MapAssets.MAIN);
        final TiledMap map = this.assetService.get(MapAssets.MAIN);
        this.mapRenderer.setMap(map);
        splitMapLayers(map);
        readMapDimensions(map);

        // Clear in case show() is called more than once during a screen lifecycle.
        entityManager.clear();
        this.player = entityFactory.populateFromMap(map, entityManager);
        if (this.player == null) {
            throw new GdxRuntimeException(
                "No object named 'Player' found in the map's object layer. "
                    + "Place a tile object named 'Player' in Tiled to set the spawn point."
            );
        }
    }

    /**
     * Reads the map's pixel dimensions from its properties and converts to world units.
     * Used by the camera clamp so it knows where the map ends.
     *
     * @param map the loaded TiledMap
     */
    private void readMapDimensions(final TiledMap map) {
        final int widthTiles = map.getProperties().get("width", Integer.class);
        final int heightTiles = map.getProperties().get("height", Integer.class);
        final int tileWidthPx = map.getProperties().get("tilewidth", Integer.class);
        final int tileHeightPx = map.getProperties().get("tileheight", Integer.class);
        // Map size in pixels times UNIT_SCALE gives world units.
        // For a 30x20 map with 16px tiles and UNIT_SCALE = 1/16, this is 30 by 20.
        this.mapWidthWorld = widthTiles * tileWidthPx * UNIT_SCALE;
        this.mapHeightWorld = heightTiles * tileHeightPx * UNIT_SCALE;
    }

    /**
     * Splits the map's layers into background (rendered before entities) and foreground
     * (rendered after entities) based on where the "object" layer sits. Layers before the
     * object layer become background; layers after become foreground.
     *
     * @param map the loaded TiledMap
     */
    private void splitMapLayers(final TiledMap map) {
        backgroundLayers.clear();
        foregroundLayers.clear();
        List<MapLayer> currentBucket = backgroundLayers;
        for (MapLayer layer : map.getLayers()) {
            final String name = layer.getName();
            if ("objects".equals(name) || "object".equals(name)) {
                // Switch to foreground bucket. Don't render the object layer; entities
                // spawned from it are drawn through the EntityManager instead.
                currentBucket = foregroundLayers;
                continue;
            }
            // Skip pure-data layers (no tiles to render).
            if (layer.getClass().equals(MapLayer.class)) {
                continue;
            }
            currentBucket.add(layer);
        }
    }

    /**
     * Per-frame update + render. Order matters: update first (so entity positions are
     * current), then update the camera, then render.
     *
     * @param delta seconds elapsed since the last frame
     */
    @Override
    public void render(float delta) {
        delta = Math.min(delta, MAX_DELTA);

        // 1. Update game state
        entityManager.update(delta);

        // 2. Lock camera to the player and clamp it inside the map bounds
        followPlayer();

        // 3. Render
        AnimatedTiledMapTile.updateAnimationBaseTime();
        viewport.apply();
        mapRenderer.setView(camera);

        batch.begin();
        batch.setColor(Color.WHITE);

        for (MapLayer layer : backgroundLayers) {
            mapRenderer.renderMapLayer(layer);
        }

        entityManager.draw(batch);

        batch.setColor(Color.WHITE);
        for (MapLayer layer : foregroundLayers) {
            mapRenderer.renderMapLayer(layer);
        }
        batch.end();
    }

    /**
     * Centers the camera on the player, then clamps it so it doesn't show empty space
     * past the edges of the map.
     */
    private void followPlayer() {
        final float halfViewW = camera.viewportWidth * 0.5f;
        final float halfViewH = camera.viewportHeight * 0.5f;

        final float camX = MathUtils.clamp(player.getX(), halfViewW, mapWidthWorld - halfViewW);
        final float camY = MathUtils.clamp(player.getY(), halfViewH, mapHeightWorld - halfViewH);
        camera.position.set(camX, camY, 0f);
        camera.update();
    }

    @Override
    public void dispose() {
        this.mapRenderer.dispose();
    }
}
