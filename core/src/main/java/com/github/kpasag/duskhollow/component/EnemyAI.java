package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;

/**
 * Handles enemy entities and its behaviour.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class EnemyAI implements Component {
    public static final ComponentMapper<EnemyAI> MAPPER = ComponentMapper.getFor(EnemyAI.class);

    private final float aggroRange;
    private float attackCooldown;
    private float attackTimer;

    /**
     * Constructs an EnemyAI with the given aggro range.
     *
     * @param aggroRange the distance in world units at which the enemy notices the player
     */
    public EnemyAI(float aggroRange) {
        this.aggroRange = aggroRange;
        this.attackCooldown = 1.5f;
        this.attackTimer = 0f;
    }

    /**
     * Gets the aggro range.
     *
     * @return the aggro range in world units
     */
    public float getAggroRange() {
        return aggroRange;
    }

    /**
     * Gets the attack cooldown.
     *
     * @return the attack cooldown in seconds
     */
    public float getAttackCooldown() {
        return attackCooldown;
    }

    /**
     * Gets the current attack timer.
     *
     * @return the attack timer in seconds
     */
    public float getAttackTimer() {
        return attackTimer;
    }

    /**
     * Decreases the attack timer by the given delta.
     *
     * @param delta the time elapsed since the last frame
     */
    public void decAttackTimer(float delta) {
        this.attackTimer = Math.max(0f, this.attackTimer - delta);
    }

    /**
     * Resets the attack timer to the cooldown value.
     */
    public void resetAttackTimer() {
        this.attackTimer = this.attackCooldown;
    }

    /**
     * Checks if the enemy can attack.
     *
     * @return true if the attack timer has reached zero
     */
    public boolean canAttack() {
        return this.attackTimer <= 0f;
    }
}
