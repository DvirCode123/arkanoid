package geometry;

import utils.DoubleComparator;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a rectangle defined by its upper-left corner, width, and height.
 * The rectangle is internally represented using 4 points and 4 lines (its edges).
 */
public class Rectangle {
    private final ArrayList<Point> points;
    private final ArrayList<Line> lines;
    private final double width;
    private final double height;

    /**
     * Constructs a rectangle given the upper-left point, width, and height.
     *
     * @param upperLeft the upper-left corner of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.points = new ArrayList<>();
        this.width = width;
        this.height = height;

        // Define the 4 corners of the rectangle
        points.add(new Point(upperLeft.getX(), upperLeft.getY()));                        // upper-left
        points.add(new Point(upperLeft.getX(), upperLeft.getY() + height));            // lower-left
        points.add(new Point(upperLeft.getX() + width, upperLeft.getY() + height)); // lower-right
        points.add(new Point(upperLeft.getX() + width, upperLeft.getY()));             // upper-right

        // Define the 4 edges (lines) of the rectangle
        lines = new ArrayList<>();
        lines.add(new Line(points.get(0), points.get(1))); // left edge
        lines.add(new Line(points.get(1), points.get(2))); // bottom edge
        lines.add(new Line(points.get(2), points.get(3))); // right edge
        lines.add(new Line(points.get(3), points.get(0))); // top edge
    }

    /**
     * Returns a list of intersection points between this rectangle and a given line.
     *
     * @param line the line to check for intersection with the rectangle
     * @return list of intersection points (can be empty if no intersections)
     */
    public List<Point> intersectionPoints(Line line) {
        List<Point> intersectionPoints = new ArrayList<>();

        // Iterate over each border (side) of the rectangle
        for (Line border : lines) {
            if (border.isIntersecting(line)) {
                Point point = border.intersectionWith(line);

                // Check if the intersection point is within the ball's radius distance from the center
                if (point != null && !intersectionPoints.contains(point)) {
                    intersectionPoints.add(point);
                } else {
                    if (border.start().distance(line.start()) < border.end().distance(line.end())) {
                        intersectionPoints.add(border.start());
                    } else {
                        intersectionPoints.add(border.end());
                    }
                }
            }
        }

        return intersectionPoints;
    }

    /**
     * Returns the width of the rectangle.
     *
     * @return width
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Returns the height of the rectangle.
     *
     * @return height
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * Returns the upper-left corner point of the rectangle.
     *
     * @return the upper-left point
     */
    public Point getUpperLeft() {
        return new Point(this.points.get(0).getX(), this.points.get(0).getY());
    }

    /**
     * Returns the left edge of the rectangle as a Line.
     * This is the vertical line on the left side of the rectangle.
     *
     * @return the left Line of the rectangle.
     */
    public Line getLeftLine() {
        return lines.get(0);
    }

    /**
     * Returns the bottom edge of the rectangle as a Line.
     * This is the horizontal line at the bottom of the rectangle.
     *
     * @return the bottom Line of the rectangle.
     */
    public Line getBottomLine() {
        return lines.get(1);
    }

    /**
     * Returns the right edge of the rectangle as a Line.
     * This is the vertical line on the right side of the rectangle.
     *
     * @return the right Line of the rectangle.
     */
    public Line getRightLine() {
        return lines.get(2);
    }

    /**
     * Returns the top edge of the rectangle as a Line.
     * This is the horizontal line at the top of the rectangle.
     *
     * @return the top Line of the rectangle.
     */
    public Line getTopLine() {
        return lines.get(3);
    }
    /**
     * Checks if a given point is inside the rectangle.
     * The method verifies whether the x and y coordinates of the point are within
     * the bounds of the rectangle, inclusive of its edges.
     *
     * @param point the point to check
     * @return {@code true} if the point is inside the rectangle or on its edges,
     *         {@code false} otherwise
     */
    public Boolean isInside(Point point) {
        return DoubleComparator.lessThanOrEqual(point.getX(), this.getUpperLeft().getX() + this.getWidth())
                && DoubleComparator.lessThanOrEqual(point.getY(), this.getUpperLeft().getY() + this.getHeight())
                && DoubleComparator.greaterThanOrEqual(point.getX(), this.getUpperLeft().getX())
                && DoubleComparator.greaterThanOrEqual(point.getY(), this.getUpperLeft().getY());
    }
}
