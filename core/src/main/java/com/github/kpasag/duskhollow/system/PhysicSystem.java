package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntityListener;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.World;
import com.github.kpasag.duskhollow.component.Physic;
import com.github.kpasag.duskhollow.component.Transform;

/**
 * Integrates the Box2D system within the ashley ECS
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 * @version 1.0
 */
public class PhysicSystem extends IteratingSystem implements EntityListener {

    private final World world;
    private final float interval;
    private float accumulator;

    /**
     * Initializes a physics system.
     *
     * @param world the game map
     * @param interval the time between physic updates in game
     */
    public PhysicSystem(World world, float interval) {
        super(Family.all(Physic.class, Transform.class).get());
        this.world = world;
        this.interval = interval;
        this.accumulator = 0f;
    }

    /**
     * Updates the physics world with a fixed timestamp.
     *
     * @param deltaTime the time between frames
     */
    @Override
    public void update(float deltaTime) {
        this.accumulator += deltaTime;

        while (this.accumulator >= this.interval) {
            this.accumulator -= this.interval;
            super.update(deltaTime);
            this.world.step(interval, 6, 2);
        }
        world.clearForces();

        float alpha = this.accumulator / this.interval;
        for (int i = 0; i < getEntities().size(); ++i) {
            this.interpolateEntity(getEntities().get(i), alpha);
        }
    }

    private void interpolateEntity(Entity entity, float alpha) {
        Transform transform = Transform.MAPPER.get(entity);
        Physic physic = Physic.MAPPER.get(entity);

        transform.getPosition().set(
            MathUtils.lerp(physic.getPrevPosition().x, physic.getBody().getPosition().x, alpha),
            MathUtils.lerp(physic.getPrevPosition().y, physic.getBody().getPosition().y, alpha)
        );

    }

    /**
     * Processes the object and its position every frame.
     *
     * @param entity the object to be tracked
     * @param deltaTime the time between frames
     */
    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        Physic physic = Physic.MAPPER.get(entity);
        physic.getPrevPosition().set(physic.getBody().getPosition());
    }

    @Override
    public void entityAdded(Entity entity) {

    }

    /**
     * Destroys the Box2D body when the object gets removed.
     *
     * @param entity the object
     */
    @Override
    public void entityRemoved(Entity entity) {
        Physic physic = Physic.MAPPER.get(entity);
        if (physic != null) {
            this.world.destroyBody(physic.getBody());
        }
    }

    /**
     * Starts checking when matching objects appear or disappear.
     *
     * @param engine the game engine the physic system belongs to
     */
    @Override
    public void addedToEngine(Engine engine) {
        super.addedToEngine(engine);
        engine.addEntityListener(getFamily(), this);
    }

    /**
     * Stops checking when matching objects appear or disappear.
     *
     * @param engine the game engine the physic system belongs to
     */
    @Override
    public void removedFromEngine(Engine engine) {
        super.removedFromEngine(engine);
        engine.removeEntityListener(this);
    }
}
