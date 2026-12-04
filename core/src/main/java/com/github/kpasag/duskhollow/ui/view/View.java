package com.github.kpasag.duskhollow.ui.view;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.github.kpasag.duskhollow.ui.model.ViewModel;

/**
 * Base class for UI viewing.
 *
 * @param <T> the type of view model it observes.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public abstract class View <T extends ViewModel> extends Table {

    protected final Stage stage;
    protected final Skin skin;
    protected final T viewModel;

    /**
     * Constructs the View and sets the UI
     *
     * @param stage the stage to add actors to
     * @param skin the skin the ui is using
     * @param viewModel the view model the view observes
     */
    public View(Stage stage, Skin skin, T viewModel) {
        super(skin);
        this.stage = stage;
        this.skin = skin;
        this.viewModel = viewModel;
        setupUI();
    }

    /**
     * Sets up property change listeners and removes them.
     *
     * @param stage May be null if the actor or any ascendant is no longer in a stage.
     */
    @Override
    protected void setStage(Stage stage) {
        super.setStage(stage);
        if (stage == null) {
            viewModel.clearPropertyChanges();
        } else {
            setupPropertyChanges();
        }
    }

    /**
     * Setup Ui elements for the view.
     */
    protected abstract void setupUI();

    /**
     * Sets up the property change listeners for the view model.
     */
    protected void setupPropertyChanges() {

    }
}
