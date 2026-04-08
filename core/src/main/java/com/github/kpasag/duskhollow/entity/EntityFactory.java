package com.github.kpasag.duskhollow.entity;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.TextureMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.objects.TiledMapTileMapObject;
import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import static com.github.kpasag.duskhollow.DuskHollow.UNIT_SCALE;

/**
 * This is a Factory pattern
 * implementation: the GameScreen hands a MapObject to the factory and gets back the right
 * Entity subclass based on the object's name/properties.
 *
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class EntityFactory {

    /** Name property used in Tiled to mark the player spawn object. */
    private static final String PLAYER_NAME = "Player";

    /**
     * Creates an Entity from a Tiled MapObject. Returns null if the object can't be
     * converted (e.g. it's a plain rectangle with no tile, or it's a marker object that
     * shouldn't spawn anything visible).
     *
     * @param mapObject the Tiled object to convert
     * @return a new Entity, or null if no entity should be spawned
     */
    public Entity create(final MapObject mapObject) {
        // Tile objects (objects with a gid) are the common case for visible map objects.
        if (!(mapObject instanceof TiledMapTileMapObject)) {
            return null;
        }
        final TiledMapTileMapObject tileObject = (TiledMapTileMapObject) mapObject;
        final TiledMapTile tile = tileObject.getTile();
        if (tile == null) {
            return null;
        }

        // For animated tiles, grab the first frame's region for now. The renderer's
        // animated tile support is for tile layers, not entities; full animation support
        // for entities will need its own AnimationController later.
        TextureRegion region = tile.getTextureRegion();
        if (tile instanceof AnimatedTiledMapTile) {
            final AnimatedTiledMapTile animated = (AnimatedTiledMapTile) tile;
            if (animated.getFrameTiles().length > 0) {
                region = animated.getFrameTiles()[0].getTextureRegion();
            }
        }

        // Convert pixel position to world units. Tile objects in Tiled have their origin
        // at the bottom-left of the sprite, which matches libGDX, so no Y flip needed.
        final float worldX = tileObject.getX() * UNIT_SCALE;
        final float worldY = tileObject.getY() * UNIT_SCALE;
        final float worldWidth = region.getRegionWidth() * UNIT_SCALE;
        final float worldHeight = region.getRegionHeight() * UNIT_SCALE;

        // Shift position so it represents the entity's center, not its bottom-left corner.
        // The Entity.draw() method centers the sprite on position, so without this shift
        // every entity would be offset by half a tile down and to the left.
        final float centerX = worldX + worldWidth * 0.5f;
        final float centerY = worldY + worldHeight * 0.5f;

        // Decide which subclass to spawn based on the object's name.
        // Add more cases here as you introduce new entity types.
        final String name = mapObject.getName();
        if (PLAYER_NAME.equals(name)) {
            return new Player(centerX, centerY, worldWidth, worldHeight, region);
        }

        // Default: anything else is a static prop (trees, houses, fountains).
        return new Prop(centerX, centerY, worldWidth, worldHeight, region);
    }

    /**
     * Convenience method to walk a TiledMap's "object" layer and create entities for every
     * object in it. Adds them all to the given EntityManager. Returns the player if one
     * was found in the layer, or null otherwise.
     *
     * @param map     the loaded TiledMap
     * @param manager the entity manager to add entities to
     * @return the spawned Player, or null if no player object was in the map
     */
    public Player populateFromMap(final TiledMap map, final EntityManager manager) {
        Player player = null;
        for (com.badlogic.gdx.maps.MapLayer layer : map.getLayers()) {
            final String layerName = layer.getName();
            if (!"object".equals(layerName) && !"objects".equals(layerName)) {
                continue;
            }
            for (MapObject obj : layer.getObjects()) {
                final Entity entity = create(obj);
                if (entity == null) {
                    continue;
                }
                manager.add(entity);
                if (entity instanceof Player) {
                    player = (Player) entity;
                }
            }
        }
        return player;
    }
}
