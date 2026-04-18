package com.github.kpasag.duskhollow.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.github.kpasag.duskhollow.component.Fsm;

/**
 * System that updates the animation FSM for entities.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 *
 * @version 1.0
 */
public class FsmSystem extends IteratingSystem {

    public FsmSystem() {
        super(Family.all(Fsm.class).get());
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        Fsm.MAPPER.get(entity).getAnimationFsm().update();
    }
}
