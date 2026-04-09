package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.SortedIteratingSystem;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.github.kpasag.duskhollow.DuskHollow;
import com.github.kpasag.duskhollow.asset.AssetService;
import com.github.kpasag.duskhollow.asset.MapAssets;

import java.util.Comparator;

public class RenderSystem extends SortedIteratingSystem implements Disposable {
    private final OrthogonalTiledMapRenderer mapRenderer;
    private final Batch batch;
    private final Viewport viewport;

    public RenderSystem(Batch batch, Viewport viewport, AssetService assetService) {
        super(Family.all(Transform.class, Graphic.class).get(),
            Comparator.comparing(Transform.MAPPER::get));
        this.batch = batch;
        this.viewport = viewport;
        this.mapRenderer = new OrthogonalTiledMapRenderer(null, DuskHollow.UNIT_SCALE, this.batch);
    }

    @Override
    public void update(float deltaTime) {
        this.viewport.apply();
        this.batch.setColor(Color.WHITE);
        this.mapRenderer.setView(this.camera);
        this.mapRenderer.render();

        forceSort();
        super.update(deltaTime);
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {


    }

    public void setMap(TiledMap tiledMap) {
        this.mapRenderer.setMap(tiledMap);

    }

    @Override
    public void dispose() {

    }
}
