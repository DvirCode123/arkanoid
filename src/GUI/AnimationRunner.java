package GUI;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import game.GameSettings;

/**
 * The AnimationRunner class is responsible for managing and running animations.
 * It executes a game loop that iteratively renders frames of an animation
 * and updates its state until a stopping condition is met.
 */
public class AnimationRunner{
    private GUI gui;

    /**
     * Constructs a new AnimationRunner instance.
     * This class is responsible for running animations on the provided GUI.
     *
     * @param gui the GUI object where animations will be displayed and updated
     */
    public AnimationRunner(GUI gui){
        this.gui = gui;
    }

    /**
     * Runs the given animation in a game loop, managing frame rate and execution timing.
     * This method ensures the animation is updated and displayed continuously until its
     * stopping condition is met.
     *
     * @param animation the Animation object to be executed and displayed on the GUI
     */
    public void run(Animation animation){
        Sleeper sleeper = new Sleeper();

        int millisecondsPerFrame = GameSettings.MILLISECONDS_PER_FRAME;
        while(!animation.shouldStop()){
            long startTime = System.currentTimeMillis();
            DrawSurface d = gui.getDrawSurface();

            animation.doOneFrame(d);

            gui.show(d);
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;

            if(milliSecondLeftToSleep  > 0){
                sleeper.sleepFor((milliSecondLeftToSleep));
            }

        }
    }
}
