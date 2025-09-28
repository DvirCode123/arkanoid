package physics;

import geometry.Point;

/**
 * The {@code Velocity} class specifies the change in position
 * along the x and y axes.
 */
public class Velocity {
    private double dx;
    private double dy;

    /**
     * Constructs a new Velocity with the specified horizontal and vertical components.
     * @param dx the change in position along the x-axis
     * @param dy the change in position along the y-axis
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }
    /**
     * Converts polar coordinates (angle and speed) into a velocity vector in Cartesian coordinates.
     * This method calculates the horizontal (dx) and vertical (dy) components of the velocity
     * based on the given angle and speed.
     * @param angle the angle in radians from the positive x-axis (counterclockwise direction)
     * @param speed the speed (magnitude) of the velocity vector
     * @return a new {@code Velocity} object representing the velocity with the specified angle and speed
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        // Calculate the x component of the velocity (dx)
        double dx = Math.sin(Math.toRadians(angle)) * speed;

        // Calculate the y component of the velocity (dy)
        double dy = Math.cos(Math.toRadians(angle)) * speed;

        // Return a new Velocity object with calculated dx and dy
        return new Velocity(dx, dy);
    }

    /**
     * Applies this velocity to a given point, returning a new point
     * with updated coordinates (x + dx, y + dy).
     * @param p the original point
     * @return a new Point after applying the velocity
     */
    public Point applyToPoint(Point p) {
        return new Point(p.getX() + dx, p.getY() + dy);
    }

    /**
     * Calculates the endpoint of a line segment starting from a given point,
     * where the endpoint is determined using the velocity components (dx, dy)
     * and a specified radius.
     * @param p the starting point of the line segment
     * @param radius the length of the line segment
     * @return the calculated endpoint as a {@code Point} object
     */
    public Point getEndPoint(Point p, int radius) {
        int endX = radius * (int) Math.signum(dx) + (int) dx;
        int endY = radius * (int) Math.signum(dy) + (int) dy;
        return new Point(p.getX() + endX, p.getY() + endY);
    }

    /**
     * Returns the horizontal component of the velocity (change along the x-axis).
     * @return the dx value
     */
    public double getDx() {
        return dx;
    }

    /**
     * Returns the vertical component of the velocity (change along the y-axis).
     * @return the dy value
     */
    public double getDy() {
        return dy;
    }

    /**
     * Calculates and returns the speed (magnitude) of the velocity vector.
     * @return the speed of the velocity
     */
    public double getSpeed() {
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Returns the angle (in degrees) of the velocity vector relative to the positive y-axis,
     * in a clockwise direction. Useful for converting velocity back to polar coordinates.
     * @return the angle in degrees, in range [0, 360)
     */
    public double getAngle() {
        double angle = Math.toDegrees(Math.atan2(dx, dy));
        if (angle < 0) {
            angle += 360;
        }
        return angle;
    }

}
