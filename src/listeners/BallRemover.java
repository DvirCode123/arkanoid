package listeners;

import game.GameLevel;
import objects.Ball;
import objects.Block;
import utils.Counter;

/**
 * The BallRemover class is responsible for handling the removal of balls from the game
 * when a hit event occurs. It implements the HitListener interface, allowing it to respond
 * whenever a collision between a ball and a block is detected. The class also manages
 * updating the counter for the remaining balls in the game.
 */
public class BallRemover implements HitListener {
    private GameLevel gameLevel;
    private Counter remainingBlocks;

    /**
     * Constructs a BallRemover instance that is responsible for removing balls from the current game
     * and updating the counter tracking the remaining blocks.
     *
     * @param remainingBlocks the counter that tracks the remaining blocks in the game
     * @param gameLevel the game instance from which balls will be removed
     */
    public BallRemover(Counter remainingBlocks, GameLevel gameLevel) {
        this.remainingBlocks = remainingBlocks;
        this.gameLevel = gameLevel;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(gameLevel);
        remainingBlocks.decrease(1);
    }
}
