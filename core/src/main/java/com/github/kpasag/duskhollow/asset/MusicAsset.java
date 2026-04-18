package com.github.kpasag.duskhollow.asset;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;

/**
 *  Grabs the music file from the audio folder.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public enum MusicAsset implements Asset<Music> {
    TOWN("Town.mp3");

    private final AssetDescriptor<Music> descriptor;

    MusicAsset(String musicFile) {
        this.descriptor = new AssetDescriptor<>("audio/" + musicFile, Music.class);
    }


    /**
     * Returns a descriptor of what track is loaded.
     * @return a descriptor
     */
    @Override
    public AssetDescriptor<Music> getDescriptor() {
        return descriptor;
    }
}
