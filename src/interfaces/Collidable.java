package interfaces;

import geometry.Point;
import geometry.Rectangle;
import objects.Ball;
import physics.Velocity;

/**
 * The {@code Collidable} interface should be implemented by any object
 * that can be collided with, such as Blocks or a Paddle.
 * In this context, all collidable objects are rectangular,
 * and their collision area is defined using a {@link Rectangle}.
 * The interface provides methods to:
 * <ul>
 *     <li>Get the shape of the object used for collision detection.</li>
 *     <li>Handle the logic when a collision occurs, returning a new velocity after impact.</li>
 * </ul>
 */
public interface Collidable {
    /**
     * Returns the shape (a rectangle) that defines the bounds
     * of the object for the purposes of collision detection.
     *
     * @return the rectangle representing the object's collision shape
     */
    Rectangle getCollisionRectangle();

    /**
     * Notifies the object that a collision occurred at the given point,
     * with the specified current velocity. The object calculates the response
     * and returns a new velocity after applying any collision logic (e.g., bounce).
     * @param collisionPoint the point where the collision occurred
     * @param currentVelocity the current velocity of the object before collision
     * @param hitter the ball that hit the object.
     * @return the new velocity after the collision
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}