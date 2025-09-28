package listeners;

import game.GameLevel;
import objects.Ball;
import objects.Block;
import utils.Counter;

/**
 * The BlockRemover class is responsible for removing blocks from the game
 * when they are hit by a ball and managing the count of the remaining blocks.
 * BlockRemover implements the HitListener interface, allowing it to listen
 * for hit events on specified blocks and execute the removal process.
 */
public class BlockRemover implements HitListener {
    private GameLevel gameLevel;
    private  Counter  remainingBlocks;

    /**
     * Constructs a BlockRemover object to manage block removal and update the count
     * of remaining blocks in the game when blocks are hit.
     *
     * @param gameLevel the game instance from which blocks will be removed
     * @param remainingBlocks a counter tracking the number of remaining blocks in the game
     */
    public BlockRemover(GameLevel gameLevel, Counter remainingBlocks) {
        this.gameLevel = gameLevel;
        this.remainingBlocks = remainingBlocks;
    }

    /**
     * Handles the hit event when a block is struck by a ball.
     * This method removes the BlockRemover as a listener from the block,
     * removes the block from the game, and decreases the count of remaining blocks.
     *
     * @param beingHit the block that has been hit by the ball
     * @param hitter   the ball that hit the block
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeHitListener(this);
        beingHit.removeFromGame(gameLevel);
        remainingBlocks.decrease(1);
        hitter.setColor(beingHit.getColor());
    }
}
