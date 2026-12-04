package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.gdx.math.MathUtils;
import com.github.kpasag.duskhollow.asset.SoundAsset;

/**
 * Handles the attack component.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 *
 * @version 1.0
 */
public class Attack implements Component {
    public static final ComponentMapper<Attack> MAPPER = ComponentMapper.getFor(Attack.class);

    private float damage;
    private float damageDelay;
    private float attackTimer;
    private SoundAsset sfx;

    /**
     * Constructs an Attack with the given damage, damageDelay, and sfx.
     *
     * @param damage      the damage to deal as a float
     * @param damageDelay the amount of delay till damage lands as a float
     * @param sfx         the sound effect to play as a SoundAsset
     */
    public Attack(float damage, float damageDelay, SoundAsset sfx) {
        this.damage = damage;
        this.damageDelay = damageDelay;
        this.sfx = sfx;
        this.attackTimer = 0f;
    }

    /**
     * Checks whether the entity can attack using the attackTimer which handles
     * if the entity is currently in the middle of an attack.
     *
     * @return true if the entity can attack, otherwise false
     */
    public boolean canAttack() {
        return this.attackTimer == 0f;
    }

    /**
     * Checks whether the entity is currently attacking using the attackTimer
     * which handles if the entity is currently in the middle of an attack.
     *
     * @return true if the entity is attacking, otherwise false
     */
    public boolean isAttacking() {
        return this.attackTimer > 0f;
    }

    /**
     * Checks if the attack has started by checking whether the attackTimer and
     * damageDelay are equal with the given tolerance.
     *
     * @return true if the attack has started, otherwise false
     */
    public boolean hasAttackStarted() {
        return MathUtils.isEqual(this.attackTimer, this.damageDelay, 0.0001f);
    }

    /**
     * Starts the attack of an entity.
     */
    public void startAttack() {
        this.attackTimer = this.damageDelay;
    }

    /**
     * Decreases the attackTimer using the deltaTime.
     *
     * @param deltaTime the deltaTime as a float
     */
    public void decAttackTimer(final float deltaTime) {
        attackTimer = Math.max(0f, attackTimer - deltaTime);
    }

    /**
     * Gets the damage value.
     *
     * @return the damage value as a float
     */
    public float getDamage() {
        return damage;
    }

    /**
     * Gets the sound effect to play.
     *
     * @return the sound effect
     */
    public SoundAsset getSfx() {
        return sfx;
    }
}
