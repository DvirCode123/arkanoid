package geometry;
import utils.DoubleComparator;

/**
 * Represents a point in a 2D space with x and y coordinates.
 * A point can calculate the distance to another point and check for equality.
 */
public class Point {
    private final double x;
    private final double y;

    /**
     * Constructs a new point with the specified x and y coordinates.
     * @param x the x-coordinate of the point.
     * @param y the y-coordinate of the point.
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Calculates the Euclidean distance between this point and another point.
     * @param other the other point to calculate the distance to.
     * @return the distance between this point and the given point.
     */
    public double distance(Point other) {
        return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
    }

    /**
     * Checks if this point is equal to another point.
     * Two points are considered equal if they have the same x and y coordinates.
     * @param other the point to compare with.
     * @return {@code true} if the points are equal, {@code false} otherwise.
     */
    public boolean equals(Point other) {
        return DoubleComparator.areEqual(this.x, other.x) && DoubleComparator.areEqual(this.y, other.y);
    }

    /**
     * Returns the x-coordinate of this point.
     * @return the x-coordinate.
     */
    public double getX() {
        return this.x;
    }

    /**
     * Returns the y-coordinate of this point.
     * @return the y-coordinate.
     */
    public double getY() {
        return this.y;
    }
}