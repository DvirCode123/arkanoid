package GUI;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * The EndScreen class represents an animation that displays a message indicating
 * the end of the game. It continues displaying the message until the user presses
 * the space key.
 */
public class EndScreen implements Animation{
    private KeyboardSensor keyboardSensor;
    private boolean stop;
    private String text;

    /**
     * Constructs a new EndScreen instance.
     * The EndScreen displays a message to indicate the end of the game and waits for the user
     * to press the space key to exit the screen.
     *
     * @param keyboardSensor the KeyboardSensor used to detect key presses
     * @param text the message to be displayed on the end screen
     */
    public EndScreen(KeyboardSensor keyboardSensor, String text){
        this.keyboardSensor = keyboardSensor;
        this.stop = false;
        this.text = text;
    }

    /**
     * Executes a single frame of the end screen animation. This method displays
     * a message on the screen and stops the animation if the space key is pressed.
     *
     * @param d the DrawSurface on which the current frame of the end screen is drawn
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        d.drawText(10, d.getHeight()/2, text, 32);
        if(this.keyboardSensor.isPressed(KeyboardSensor.SPACE_KEY)){
            this.stop = true;
        }
    }

    /**
     * Determines whether the animation should stop. This method checks the current state
     * of the 'stop' field to decide if the animation loop should terminate.
     *
     * @return a boolean indicating if the animation should stop. Returns true if the
     *         animation should terminate; otherwise, returns false.
     */
    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}
