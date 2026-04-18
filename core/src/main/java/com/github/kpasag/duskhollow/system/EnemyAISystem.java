package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.math.Vector2;
import com.github.kpasag.duskhollow.component.*;

public class EnemyAISystem extends IteratingSystem {
    private static final float ATTACK_RANGE = 1.0f;

    private ImmutableArray<Entity> playerEntity;

    /**
     * Constructs an EnemyAISystem.
     */
    public EnemyAISystem() {
        super(Family.all(EnemyAI.class, Transform.class, Move.class).get());
    }

    /**
     * Finds the player entity and stores it.
     *
     * @param engine the Ashley engine
     */
    @Override
    public void addedToEngine(Engine engine) {
        super.addedToEngine(engine);
        // this gets the player entity because the player is the only one that has
        // the controller component.
        playerEntity = engine.getEntitiesFor(Family.all(Controller.class).get());
    }

    /**
     * Runs once per frame for each enemy entity.
     *
     * @param entity    The enemy entity being processed
     * @param deltaTime The delta time between the last and current frame
     */
    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        if (playerEntity.size() == 0) return;

        Entity player = playerEntity.first();
        Transform playerTransform = Transform.MAPPER.get(player);
        if (playerTransform == null) return;
        Vector2 playerPos = playerTransform.getPosition();

        Transform enemyTransform = Transform.MAPPER.get(entity);
        Vector2 enemyPos = enemyTransform.getPosition();
        Move move = Move.MAPPER.get(entity);
        // gets enemy components
        EnemyAI enemyAI = EnemyAI.MAPPER.get(entity);
        // attacks the player if the player is within range
        enemyAI.decAttackTimer(deltaTime);
        if (playerPos.dst(enemyPos) <= ATTACK_RANGE) {
            move.getDirection().setZero();
            if (enemyAI.canAttack()) {
                enemyAI.resetAttackTimer();
                Life playerLife = Life.MAPPER.get(player);
                Attack enemyAttack = Attack.MAPPER.get(entity);
                if (playerLife != null && enemyAttack != null) {
                    playerLife.addLife(-enemyAttack.getDamage());
                    System.out.println("Enemy dealt " + enemyAttack.getDamage() +
                        " damage. Player HP: " + playerLife.getLife());
                } else {
                    System.out.println("Missing component - Life: " + playerLife +
                        " Attack: " + enemyAttack);

                }
            }
            return;
        }
        // check if player is within aggro, if true go to player
        if (playerPos.dst(enemyPos) <= enemyAI.getAggroRange()) {
            float dx = playerPos.x - enemyPos.x;
            float dy = playerPos.y - enemyPos.y;
            move.getDirection().set(dx, dy).nor();
        } else {
            move.getDirection().setZero();
        }
    }

}
