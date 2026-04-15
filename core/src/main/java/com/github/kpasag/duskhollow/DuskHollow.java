package com.github.kpasag.duskhollow;

import com.badlogic.gdx.*;
import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
import com.badlogic.gdx.graphics.FPSLogger;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.profiling.GLProfiler;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.github.kpasag.duskhollow.asset.AssetService;
import com.github.kpasag.duskhollow.audio.AudioService;
import com.github.kpasag.duskhollow.screen.LoadingScreen;

import java.util.HashMap;
import java.util.Map;

/**
 * Initializes and handles the main game loop.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class DuskHollow extends Game {


    private Batch batch;
    private AssetService assetService;
    private OrthographicCamera camera;
    private Viewport viewport;
    private GLProfiler glProfiler;
    private FPSLogger fpsLogger;
    private InputMultiplexer inputMultiplexer;
    private AudioService audioService;


    private final Map<Class<? extends Screen>, Screen> screenCache = new HashMap<>();

    public static final float WORLD_WIDTH = 16f;
    public static final float WORLD_HEIGHT = 9f;
    public static final float UNIT_SCALE = 1f / 16f;

    /**
     * Creates a new batch, camera, viewport, assetService, profiler, fps logger, and screen.
     */
    @Override
    public void create() {
        Gdx.app.setLogLevel(Application.LOG_DEBUG);
        this.inputMultiplexer = new InputMultiplexer();
        Gdx.input.setInputProcessor(inputMultiplexer);


        this.batch = new SpriteBatch(); // Graphics
        this.camera = new OrthographicCamera();
        this.viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        this.assetService = new AssetService(new InternalFileHandleResolver());
        this.glProfiler = new GLProfiler(Gdx.graphics);
        this.glProfiler.enable();
        this.fpsLogger = new FPSLogger();
        this.audioService = new AudioService(assetService);

        addScreen(new LoadingScreen(this, assetService));
        setScreen(LoadingScreen.class);


    }

    /**
     * Resizes the viewport
     *
     * @param width the new width in pixels
     * @param height the new height in pixels
     */
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
        super.resize(width, height);
    }

    /**
     * Renders the graphics.
     */
    @Override
    public void render() {
        glProfiler.reset();

        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        super.render();
        Gdx.graphics.setTitle("Dusk Hollow - Draw Calls: " + glProfiler.getDrawCalls());
        fpsLogger.log();
    }


    /**
     * Disposes the screen, batch, and assets.
     */
    @Override
    public void dispose() {
        screenCache.values().forEach(Screen::dispose);
        screenCache.clear();

        this.batch.dispose();
        this.assetService.debugDiagnostics();
        this.assetService.dispose();

        super.dispose();
    }

    /**
     * Adds a screen.
     *
     * @param screen the screen to add
     */
    public void addScreen(Screen screen) {
        screenCache.put(screen.getClass(), screen);
    }

    public void removeScreen(Screen screen) {
        screenCache.remove(screen.getClass());
    }

    /**
     * Sets the current screen of the game.
     *
     * @param screenClass the screen to set
     */
    public void setScreen(Class<? extends Screen> screenClass) {
        Screen screen = screenCache.get(screenClass);
        if (screen == null) {
            throw new GdxRuntimeException("Screen " +
                screenClass.getSimpleName() + " not found in cache");
        }
        super.setScreen(screen);
    }


    /**
     * Gets the assetService.
     *
     * @return the assetService
     */
    public AssetService getAssetService() {
        return assetService;
    }

    /**
     * Gets the viewport.
     *
     * @return the viewport
     */
    public Viewport getViewport() {
        return viewport;
    }

    /**
     * Gets the camera.
     *
     * @return the camera
     */
    public OrthographicCamera getCamera() {
        return camera;
    }

    /**
     * Gets the batch.
     *
     * @return the batch
     */
    public Batch getBatch() {
        return batch;
    }

    public void setInputProcessors(InputProcessor... processors) {
        inputMultiplexer.clear();
        if (processors == null) return;

        for (InputProcessor processor : processors) {
            inputMultiplexer.addProcessor(processor);
        }
    }

    public AudioService getAudioService() {
        return audioService;
    }
}
