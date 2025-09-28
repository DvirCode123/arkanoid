package listeners;

import objects.Ball;
import objects.Block;

/**
 * The HitListener interface should be implemented by objects that wish to be notified
 * when a hit event occurs. A hit event is triggered when a Ball collides with a Block.
 * Implementing this interface allows the object to receive details about the collision
 * and execute specific logic in response to it.
 */
public interface HitListener {
    /**
     * This method is called whenever the beingHit object is hit by the hitter object.
     * It provides a way to notify when a collision occurs and can be used to execute
     * specific logic in response to the hit event.
     *
     * @param beingHit the block that is being hit during the collision
     * @param hitter the ball that initiates the hit on the block
     */
    void  hitEvent(Block beingHit, Ball hitter);
}
