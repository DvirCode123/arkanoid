package listeners;

import game.GameSettings;
import objects.Ball;
import objects.Block;
import utils.Counter;

/**
 * A listener class that tracks the score of the game and updates a score counter
 * whenever a hit event occurs involving a block and a ball.
 * Implements the {@code HitNotifier} interface, allowing it to respond to hit
 * notifications received from objects that notify hit events.
 */
public class ScoreTrackingListener implements HitListener {
    private Counter currentScore;

    /**
     * Constructs a ScoreTrackingListener object that updates the given score counter
     * whenever a hit event occurs.
     *
     * @param scoreCounter the Counter object used to track and update the current score
     */
    public  ScoreTrackingListener(Counter  scoreCounter) {
        this.currentScore = scoreCounter;
    }

    @Override
    public  void  hitEvent(Block beingHit, Ball hitter) {
        currentScore.increase(GameSettings.SCORE_PER_BLOCK);
    }
}
