package com.github.kpasag.duskhollow.screen;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.github.kpasag.duskhollow.DuskHollow;
import com.github.kpasag.duskhollow.asset.MapAssets;
import com.github.kpasag.duskhollow.asset.SkinAsset;
import com.github.kpasag.duskhollow.audio.AudioService;
import com.github.kpasag.duskhollow.input.GameControllerState;
import com.github.kpasag.duskhollow.input.KeyboardController;
import com.github.kpasag.duskhollow.system.*;
import com.github.kpasag.duskhollow.tiled.TiledAshleyConfigurator;
import com.github.kpasag.duskhollow.tiled.TiledService;
import com.github.kpasag.duskhollow.ui.model.GameViewModel;
import com.github.kpasag.duskhollow.ui.view.GameView;

import java.util.function.Consumer;

/**
 * Loads everything the player needs to be able to experience the game.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 *
 * @version 1.0
 */
public class GameScreen extends ScreenAdapter {
    private final TiledService tiledService;
    private final TiledAshleyConfigurator tiledAshleyConfigurator;
    private final KeyboardController keyboardController;
    private final DuskHollow game;
    private final World physicWorld;
    private final AudioService audioService;
    private final GameViewModel viewModel;
    private final Viewport uiViewport;
    private final Stage stage;
    private final Skin skin;

    /*
    Responsible for keeping track Entities
     */
    private final Engine engine;

    public GameScreen(DuskHollow game) {
        this.game = game;
        this.uiViewport = new FitViewport(320f, 180f);
        this.physicWorld = new World(Vector2.Zero, true);
        this.physicWorld.setAutoClearForces(false);
        this.tiledService = new TiledService(game.getAssetService(), this.physicWorld);
        this.engine = new Engine();
        this.tiledAshleyConfigurator = new TiledAshleyConfigurator(this.engine, game.getAssetService(), physicWorld);
        this.keyboardController = new KeyboardController(GameControllerState.class, engine);
        this.audioService = game.getAudioService();
        this.stage = new Stage(uiViewport, game.getBatch());
        this.viewModel = new GameViewModel(game);
        this.skin = game.getAssetService().get(SkinAsset.DEFAULT);

        this.engine.addSystem(new ControllerSystem());
        this.engine.addSystem(new EnemyAISystem());
        this.engine.addSystem(new PhysicsMoveSystem());
        this.engine.addSystem(new FsmSystem());
        this.engine.addSystem(new FacingSystem());
        this.engine.addSystem(new PhysicSystem(physicWorld, 1 / 60f));
        this.engine.addSystem(new AttackSystem(physicWorld, game.getAudioService(), viewModel));
        this.engine.addSystem(new AnimationSystem(game.getAssetService()));
        this.engine.addSystem(new CameraSystem(game.getCamera()));
        this.engine.addSystem(new RenderSystem(game.getBatch(), game.getViewport(), game.getCamera()));
        this.engine.addSystem(new PhysicDebugRenderSystem(physicWorld, game.getCamera()));

    }

    /**
     * Displays and loads all services for both visual and audio.
     */
    @Override
    public void show() {
        game.setInputProcessors(keyboardController);
        keyboardController.setActiveState(GameControllerState.class);

        this.stage.addActor(new GameView(stage, skin, this.viewModel));

        Consumer<TiledMap> renderConsumer = this.engine.getSystem(RenderSystem.class)::setMap;
        Consumer<TiledMap> cameraConsumer = this.engine.getSystem(CameraSystem.class)::setMap;
        Consumer<TiledMap> audioConsumer = this.audioService::setMap;

        this.tiledService.setMapChangeConsumer(renderConsumer.andThen(cameraConsumer).andThen(audioConsumer));
        this.tiledService.setLoadObjectConsumer(this.tiledAshleyConfigurator::onLoadObject);
        this.tiledService.setLoadTileConsumer(tiledAshleyConfigurator::onLoadTile);


        TiledMap tiledMap = this.tiledService.loadMap(MapAssets.MAIN);
        this.tiledService.setMap(tiledMap);
    }

    /**
     * Cleans up the engine by removing entities.
     */
    @Override
    public void hide() {
        this.engine.removeAllEntities();
    }

    /**
     * Renders the entity's
     *
     * @param delta The time in seconds since the last render.
     */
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
        this.physicWorld.dispose();
    }


}
