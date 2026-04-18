package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.github.kpasag.duskhollow.component.Controller;
import com.github.kpasag.duskhollow.component.EnemyAI;
import com.github.kpasag.duskhollow.component.Life;

public class LifeSystem extends IteratingSystem {

    private float playerLife;
    private float playerMaxLife;
    private int score;
    private boolean playerDead;

    public LifeSystem() {
        super(Family.all(Life.class).get());
        this.playerLife = 0f;
        this.playerMaxLife = 0f;
        this.score = 0;
        this.playerDead = false;
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        Life life = Life.MAPPER.get(entity);
        if (life.isDead()) {
            // If it's an enemy, add score
            if (EnemyAI.MAPPER.get(entity) != null) {
                score++;
            }
            if (Controller.MAPPER.get(entity) != null) {
                playerDead = true;
            }
            getEngine().removeEntity(entity);
            return;
        }

        if (life.getLife() < life.getMaxLife()) {
            life.addLife(life.getLifePerSec() * deltaTime);
        }
        // Check for death

        if (Controller.MAPPER.get(entity) != null) {
            playerLife = life.getLife();
            playerMaxLife = life.getMaxLife();
        }
    }

    /**
     * Gets the player life.
     *
     * @return the playerLife points as a float
     */
    public float getPlayerLife() {
        return playerLife;
    }

    /**
     * Gets the player's max life.
     *
     * @return the playerMaxLife as a  float
     */
    public float getPlayerMaxLife() {
        return playerMaxLife;
    }

    /**
     * Gets the current score.
     *
     * @return the score
     */
    public int getScore() {
        return score;
    }

    /**
     * Check if player is dead.
     *
     * @return true if the player is dead, otherwise false
     */
    public boolean isPlayerDead() {
        return playerDead;
    }
}
