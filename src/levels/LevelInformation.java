package levels;

import interfaces.Sprite;
import objects.Block;
import objects.Screen;
import physics.Velocity;

import java.util.List;

public interface LevelInformation {
    /**
     * Returns the number of balls in the level.
     *
     * @return the number of balls in this level
     */
    int numberOfBalls();

    /**
     * Returns a list of the initial velocities for all the balls in the level.
     * Each velocity in the list corresponds to one ball's initial movement.
     * The size of the returned list is expected to be equal to the number of balls
     * in the level, as specified by {@code numberOfBalls()}.
     *
     * @return a list of {@code Velocity} objects representing the initial velocities of the balls
     */
    List<Velocity> initialBallVelocities();

    /**
     * Returns the speed of the paddle in the game level.
     *
     * @return the speed of the paddle as an integer
     */
    int paddleSpeed();

    /**
     * Returns the width of the paddle in the game level.
     *
     * @return the width of the paddle as an integer
     */
    int paddleWidth();

    /**
     * Returns the name of the current level, typically displayed at the top of the screen.
     *
     * @return the name of the current level as a string
     */
    String levelName();

    /**
     * Returns a sprite representing the background of the level.
     *
     * @return a {@code Sprite} object containing the graphics displayed
     * as the background of the level
     */
    Screen getBackground();

    /**
     * Returns the list of blocks that make up the level. Each block contains
     * its size, color, and location.
     *
     * @return a list of {@code Block} objects representing the blocks in the level
     */
    List<Block> blocks();

    /**
     * Returns the number of blocks that need to be removed in order to clear the level.
     * This value represents the threshold for completing the level, and must be less
     * than or equal to the total number of blocks present in the level.
     *
     * @return the number of blocks to be removed to clear the level
     */
    int numberOfBlocksToRemove();
}
