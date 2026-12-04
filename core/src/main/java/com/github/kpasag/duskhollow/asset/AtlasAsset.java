package com.github.kpasag.duskhollow.asset;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

/**
 * Finds the objects.atlas file from the graphics folder.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public enum AtlasAsset implements Asset<TextureAtlas> {
    OBJECTS("objects.atlas");

    private final AssetDescriptor<TextureAtlas> descriptor;


    AtlasAsset(String atlasName) {
        this.descriptor = new AssetDescriptor<> ("graphics/" + atlasName, TextureAtlas.class);
    }

    /**
     * Returns a descriptor of the objects.atlas file.
     *
     * @return a descriptor of the objects atlas
     */
    @Override
    public AssetDescriptor<TextureAtlas> getDescriptor() {
        return descriptor;
    }
}
