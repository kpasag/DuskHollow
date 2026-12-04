package com.github.kpasag.duskhollow.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.ComponentMapper;
import com.badlogic.ashley.core.Entity;
import com.badlogic.gdx.ai.fsm.DefaultStateMachine;
import com.github.kpasag.duskhollow.ai.AnimationState;


/**
 * Finite-state machine for an entity
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 *
 * @author 1.0
 */
public class Fsm implements Component {

    /**
     * Mapper for retrieving this component from and object.
     */
    public static final ComponentMapper<Fsm> MAPPER = ComponentMapper.getFor(Fsm.class);

    private final DefaultStateMachine<Entity, AnimationState> animationFsm;

    /**
     * Constructs the FSM.
     *
     * @param owner the object the FSM is assigned to.
     */
    public Fsm(Entity owner) {
        this.animationFsm = new DefaultStateMachine<>(owner, AnimationState.IDLE);
    }

    /**
     * Gets the animation state FSM.
     *
     * @return the animation state FSM
     */
    public DefaultStateMachine<Entity, AnimationState> getAnimationFsm() {
        return animationFsm;
    }
}

