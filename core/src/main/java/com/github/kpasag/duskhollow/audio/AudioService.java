package com.github.kpasag.duskhollow.audio;

import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.MathUtils;
import com.github.kpasag.duskhollow.asset.AssetService;
import com.github.kpasag.duskhollow.asset.MusicAsset;
import com.github.kpasag.duskhollow.asset.SoundAsset;

/**
 * Handles the audio system for the game.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 * @version 1.0
 */
public class AudioService {

    private final AssetService assetService;
    private Music currentMusic;
    private MusicAsset currentMusicAsset;
    private float musicVolume;
    private float soundVolume;

    /**
     * Initializes the audio settings.
     *
     * @param assetService the handler for all assets within the game
     */
    public AudioService(AssetService assetService) {
        this.assetService = assetService;
        this.currentMusic = null;
        this.currentMusicAsset = null;
        this.musicVolume = 0.5f;
        this.soundVolume = 0.33f;
    }

    /**
     * Sets the volume for the Music(BGM).
     * @param musicVolume the music volume
     */
    public void setMusicVolume( float musicVolume) {
        this.musicVolume = MathUtils.clamp(musicVolume, 0f, 1f);
        if (this.currentMusic != null) {
            this.currentMusic.setVolume(musicVolume);
        }
    }

    /**
     * Returns the music volume.
     * @return the music volume
     */
    public float getMusicVolume() {
        return musicVolume;
    }

    /**
     * Sets the volume for the SFX in the game.
     * @param soundVolume the volume for the sfx
     */
    public void setSoundVolume(float soundVolume) {
        this.soundVolume = MathUtils.clamp(soundVolume, 0f, 1f);
    }

    /**
     * Returns the SFX volume.
     * @return the volume for the SFX
     */
    public float getSoundVolume() {
        return soundVolume;
    }

    /**
     * Plays the music.
     * Set by default to play in a continuous loop.
     *
     * @param musicAsset the handler for the music assets.
     */
    public void playMusic(MusicAsset musicAsset) {
        if (this.currentMusicAsset == musicAsset) return;

        if (this.currentMusic != null) {
            this.currentMusic.stop();
            this.assetService.unload(this.currentMusicAsset);
        }

        this.currentMusic = this.assetService.load(musicAsset);
        this.currentMusic.setLooping(true);
        this.currentMusic.setVolume(musicVolume);
        this.currentMusic.play();
        this.currentMusicAsset = musicAsset;
    }

    /**
     * Plays the SFX.
     * @param soundAsset the handler for the sound assets
     */
    public void playSound(SoundAsset soundAsset) {
        this.assetService.get(soundAsset).play(soundVolume);
    }

    /**
     * Checks the map to see if it contains the music properties.
     *
     * @param tiledMap the map the player is on
     */
    public void setMap(TiledMap tiledMap) {
        String musicAssetStr = tiledMap.getProperties().get("music", "", String.class);
        if (musicAssetStr.isBlank()) return;

        MusicAsset musicAsset = MusicAsset.valueOf(musicAssetStr);
        playMusic (musicAsset);
    }
}


