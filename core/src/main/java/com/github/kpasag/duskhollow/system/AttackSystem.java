package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.github.kpasag.duskhollow.audio.AudioService;
import com.github.kpasag.duskhollow.component.Attack;
import com.github.kpasag.duskhollow.component.Facing;
import com.github.kpasag.duskhollow.component.Move;
import com.github.kpasag.duskhollow.component.Physic;
import com.github.kpasag.duskhollow.ui.model.GameViewModel;


/**
 * Handles the attack system for the entities.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class AttackSystem extends IteratingSystem {
    private static final Rectangle attackAABB = new Rectangle();
    private static final int BOTTOM_LEFT_VERTEX = 0;
    private static final int TOP_RIGHT_VERTEX = 2;

    private final AudioService audioService;
    private final World world;
    private final Vector2 tmpVertex;
    private Body attackerBody;
    private GameViewModel gameViewModel;

    /**
     * Constructs an AttackSystem with the given audioService and world.
     *
     * @param world        the world to use
     * @param audioService the audio service to use
     * @param viewModel
     */
    public AttackSystem(final World world, final AudioService audioService, GameViewModel viewModel) {
        /*
         * Iterates over any entity with the Attack, Facing, and Physic components.
         */
        super(Family.all(Attack.class, Facing.class, Physic.class).get());
        this.audioService = audioService;
        this.world = world;
        this.tmpVertex = new Vector2();
        this.attackerBody = null;
        this.gameViewModel = viewModel;
    }

    /**
     * Processes the entity for an attack.
     *
     * @param entity    The current Entity being processed
     * @param deltaTime The delta time between the last and current frame
     */
    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        Attack attack = Attack.MAPPER.get(entity);

        if (attack.canAttack()) return;

        if (attack.hasAttackStarted() && attack.getSfx() != null) {
            audioService.playSound(attack.getSfx());
            Move move = Move.MAPPER.get(entity);
            // Roots the entity if they're attacking to prevent issue
            // with walk animation and attack animation
            if (move != null) {
                move.setRooted(true);
            }
        }

        attack.decAttackTimer(deltaTime);
        if (attack.canAttack()) {
            Facing.FacingDirection facingDirection = Facing.MAPPER.get(entity).getDirection();
            attackerBody = Physic.MAPPER.get(entity).getBody();
            PolygonShape attackShape = getAttackFixture(attackerBody, facingDirection);
            updateAttackAABB(attackerBody.getPosition(), attackShape);

            // axis aligned bounding box
            // asks physics world to get all bodies that are
            // in axis aligned bounding box
            world.QueryAABB(this::attackCallback, attackAABB.x, attackAABB.y, attackAABB.width, attackAABB.height);
            Move move = Move.MAPPER.get(entity);
            if (move != null) {
                move.setRooted(false);
            }
        }
    }

    private void updateAttackAABB(Vector2 bodyPosition, PolygonShape attackShape) {
        attackShape.getVertex(BOTTOM_LEFT_VERTEX, tmpVertex);
        tmpVertex.add(bodyPosition);
        attackAABB.setPosition(tmpVertex.x, tmpVertex.y);

        attackShape.getVertex(TOP_RIGHT_VERTEX, tmpVertex);
        tmpVertex.add(bodyPosition);
        attackAABB.setPosition(tmpVertex.x, tmpVertex.y);
    }

    /**
     * Checks if player is attacked or the fixture is attacked.
     *
     * @param fixture the fixture to check
     * @return true if player or fixture is attacked, otherwise false
     */
    private boolean attackCallback(Fixture fixture) {
        Body body = fixture.getBody();
        if (body.equals(attackerBody)) return true;
        if (!(body.getUserData() instanceof Entity entity)) return true;

        gameViewModel.playerDamage(10, body.getPosition().x, body.getPosition().y);
        return false;
    }

    private PolygonShape getAttackFixture(Body body, Facing.FacingDirection facingDirection) {
        Array<Fixture> fixtureList = body.getFixtureList();
        String fixtureName = "attack_sensor_" + facingDirection.getAtlasKey();
        for (Fixture fixture : fixtureList) {
            if (fixtureName.equals(fixture.getUserData())
                && Shape.Type.Polygon.equals(fixture.getShape().getType())) {
                return (PolygonShape) fixture.getShape();
            }
        }

        throw new GdxRuntimeException("Entity has no attack sensor of name " + fixtureName);
    }
}
