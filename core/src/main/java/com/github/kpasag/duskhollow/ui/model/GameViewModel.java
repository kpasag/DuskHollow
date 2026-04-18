package com.github.kpasag.duskhollow.ui.model;

import com.badlogic.gdx.math.Vector2;
import com.github.kpasag.duskhollow.DuskHollow;

import java.util.Map;

/**
 * View Model that passes game state for the UI to use.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class GameViewModel extends ViewModel{
    public static final String PLAYER_DAMAGE = "playerDamage";

    private final Vector2 tmpVec2;

    /**
     * Constructs the game view model.
     *
     * @param game the game instance
     */
    public GameViewModel(DuskHollow game) {
        super(game);
        this.tmpVec2 = new Vector2();
    }

    /**
     * Projects a world position onto screen coordinates using the games viewport.
     *
     * @param position the position to project
     * @return the projected screen coordinates
     */
    public Vector2 toScreenCoords(Vector2 position) {
        tmpVec2.set(position);
        game.getViewport().project(tmpVec2);
            return tmpVec2;
    }
}
