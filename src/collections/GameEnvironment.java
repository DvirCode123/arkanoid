package collections;

import geometry.Line;
import geometry.Point;
import interfaces.Collidable;
import physics.CollisionInfo;

import java.util.ArrayList;

/**
 * The GameEnvironment class holds a collection of objects that can be collided with.
 * It is responsible for managing those objects and providing collision information
 * to moving objects like balls.
 */
public class GameEnvironment {
    private final ArrayList<Collidable> collidables;

    /**
     * Constructor.
     */
    public GameEnvironment() {
        collidables = new ArrayList<>();
    }

    /**
     * Adds a new collidable object to the game environment.
     * @param c the Collidable object to be added
     */
    public void addCollidable(Collidable c) {
        collidables.add(c);
    }

    /**
     * Removes a specific collidable object from the collection of collidables in the game environment.
     * This method is used to stop tracking the given collidable for collision detection purposes.
     *
     * @param c the Collidable object to be removed
     */
    public void removeCollidable(Collidable c) {
        collidables.remove(c);
    }

    /**
     * Determines the closest collision that would occur along a given trajectory.
     * If no collisions are detected, returns null.
     * @param trajectory the path the object is expected to move along
     * @return the CollisionInfo of the closest collision, or null if none occur
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        CollisionInfo closest = null;
        double minDistance = Double.MAX_VALUE;

        for (Collidable c : collidables) {
            Point intersection = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
            if (intersection != null) {
                double distance = trajectory.start().distance(intersection);
                if (distance < minDistance) {
                    minDistance = distance;
                    closest = new CollisionInfo(c, intersection);
                }
            }
        }

        return closest;
    }


    /**
     * Retrieves the first collidable object in the environment that contains the given point.
     * This method checks each collidable object to determine if the specified point
     * lies within the collision rectangle of that object.
     *
     * @param point the point to check for containment within the collidables
     * @return the first collidable object whose collision rectangle contains the point,
     *         or {@code null} if no such object exists
     */
    public Collidable getCollidableContaintPoint(Point point) {
        for (Collidable c : collidables) {
            if (c.getCollisionRectangle().isInside(point)) {
                return c;
            }
        }
        return null;
    }
}