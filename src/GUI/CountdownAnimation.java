package GUI;

import biuoop.DrawSurface;
import biuoop.Sleeper;
import collections.SpriteCollection;
import game.GameSettings;

/**
 * The CountdownAnimation class implements an animation that counts down
 * from a given starting number to zero. During the countdown, the current
 * number is displayed on the screen, and the background is updated with
 * a drawn collection of sprites.
 *
 * This class is typically used to provide a countdown before starting a game or
 * transitioning between game states. The countdown is presented in decreasing order,
 * with changes reflected frame by frame on the drawing surface.
 */
public class CountdownAnimation implements Animation{
    private int counter;
    private SpriteCollection gameScreen;

    /**
     * Constructs a new CountdownAnimation instance.
     * The CountdownAnimation is initialized with a starting count value and
     * a SpriteCollection representing the game screen. The animation will count down
     * from the specified value, displaying each number sequentially while drawing
     * the sprites on the game screen.
     *
     * @param countFrom the number to start the countdown from
     * @param gameScreen the SpriteCollection object representing the game screen
     *                    to be displayed during the countdown
     */
    public CountdownAnimation(int countFrom, SpriteCollection gameScreen){
        this.counter = countFrom;
        this.gameScreen = gameScreen;
    }

    /**
     * Executes a single frame of the animation logic. This method is responsible
     * for updating the state of the animation and drawing the current frame onto
     * the provided drawing surface.
     *
     * @param d the DrawSurface on which the current frame is drawn
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        gameScreen.drawAllOn(d);
        Sleeper sleeper = new Sleeper();
        d.drawText(GameSettings.SCREEN_WIDTH/2, GameSettings.SCREEN_HEIGHT/2, "" + counter--, 54);
        sleeper.sleepFor(1000);
    }

    /**
     * Determines whether the animation should stop running. This method is
     * meant to act as a condition for exiting the animation loop, signaling
     * the completion or interruption of the animation.
     *
     * @return a boolean indicating if the animation should stop. Returns true
     * if the animation has completed or needs to halt; otherwise, returns false.
     */
    @Override
    public boolean shouldStop() {
        return counter<0;
    }
}
