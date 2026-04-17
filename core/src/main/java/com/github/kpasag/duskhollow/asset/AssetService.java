package com.github.kpasag.duskhollow.asset;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Disposable;
import com.github.tommyettinger.freetypist.FreeTypistSkinLoader;
import com.ray3k.stripe.FreeTypeSkinLoader;

/**
 * Handles all the assets for the game.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class AssetService implements Disposable {
    private final AssetManager assetManager;

    /**
     * Constructs the AssetService.
     *
     * @param fileHandleResolver
     */
    public AssetService(FileHandleResolver fileHandleResolver) {
        this.assetManager = new AssetManager(fileHandleResolver);
        this.assetManager.setLoader(Skin.class, new FreeTypeSkinLoader(fileHandleResolver));
        this.assetManager.setLoader(TiledMap.class, new TmxMapLoader());
        this.assetManager.setLoader(Skin.class, new FreeTypistSkinLoader(fileHandleResolver));

    }

    /**
     * Loads the assets.
     *
     * @param asset the assets to load
     * @return the descriptor that contains the metadata
     */
    public <T> T load(Asset<T> asset) {
        this.assetManager.load(asset.getDescriptor());
        this.assetManager.finishLoading();
        return this.assetManager.get(asset.getDescriptor());
    }

    /**
     * Queues the asset.
     *
     * @param asset the asset to queue
     */
    public <T> void queue(Asset<T> asset) {
        this.assetManager.load(asset.getDescriptor());
    }

    /**
     * Gets the assets' descriptor that contains the assets' metadata.
     *
     * @param asset the asset to get
     * @return the descriptor that contains the metadata
     */
    public <T> T get(Asset<T> asset) {
        return this.assetManager.get(asset.getDescriptor());
    }

    public <T> void unload(Asset<T> asset) {
        this.assetManager.unload(asset.getDescriptor().fileName);
    }

    /**
     * Updates the AssetManager for a task.
     *
     * @return true if all loading is finished
     */
    public boolean update() {
        return this.assetManager.update();
    }

    /**
     * Sends a diagnostic for AssetService.
     */
    public void debugDiagnostics() {
        // logs any error, first arg is file name, second arg text u want to display
        Gdx.app.debug("AssetService", this.assetManager.getDiagnostics());
    }

    /**
     * Disposes the AssetManager.
     */
    @Override
    public void dispose() {
        this.assetManager.dispose();
    }

}
