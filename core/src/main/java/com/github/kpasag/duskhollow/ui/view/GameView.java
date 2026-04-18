package com.github.kpasag.duskhollow.ui.view;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.github.kpasag.duskhollow.ui.model.GameViewModel;
import com.github.tommyettinger.textra.TypingLabel;

import java.util.Map;

/**
 * View the displays game hud elements.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public class GameView extends View<GameViewModel>{

    /**
     * Constructs the game view.
     *
     * @param stage the stage to add actors to
     * @param skin the skin used for ui
     * @param viewModel the view model providing game state
     */
    public GameView(Stage stage, Skin skin, GameViewModel viewModel) {
        super(stage, skin, viewModel);
    }

    @Override
    protected void setupUI() {

    }

    /**
     * Checks for player damage events.
     */
    @Override
    protected void setupPropertyChanges() {
        viewModel.onPropertyChange(GameViewModel.PLAYER_DAMAGE, Map.Entry.class, this::showDamage);
    }

    private void showDamage(Map.Entry<Vector2, Integer> damAndPos) {
         final Vector2 position = damAndPos.getKey();
         int damage = damAndPos.getValue();

         TypingLabel typingLabel = new TypingLabel("" + damage, skin, "small");
         stage.addActor(typingLabel);

         typingLabel.addAction(
             Actions.parallel(
                 Actions.sequence(Actions.delay(1.25f), Actions.removeActor()),
                 Actions.forever(Actions.run(() -> {
                     Vector2 stageCoords = toStageCoords(position);
                     typingLabel.setPosition(stageCoords.x, stageCoords.y);
                 }))
             )
         );
    }

    private Vector2 toStageCoords(Vector2 gamePosition) {
        Vector2 resultPosition = viewModel.toScreenCoords(gamePosition);
        stage.getViewport().unproject(resultPosition);
        resultPosition.y = stage.getViewport().getWorldHeight() - resultPosition.y;
        return resultPosition;
    }
}
