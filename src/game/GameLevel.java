package game;

import biuoop.DrawSurface;
import biuoop.GUI;
import collections.GameEnvironment;
import collections.SpriteCollection;
import geometry.Point;
import geometry.Rectangle;
import interfaces.Collidable;
import interfaces.Sprite;
import levels.LevelInformation;
import listeners.BallRemover;
import listeners.BlockRemover;
import listeners.ScoreTrackingListener;
import objects.*;
import physics.Velocity;
import utils.Counter;
import GUI.*;

import java.awt.*;

/**
 * The {@code Game} class manages the core gameplay mechanics, including the
 * initialization of game objects, handling sprite and collidable objects, and
 * running the game loop. It ensures proper interaction between various
 * game elements, such as the ball, paddle, blocks, score, and borders.
 *
 * A {@code Game} object encapsulates all the elements and behaviors necessary
 * to simulate a complete game. It also utilizes animation logic to control
 * the frame updates and rendering.
 */
public class GameLevel implements Animation{
    private final SpriteCollection sprites;
    private final GameEnvironment environment;
    private final GUI gui;
    private final Counter blocksCounter;
    private final Counter ballsCounter;
    private final Counter scoreCounter;
    private final BlockRemover blockRemover;
    private final BallRemover ballsRemover;
    private final ScoreTrackingListener scoreTracking;
    private AnimationRunner runner;
    private boolean running;
    private boolean winning;
    private LevelInformation levelInformation;

    /**
     * Constructs a new {@code Game} instance with a default window size (800x600).
     * Initializes the sprite collection, game environment, and GUI.
     */
    public GameLevel(LevelInformation levelInformation, AnimationRunner runner, GUI gui, Counter scoreCounter) {
        sprites = new SpriteCollection();
        environment = new GameEnvironment();
        blocksCounter = new Counter();
        ballsCounter = new Counter();
        this.scoreCounter = scoreCounter;
        blockRemover = new BlockRemover(this, blocksCounter);
        ballsRemover = new BallRemover(ballsCounter, this);
        scoreTracking = new ScoreTrackingListener(scoreCounter);
        this.gui = gui;
        this.runner = runner;
        this.levelInformation = levelInformation;
    }

    /**
     * Adds a collidable object to the game environment.
     * Collidables include objects like blocks and paddles that the ball can interact with.
     * @param c the {@code Collidable} object to add to the game environment
     */
    public void addCollidable(Collidable c) {
        environment.addCollidable(c);
    }

