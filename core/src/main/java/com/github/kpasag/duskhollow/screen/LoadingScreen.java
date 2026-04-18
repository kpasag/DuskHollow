package com.github.kpasag.duskhollow.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.github.kpasag.duskhollow.DuskHollow;
import com.github.kpasag.duskhollow.asset.*;

/**
 * Loads all the assets to be used in the GameScreen.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 */
public class LoadingScreen extends ScreenAdapter {

    private final DuskHollow game;
    private final AssetService assetService;

    /**
     * Constructs the loading screen for all assets.
     *
     * @param game the game instance
     * @param assetService the service used to queue and load assets
     */
    public LoadingScreen(DuskHollow game, AssetService assetService) {
        this.game = game;
        this.assetService = assetService;
    }

    /**
     * Queues all assets to be loaded
     */
    @Override
    public void show() {
        for (AtlasAsset atlas : AtlasAsset.values()) {
            assetService.queue(atlas);
        }
        assetService.queue(SkinAsset.DEFAULT);
        for (SoundAsset sound : SoundAsset.values()) {
            assetService.queue(sound);
        }
    }

    /**
     * Checks that all assets are loaded then creates the Game Screen.
     *
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        if (this.assetService.update()) {
            Gdx.app.debug("LoadingScreen", "Finished Loading Assets");
            createScreens();
            this.game.removeScreen(this);
            this.dispose();
            this.game.setScreen(GameScreen.class);
        }
    }

    private void createScreens() {
        this.game.addScreen(new GameScreen(this.game));
    }

}
