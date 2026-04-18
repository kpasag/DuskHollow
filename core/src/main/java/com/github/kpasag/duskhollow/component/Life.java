package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.gdx.math.MathUtils;

/**
 * Tracks the health of the player.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public class Life implements Component {
    public static final ComponentMapper<Life> MAPPER = ComponentMapper.getFor(Life.class);

    private final float maxLife;
    private float life;

    // regenerates life
    private final float lifePerSec;

    /**
     * Constructs a Life with the given maxLife and lifePerSec.
     *
     * @param maxLife is the maximum health points as a float
     * @param lifePerSec is the health regenerated per sec as a float
     */
    public Life(float maxLife, float lifePerSec) {
        this.maxLife = maxLife;
        this.life = maxLife;
        this.lifePerSec = lifePerSec;
    }

    /**
     * Gets the maxLife.
     *
     * @return the maxLife as a float
     */
    public float getMaxLife() {
        return maxLife;
    }

    /**
     * Gets the player's life.
     *
     * @return the life as a float
     */
    public float getLife() {
        return life;
    }

    /**
     * Adds life, clamped between 0 and max life. Use negative values for damage.
     *
     * @param value the amount to add (negative for damage)
     */
    public void addLife(float value) {
        this.life = MathUtils.clamp(life + value, 0f, maxLife);
    }

    /**
     * Gets the life regeneration rate.
     *
     * @return the life regenerated per second
     */
    public float getLifePerSec() {
        return lifePerSec;
    }

    /**
     * Checks if the player is dead.
     *
     * @return true if life is zero or below
     */
    public boolean isDead() {
        return life <= 0f;
    }
}
