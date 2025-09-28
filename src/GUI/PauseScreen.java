package GUI;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * The PauseScreen class represents an animation used to pause the game.
 * It displays a pause message on the screen and resumes the game when
 * the player presses the designated key (space key).
 */
public class PauseScreen implements Animation{
    private KeyboardSensor keyboard;
    private boolean stop;

    /**
     * Constructs a new PauseScreen instance.
     * The pause screen allows the game to be temporarily paused and displays
     * a message prompting the user to press the space key to resume the game.
     *
     * @param k the KeyboardSensor used to detect key presses for unpausing the game
     */
    public PauseScreen(KeyboardSensor k){
        this.keyboard = k;
        this.stop = false;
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
        d.drawText(10, d.getHeight()/2, "paused -- press space to continue", 32);
        if(this.keyboard.isPressed(KeyboardSensor.SPACE_KEY)){
            this.stop = true;
        }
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
        return this.stop;
    }
}
