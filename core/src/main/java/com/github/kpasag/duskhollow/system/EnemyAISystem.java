package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.github.kpasag.duskhollow.component.EnemyAI;
import com.github.kpasag.duskhollow.component.Move;
import com.github.kpasag.duskhollow.component.Transform;

public class EnemyAISystem extends IteratingSystem {

    /**
     * Constructs an EnemyAISystem.
     */
    public EnemyAISystem() {
        super(Family.all(EnemyAI.class, Transform.class, Move.class).get());
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {

    }
}
