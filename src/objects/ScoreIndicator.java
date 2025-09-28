package objects;

import biuoop.DrawSurface;
import game.GameLevel;
import game.GameSettings;
import geometry.Rectangle;
import interfaces.Sprite;
import utils.Counter;

import java.awt.*;

/**
 * The ScoreIndicator class is responsible for displaying the player's score
 * in the game. It implements the Sprite interface, allowing it to be drawn on
 * a drawing surface and update over time.
 */
public class ScoreIndicator implements Sprite {
    private final Rectangle collisionRectangle;
    private final Color color;
    private final Counter scoreCounter;
    private final String levelText;

    /**
     * Constructs a ScoreIndicator object to display the player's score. The score indicator is represented
     * by a rectangle, rendered with a specified color, and displays the score value stored in a counter.
     *
     * @param collisionRectangle the rectangle defining the boundaries of the score display
     * @param color the color used for rendering the score indicator
     * @param scoreCounter the counter that stores the current score value
     */
    public ScoreIndicator(Rectangle collisionRectangle, Color color, Counter scoreCounter, String levelText) {
        this.collisionRectangle = collisionRectangle;
        this.color = color;
        this.scoreCounter = scoreCounter;
        this.levelText = levelText;
    }

    @Override
    public void drawOn(DrawSurface d) {
        int x = (int) Math.round(collisionRectangle.getUpperLeft().getX());
        int y = (int) Math.round(collisionRectangle.getUpperLeft().getY());
        int w = (int) collisionRectangle.getWidth();
        int h = (int) collisionRectangle.getHeight();

        d.setColor(color);
        d.fillRectangle(x, y, w, h);

        d.setColor(color.darker().darker());
        d.drawRectangle(x, y, w, h);
        d.drawRectangle(x, y, w, h);

        d.drawText(GameSettings.SCORE_TEXT_X, GameSettings.SCORE_TEXT_Y, "SCORE: " + scoreCounter.getValue(),
                GameSettings.SCORE_TEXT_SIZE);

        d.drawText(45, 20, levelText, GameSettings.SCORE_TEXT_SIZE);
    }

    /**
     * Notifies the sprite that time has passed, allowing it to update its state.
     * This method is called periodically to allow the sprite to update its internal
     * state, such as moving, changing color, or any other time-dependent behavior.
     */
    @Override
    public void timePassed() {
        return;
    }

    /**
     * Adds the score indicator to the given game instance. This method ensures
     * that the score display is properly integrated into the game's sprite collection,
     * allowing it to be drawn on screen and updated as part of the game's lifecycle.
     *
     * @param gameLevel the game instance to which this score indicator is added
     */
    public void addToGame(GameLevel gameLevel) {
        gameLevel.addSprite(this);
    }
}
