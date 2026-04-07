package com.github.kpasag.duskhollow;

import com.badlogic.gdx.Game;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class DuskHollow extends Game {
    @Override
    public void create() {
        setScreen(new FirstScreen());
    }
}