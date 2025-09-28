package levels;

import game.GameSettings;
import geometry.Point;
import geometry.Rectangle;
import objects.Block;
import objects.Screen;
import physics.Velocity;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Level2 implements LevelInformation{
    private List<Block> blocks = new ArrayList<>();
    private final int firstCol = 10;
    private final int blockWidth = 55;
    private final int blockHeight = 25;
    private final int rows = 5;

    public Level2(){
        for (int i = 0; i < rows; i++) {
            createBlockRow(i);
        }
    }

    /**
     * Returns the number of balls in the level.
     *
     * @return the number of balls in this level
     */
    @Override
    public int numberOfBalls() {
        return 1;
    }

    /**
     * Returns a list of the initial velocities for all the balls in the level.
     * Each velocity in the list corresponds to one ball's initial movement.
     * The size of the returned list is expected to be equal to the number of balls
     * in the level, as specified by {@code numberOfBalls()}.
     *
     * @return a list of {@code Velocity} objects representing the initial velocities of the balls
     */
    @Override
    public List<Velocity> initialBallVelocities() {
        return List.of(new Velocity(4,-4), new Velocity(-4,4));
    }

    /**
     * Returns the speed of the paddle in the game level.
     *
     * @return the speed of the paddle as an integer
     */
    @Override
    public int paddleSpeed() {
        return 8;
    }

    /**
     * Returns the width of the paddle in the game level.
     *
     * @return the width of the paddle as an integer
     */
    @Override
    public int paddleWidth() {
        return 110;
    }

    /**
     * Returns the name of the current level, typically displayed at the top of the screen.
     *
     * @return the name of the current level as a string
     */
    @Override
    public String levelName() {
        return "Second Level";
    }

    /**
     * Returns a sprite representing the background of the level.
     *
     * @return a {@code Sprite} object containing the graphics displayed
     * as the background of the level
     */
    @Override
    public Screen getBackground() {
        Rectangle screen = new Rectangle(new Point(0, 0), GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
        Screen screenBlock = new Screen(screen, new Color( 255, 236, 207));

        return screenBlock;
    }

    /**
     * Returns the list of blocks that make up the level. Each block contains
     * its size, color, and location.
     *
     * @return a list of {@code Block} objects representing the blocks in the level
     */
    @Override
    public List<Block> blocks() {
        return blocks;
    }


    /**
     * Creates a row of blocks at the specified row index. The row is centered
     * horizontally within the screen, and the blocks are positioned based on
     * their size and dimensions.
     *
     * @param rowIndex the index of the row being created; determines the number
     *                 of blocks in the row, as well as their vertical position
     *                 and color.
     */
    private void createBlockRow(int rowIndex) {
        // The number of blocks in this row still decreases with rowIndex
        int blocksInRow = firstCol - rowIndex;

        // Calculate the total width of this row
        int rowWidth = blocksInRow * blockWidth;

        // Calculate the starting X position for this row to be centered
        // This is the key change for centering the pyramid.
        // We take the screen width, subtract the row's total width, and divide by 2
        // to find the starting point that centers the row.
        int startX = (GameSettings.SCREEN_WIDTH - rowWidth) / 2 + 10;

        // Adjust the starting Y position to move the pyramid higher or lower
        // Keeping your original Y offset of 100
        int startY = 100 + rowIndex * blockHeight;

        // Create each block in the current row
        for (int j = 0; j < blocksInRow; j++) {
            createBlock(startX + j * blockWidth,
                    startY,
                    rowIndex); // Pass rowIndex for color
        }
    }

    /**
     * Creates a new block at the specified position with the given color index and
     * adds it to the list of blocks in the level.
     *
     * @param x the x-coordinate of the top-left corner of the block
     * @param y the y-coordinate of the top-left corner of the block
     * @param colorIndex the index of the color to assign to the block, corresponding to
     *                   a predefined list of block colors
     */
    private void createBlock(int x, int y, int colorIndex) {
        Rectangle rectangle = new Rectangle(new Point(x, y), blockWidth, blockHeight);
        Block block = new Block(rectangle, GameSettings.BLOCK_COLORS[colorIndex]);
        blocks.add(block);
    }

    /**
     * Returns the number of blocks that need to be removed in order to clear the level.
     * This value represents the threshold for completing the level, and must be less
     * than or equal to the total number of blocks present in the level.
     *
     * @return the number of blocks to be removed to clear the level
     */
    @Override
    public int numberOfBlocksToRemove() {
        return blocks.size();
    }
}