package com.github.kpasag.duskhollow.asset;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;


/**
 * Finds the skin.json file from the ui folder.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 */
public enum SkinAsset implements Asset<Skin> {
    DEFAULT("skin.json");

    private final AssetDescriptor<Skin> descriptor;

    SkinAsset(String skinJsonFile) {
        this.descriptor = new AssetDescriptor<>("ui/" + skinJsonFile, Skin.class);
    }

    @Override
    public AssetDescriptor<Skin> getDescriptor() {
        return descriptor;
    }
}
