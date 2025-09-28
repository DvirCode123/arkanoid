package physics;

import geometry.Point;
import interfaces.Collidable;

/**
 * The CollisionInfo class holds information about a collision:
 * the point where it occurred and the collidable object involved.
 */
public class CollisionInfo {
    private final Collidable collidableObject;
    private final Point collisionPoint;

    /**
     * Constructs a CollisionInfo instance with the given collidable object
     * and the point at which the collision occurred.
     * @param collidableObject the object that was collided with
     * @param collisionPoint   the point at which the collision occurred
     */
    public CollisionInfo(Collidable collidableObject, Point collisionPoint) {
        this.collidableObject = collidableObject;
        this.collisionPoint = collisionPoint;
    }

    /**
     * Returns the point at which the collision occurred.
     * @return the collision point
     */
    public Point collisionPoint() {
        return collisionPoint;
    }

    /**
     * Returns the collidable object that was involved in the collision.
     * @return the collidable object
     */
    public Collidable collisionObject() {
        return collidableObject;
    }
}