    /**
     * Removes a collidable object from the game environment.
     * Collidables are objects that the ball can interact with, such as blocks and paddles.
     * This method ensures that the specified collidable is no longer tracked for collision detection.
     *
     * @param c the {@code Collidable} object to remove from the game environment
     */
    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }

    /**
     * Adds a sprite to the game.
     * Sprites are visual objects in the game, such as the ball, blocks, and background elements,
     * that are rendered on the screen during each frame.
     *
     * @param s the {@code Sprite} object to add to the sprite collection
     */
    public void addSprite(Sprite s) {
        sprites.addSprite(s);
    }

    /**
     * Removes a {@code Sprite} from the game.
     * Sprites are visual objects in the game, such as the ball, blocks, and background elements,
     * that are rendered on the screen during each frame. Once removed, the sprite will no longer
     * participate in rendering or time-based updates.
     *
     * @param s the {@code Sprite} object to be removed from the sprite collection
     */
    public void removeSprite(Sprite s) {
        sprites.removeSprite(s);
    }

    /**
     * Initializes the game by setting up the blocks, ball, paddle, and any other necessary objects.
     * This method can be expanded in the future to set up additional elements such as lives, scores, etc.
     * Currently, it initializes the graphical user interface.
     */
    public void initialize() {
        initializeScreen();
        initializePaddle();

        for(int i = 0; i<levelInformation.numberOfBalls(); i++){
            initializeBall(levelInformation.initialBallVelocities().get(i));
        }

        initializeBlocks();
        addBorders();
    }

    /**
     * Initializes the game screen by creating a rectangular block that spans the entire game window.
     * The screen block is filled with the default screen color specified in {@code GameSettings} and added to the game.
     * This method sets up the visual boundary of the game area, which ensures that the screen is properly rendered.
     */
    private void initializeScreen() {
        levelInformation.getBackground().addToGame(this);
    }


    /**
     * Initializes and adds a new ball to the game at the center of the screen with the specified velocity.
     * The ball is created with default settings such as size and color, and is added to the game's sprite collection.
     *
     * @param velocity the velocity of the ball
     */
    private void initializeBall(Velocity velocity) {
        Ball ball = new Ball((double) GameSettings.SCREEN_WIDTH / 2, (double) GameSettings.SCREEN_HEIGHT / 2,
                GameSettings.BALL_SIZE, Color.WHITE, environment);
        ball.setVelocity(velocity);
        ball.addToGame(this);
        ballsCounter.increase(1);
    }

    /**
     * Initializes the blocks in the game by creating multiple rows of blocks
     * based on the game's predefined settings. Each row of blocks is created
     * by calling the {@code createBlockRow} method iteratively.
     * This method iterates through a specified number of rows, defined by
     * {@code GameSettings.ROWS}, and creates each row of blocks using the
     * row index. The generated blocks are placed at the appropriate positions
     * in the game area and can vary in width or count based on the row index,
     * as determined by the {@code createBlockRow} method.
     */
    private void initializeBlocks() {
        for (int i = 0; i < levelInformation.numberOfBlocksToRemove(); i++) {
            createBlock(levelInformation.blocks().get(i));
        }
    }

    /**
     * Initializes the paddle in the game.
     * The paddle's position is calculated based on the screen dimensions
     * and border size defined in {@code GameSettings}. It is positioned
     * near the bottom of the screen, centered horizontally.
     * A new {@code Paddle} instance is created using the following parameters:
     * - A {@code KeyboardSensor} obtained from the game's GUI to handle player input.
     * - A {@code Rectangle} representing the paddle's position and dimensions.
     * - A predefined color specified in {@code GameSettings.PADDLE_COLOR}.
     * After creation, the paddle is added to the game by invoking its
     * {@code addToGame} method, ensuring it is managed by the game's systems
     * for rendering and interaction.
     */
    private void initializePaddle() {
        Point paddlePosition = new Point((double) GameSettings.SCREEN_WIDTH / 2 - 50,
                GameSettings.SCREEN_HEIGHT - 2 * GameSettings.BORDER_SIZE - GameSettings.PADDLE_PADDING);
        Rectangle paddleRect = new Rectangle(paddlePosition, levelInformation.paddleWidth(), GameSettings.PADDLE_HEIGHT);
        Paddle paddle = new Paddle(gui.getKeyboardSensor(), paddleRect, GameSettings.PADDLE_COLOR,
                levelInformation.paddleSpeed(), levelInformation.paddleWidth());
        paddle.addToGame(this);
    }


    /**
     * Creates a block and integrates it into the game. This method adds the block
     * to the game's systems for rendering, collision detection, and event handling.
     * It also registers listeners for block removal and score tracking.
     *
     * @param block the {@code Block} object to be added to the game
     */
    private void createBlock(Block block) {
        block.addToGame(this);
        blocksCounter.increase(1);
        block.addHitListener(blockRemover);
        block.addHitListener(scoreTracking);
    }



    /**
     * Adds borders to the game area. The borders act as unbreakable blocks
     * around the edges of the game window to prevent objects, such as the
     * ball, from going out of bounds during the game.
     * This method creates four rectangular borders:
     * 1. A top border spanning the width of the game window.
     * 2. A left border spanning the height of the game window.
     * 3. A bottom border spanning the width of the game window.
     * 4. A right border spanning the height of the game window.
     * All borders are colored gray and added to the game using
     * the game environment's structure to ensure proper rendering
     * and collision handling.
     */
    private void addBorders() {
        Rectangle topBorder = new Rectangle(new Point(0, GameSettings.BORDER_SIZE), GameSettings.SCREEN_WIDTH,
                GameSettings.BORDER_SIZE);
        Block top = new Block(topBorder, GameSettings.BORDER_COLOR);
        top.addToGame(this);

        Rectangle leftBorder = new Rectangle(new Point(0, 0), GameSettings.BORDER_SIZE, GameSettings.SCREEN_HEIGHT);
        Block left = new Block(leftBorder, GameSettings.BORDER_COLOR);
        left.addToGame(this);

        Rectangle bottomBorder = new Rectangle(new Point(0, GameSettings.SCREEN_HEIGHT - GameSettings.BORDER_SIZE),
                GameSettings.SCREEN_WIDTH, GameSettings.BORDER_SIZE);
        Block bottom = new Block(bottomBorder, GameSettings.BORDER_COLOR);
        bottom.addHitListener(ballsRemover);
        bottom.addToGame(this);

        Rectangle rightBorder = new Rectangle(new Point(GameSettings.SCREEN_WIDTH - GameSettings.BORDER_SIZE, 0),
                GameSettings.BORDER_SIZE, GameSettings.SCREEN_HEIGHT);
        Block right = new Block(rightBorder, GameSettings.BORDER_COLOR);
        right.addToGame(this);

        Rectangle scoreBorder = new Rectangle(new Point(0, 0), GameSettings.SCREEN_WIDTH, GameSettings.BORDER_SIZE);
        ScoreIndicator scoreIndicator = new ScoreIndicator(scoreBorder, GameSettings.BORDER_COLOR.darker(),
                scoreCounter, levelInformation.levelName());
        scoreIndicator.addToGame(this);
    }

    /**
     * Determines whether the game animation loop should stop.
     * This method checks the state of the {@code running} field to decide whether to halt the game's progress.
     *
     * @return {@code true} if the game should stop (i.e., the {@code running} flag is {@code false});
     *         {@code false} otherwise.
     */
    @Override
    public boolean shouldStop(){
        return !this.running;
    }

    /**
     * Executes a single frame within the game loop by updating and rendering all active game elements.
     * This method handles the game logic for checking if the game should end based on game conditions,
     * such as all blocks being destroyed or all balls being lost.
     *
     * @param d the {@code DrawSurface} to render the current frame on
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        if (blocksCounter.getValue() == 0) {
            scoreCounter.increase(100);
            winning= true;
            running = false;
            return;
        }
        if (ballsCounter.getValue() == 0) {
            running = false;
            return;
        }

        // Get the drawing surface and render all sprites
        this.sprites.drawAllOn(d);

        // Notify all sprites that time has passed for updates (like movement or animations)
        this.sprites.notifyAllTimePassed();

        // Stop the game if the user want
        if (gui.getKeyboardSensor().isPressed("p")){
            this.runner.run(new PauseScreen(gui.getKeyboardSensor()));
        }
    }

        /**
         * Starts the game loop and begins the animation.
         * The game loop runs continuously, updating all sprites, drawing them on the screen, and managing the time.
         * The loop ensures that the game runs at a consistent frame rate of 60 frames per second.
         */
    public boolean run() {
        this.winning = false;
        this.runner.run(new CountdownAnimation(3, sprites));
        this.running = true;
        this.runner.run(this);
        return winning;
    }
}
