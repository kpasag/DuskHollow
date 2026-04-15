package com.github.kpasag.duskhollow.asset;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;

public enum MapAssets implements Asset<TiledMap> {
    MAIN("Map.tmx");

    private final AssetDescriptor<TiledMap> descriptor;

    MapAssets(String mapName) {
        TmxMapLoader.Parameters parameters = new TmxMapLoader.Parameters();
        parameters.projectFilePath = "Stage/Current/stage.tiled-project";
        this.descriptor = new AssetDescriptor<>("Stage/Current/" + mapName, TiledMap.class);
    }


    @Override
    public AssetDescriptor<TiledMap> getDescriptor() {
        return this.descriptor;
    }
}
