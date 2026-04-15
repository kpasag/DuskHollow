package com.github.kpasag.duskhollow.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.github.kpasag.duskhollow.DuskHollow;
import com.github.kpasag.duskhollow.asset.AssetService;
import com.github.kpasag.duskhollow.asset.AtlasAsset;
import com.github.kpasag.duskhollow.asset.MusicAsset;
import com.github.kpasag.duskhollow.asset.SoundAsset;

public class LoadingScreen extends ScreenAdapter {

    private final DuskHollow game;
    private final AssetService assetService;

    public LoadingScreen(DuskHollow game, AssetService assetService) {
        this.game = game;
        this.assetService = assetService;
    }

    @Override
    public void show() {
        for (AtlasAsset atlas : AtlasAsset.values()) {
            assetService.queue(atlas);
        }
        for (SoundAsset sound : SoundAsset.values()) {
            assetService.queue(sound);
        }
    }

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
