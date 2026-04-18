package com.github.kpasag.duskhollow.asset;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;

/**
 * Grabs the map from the maps folder.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public enum MapAssets implements Asset<TiledMap> {
    MAIN("main.tmx");

    private final AssetDescriptor<TiledMap> descriptor;

    MapAssets(String mapName) {
        TmxMapLoader.Parameters parameters = new TmxMapLoader.Parameters();
        parameters.projectFilePath = "maps/tiled.tiled-project";
        this.descriptor = new AssetDescriptor<>("maps/" + mapName, TiledMap.class);
    }


    /**
     * Returns a descriptor of the map that's loaded.
     *
     * @return a descriptor of the map
     */
    @Override
    public AssetDescriptor<TiledMap> getDescriptor() {
        return this.descriptor;
    }
}
