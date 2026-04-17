package com.github.kpasag.duskhollow.ui.model;

import com.badlogic.gdx.math.Vector2;
import com.github.kpasag.duskhollow.DuskHollow;

import java.util.Map;

public class GameViewModel extends ViewModel{
    public static final String PLAYER_DAMAGE = "playerDamage";

    private Map.Entry<Vector2, Integer> playerDamage;
    private final Vector2 tmpVec2;

    public GameViewModel(DuskHollow game) {
        super(game);
        this.tmpVec2 = new Vector2();
    }

    public void playerDamage(int amount, float x, float y) {
        Vector2 position = new Vector2(x, y);
        this.playerDamage = Map.entry(position, amount);

        this.propertyChangeSupport.firePropertyChange(PLAYER_DAMAGE, null, this.playerDamage);
    }

    public Vector2 toScreenCoords(Vector2 position) {
        tmpVec2.set(position);
        game.getViewport().project(tmpVec2);
            return tmpVec2;
    }
}
