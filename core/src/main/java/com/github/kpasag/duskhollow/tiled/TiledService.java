package com.github.kpasag.duskhollow.tiled;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.objects.TiledMapTileMapObject;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.github.kpasag.duskhollow.DuskHollow;
import com.github.kpasag.duskhollow.asset.AssetService;
import com.github.kpasag.duskhollow.asset.MapAssets;

import java.util.function.Consumer;

/**
 * Provides service over the entire Tiled map.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 * @version 1.0
 */
public class TiledService {
    private final AssetService assetService;
    private final World physicWorld;

    private TiledMap currentMap;

    private Consumer<TiledMap> mapChangeConsumer;
    private Consumer<TiledMapTileMapObject> loadObjectConsumer;
    private LoadTileConsumer loadTileConsumer;

    /**
     * Constructs the tiled service.
     *
     * @param assetService the asset handler
     * @param physicWorld the box2D world
     */
    public TiledService(AssetService assetService, World physicWorld) {
        this.assetService = assetService;
        this.mapChangeConsumer = null;
        this.loadObjectConsumer = null;
        this.currentMap = null;
        this.loadTileConsumer = null;
        this.physicWorld = physicWorld;
    }

    /**
     * Loads the map.
     *
     * @param mapAssets the assets within the map file
     * @return the tiled map
     */
    public TiledMap loadMap(MapAssets mapAssets) {
        TiledMap tiledMap = this.assetService.load(mapAssets);
        tiledMap.getProperties().put("mapAsset", mapAssets);
        return tiledMap;
    }

    /**
     * Sets the map.
     *
     * @param map the map to be set
     */
    public void setMap(TiledMap map) {
        if (this.currentMap != null) {
            this.assetService.unload(this.currentMap.getProperties().get("mapAsset", MapAssets.class));
        }

        this.currentMap = map;
        loadMapObjects(map);
        if (this.mapChangeConsumer != null) {
            this.mapChangeConsumer.accept(map);
        }
    }

    /**
     * Loads map objects from the objects layer in the given tiled map.
     *
     * @param tiledMap the tiled map
     */
    public void loadMapObjects(TiledMap tiledMap) {
        for (MapLayer layer : tiledMap.getLayers()) {
            if ("objects".equals(layer.getName())) {
                loadObjectLayer(layer);
            } else if (layer instanceof TiledMapTileLayer tileLayer) {
                loadTileLayer(tileLayer);
            }
        }

        spawnMapBoundary(tiledMap);
    }

    private void spawnMapBoundary(TiledMap tiledMap) {
        Integer width = tiledMap.getProperties().get("width", 0, Integer.class);
        Integer tileWidth = tiledMap.getProperties().get("tilewidth", 0, Integer.class);
        Integer height = tiledMap.getProperties().get("height", 0, Integer.class);
        Integer tileHeight = tiledMap.getProperties().get("tileheight", 0, Integer.class);
        float mapWidth = width * tileWidth * DuskHollow.UNIT_SCALE;
        float mapHeight = height * tileHeight * DuskHollow.UNIT_SCALE;
        float halfWidth = mapWidth * 0.5f;
        float halfHeight = mapHeight * 0.5f;
        float boxThickness = 0.5f;

        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.StaticBody;
        bodyDef.position.setZero();
        bodyDef.fixedRotation = true;
        Body body = physicWorld.createBody(bodyDef);
        body.setUserData("environment");

        // left edge
        PolygonShape shape = new PolygonShape();
        shape.setAsBox(boxThickness, halfHeight, new Vector2(-boxThickness, halfHeight), 0f);
        body.createFixture(shape, 0f).setFriction(0f);
        shape.dispose();
        // right edge
        shape = new PolygonShape();
        shape.setAsBox(boxThickness, halfHeight, new Vector2(mapWidth + boxThickness, halfHeight), 0f);
        body.createFixture(shape, 0f).setFriction(0f);
        shape.dispose();
        // bottom edge
        shape = new PolygonShape();
        shape.setAsBox(halfWidth, boxThickness, new Vector2(halfWidth, -boxThickness), 0f);
        body.createFixture(shape, 0f).setFriction(0f);
        shape.dispose();
        // top edge
        shape = new PolygonShape();
        shape.setAsBox(halfWidth, boxThickness, new Vector2(halfWidth, mapHeight + boxThickness), 0f);
        body.createFixture(shape, 0f).setFriction(0f);
        shape.dispose();
    }


    private void loadTileLayer(TiledMapTileLayer tileLayer) {
        if (loadTileConsumer == null) return;

        for (int y = 0; y < tileLayer.getHeight(); y++) {
            for (int x = 0; x < tileLayer.getWidth(); x++) {
                TiledMapTileLayer.Cell cell = tileLayer.getCell(x, y);
                if (cell == null) continue;

                loadTileConsumer.accept(cell.getTile(), x , y);
            }
        }
    }

    /**
     * Loads the object layer of the given object layer.
     *
     * @param objectLayer the object layer
     */
    public void loadObjectLayer(MapLayer objectLayer) {
        if (loadObjectConsumer == null) {
            return;
        }
        for (MapObject mapObject : objectLayer.getObjects()) {
            if (mapObject instanceof TiledMapTileMapObject tileMapObject) {
                loadObjectConsumer.accept(tileMapObject);
            } else {
                throw new GdxRuntimeException("Unsupported Object: " + mapObject.getClass().getSimpleName());
            }
        }
    }

    /**
     * Sets the mapChangeConsumer.
     *
     * @param mapChangeConsumer the map change consumer
     */
    public void setMapChangeConsumer(Consumer<TiledMap> mapChangeConsumer) {
        this.mapChangeConsumer = mapChangeConsumer;
    }

    /**
     * Sets the loadObjectConsumer.
     *
     * @param loadObjectConsumer the load object consumer
     */
    public void setLoadObjectConsumer(Consumer<TiledMapTileMapObject> loadObjectConsumer) {
        this.loadObjectConsumer = loadObjectConsumer;
    }

    /**
     * Sets the loadTileConsumer
     *
     * @param loadTileConsumer the load tile consumer
     */
    public void setLoadTileConsumer(LoadTileConsumer loadTileConsumer) {
        this.loadTileConsumer = loadTileConsumer;
    }

    /**
     * Blueprint/ lambda for the accept() method.
     */
    @FunctionalInterface
    public interface LoadTileConsumer {
        void accept(TiledMapTile tile, float x , float y);
    }
}
