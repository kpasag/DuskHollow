package com.github.kpasag.duskhollow;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.github.kpasag.duskhollow.asset.AssetService;
import com.github.kpasag.duskhollow.asset.MapAssets;
import com.github.kpasag.duskhollow.system.RenderSystem;

import static com.github.kpasag.duskhollow.DuskHollow.UNIT_SCALE;


public class GameScreen extends ScreenAdapter {
    private final DuskHollow game;
    private final Batch batch;
    private final AssetService assetService;
    private final Viewport viewport;
    private final OrthographicCamera camera;

    /*
    Responsible for keeping track Entities
     */
    private final Engine engine;

    private final OrthogonalTiledMapRenderer mapRenderer;

    public GameScreen(DuskHollow game) {
        this.game = game;
        this.assetService = game.getAssetService();
        this.viewport = game.getViewport();
        this.camera = game.getCamera();
        this.batch = game.getBatch();
        this.mapRenderer = new OrthogonalTiledMapRenderer(null, UNIT_SCALE, this.batch);
        this.engine = new Engine();

        this.engine.addSystem(new RenderSystem(this.batch, this.viewport));

    }

    @Override
    public void show() {
        this.assetService.load(MapAssets.MAIN);
        this.engine.getSystem(RenderSystem.class).setMap(this.assetService.get(MapAssets.MAIN));
    }

    /**
     * Cleans up the engine by removing entities.
     */
    @Override
    public void hide() {
        this.engine.removeAllEntities();
    }

    @Override
    public void render(float delta) {
        delta = Math.min(delta, 1 / 30f);
        this.engine.update(delta);
    }

    /**
     * Disposes all disposable systems and map renderer.
     */
    @Override
    public void dispose() {
        for (EntitySystem system : this.engine.getSystems()) {
            if (system instanceof Disposable disposableSystem) {
                disposableSystem.dispose();
            }
        }

        this.mapRenderer.dispose();
    }


}
