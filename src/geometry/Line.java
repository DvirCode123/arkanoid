package geometry;

import utils.DoubleComparator;

import java.util.List;

/**
 * Represents a line in a 2D space defined by two points.
 * The class provides methods for calculating the line's length, slope, y-intercept,
 * and checking whether two lines are intersecting or equal.
 */
public class Line {
    private final Point a;
    private final Point b;
    private final double length;
    private double slope;
    private double yIntercept;
    private final boolean isVertical;

    /**
     * Constructs a line using two points.
     *
     * @param start the starting point of the line.
     * @param end   the ending point of the line.
     */
    public Line(Point start, Point end) {
        this(start.getX(), start.getY(), end.getX(), end.getY());
    }

    /**
     * Constructs a line using coordinates of the two points.
     *
     * @param x1 the x-coordinate of the starting point of the line.
     * @param y1 the y-coordinate of the starting point of the line.
     * @param x2 the x-coordinate of the ending point of the line.
     * @param y2 the y-coordinate of the ending point of the line.
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.a = new Point(x1, y1);
        this.b = new Point(x2, y2);
        this.length = a.distance(b);
        if (x1 == x2) {
            isVertical = true;
        } else {
            isVertical = false;
            this.slope = (y2 - y1) / (x2 - x1);
            this.yIntercept = y1 - (slope * x1);
        }
    }


    /**
     * Returns the length of the line.
     * @return the length of the line.
     */
    public double length() {
        return length;
    }

    /**
     * Returns the midpoint of the line.
     * @return the middle point of the line.
     */
    public Point middle() {
        return new Point((a.getX() + b.getX()) / 2, (a.getY() + b.getY()) / 2);
    }

    /**
     * Returns the starting point of the line.
     * @return the starting point of the line.
     */
    public Point start() {
        return new Point(a.getX(), a.getY());
    }

    /**
     * Returns the ending point of the line.
     * @return the ending point of the line.
     */
    public Point end() {
        return new Point(b.getX(), b.getY());
    }

    /**
     * Returns the slope of the line.
     * @return the slope of the line.
     */
    public double getSlope() {
        return this.slope;
    }

    /**
     * Returns the y-intercept of the line.
     * @return the y-intercept of the line.
     */
    public double getYIntercept() {
        return this.yIntercept;
    }

    /**
     * Checks if the line is vertical.
     *
     * @return true if the line is vertical, false otherwise.
     */
    public boolean isVertical() {
        return this.isVertical;
    }

    /**
     * Checks if the current line intersects with another line.
     * @param other the other line to check intersection with.
     * @return true if the lines intersect, false otherwise.
     */
    public boolean isIntersecting(Line other) {
        if (this.equals(other)) {
            return true; //if the lines are equal, we will return true
        }
        if (this.isVertical && other.isVertical) {
            return isWithinSegment(this.a.getX(), this.a.getY(), other)
                    || isWithinSegment(this.b.getX(), this.b.getY(), other)
                    || isWithinSegment(other.b.getX(), other.b.getY(), this)
                    || isWithinSegment(other.a.getX(), other.a.getY(), this); //if one line is part of another
        }
        if (isVertical) {
            //if this line is vertical and the other is not
            double xIntersection = this.a.getX();
            double yIntersection = other.getSlope() * xIntersection + other.getYIntercept();
            return isWithinSegment(xIntersection, yIntersection, this)
                    && isWithinSegment(xIntersection, yIntersection, other);
        }
        if (other.isVertical) {
            //if the other is vertical and this is not
            double xIntersection = other.a.getX();
            double yIntersection = this.getSlope() * xIntersection + this.getYIntercept();
            return isWithinSegment(xIntersection, yIntersection, this)
                    && isWithinSegment(xIntersection, yIntersection, other);
        }
        if (this.slope == other.getSlope()) {
            //if the lines are parallels, we should return false:
            return isWithinSegment(this.a.getX(), this.a.getY(), other)
                    || isWithinSegment(this.b.getX(), this.b.getY(), other)
                    || isWithinSegment(other.b.getX(), other.b.getY(), this)
                    || isWithinSegment(other.a.getX(), other.a.getY(), this);
        }

        //We find the Intersection point and check if it in the segments
        double xIntersection = (this.yIntercept - other.getYIntercept()) / (other.getSlope() - this.slope);
        double yIntersection = this.slope * xIntersection + this.yIntercept;

        return isWithinSegment(xIntersection, yIntersection, this)
                && isWithinSegment(xIntersection, yIntersection, other);
    }

    /**
     * Checks if the current line intersects with two other lines.
     * @param other1 the second line to check intersection with.
     * @param other2 the third line to check intersection with.
     * @return true if the line intersects with both other lines, false otherwise.
     */
    public boolean isIntersecting(Line other1, Line other2) {
        return this.isIntersecting(other1) && this.isIntersecting(other2);
    }

    /**
     * Checks if a point (x, y) lies within the segment of the line.
     * @param x the x-coordinate of the point.
     * @param y the y-coordinate of the point.
     * @param line the line segment to check the point against.
     * @return true if the point lies within the segment, false otherwise.
     */
    private boolean isWithinSegment(double x, double y, Line line) {
        return (x >= Math.min(line.start().getX(), line.end().getX())
                && x <= Math.max(line.start().getX(), line.end().getX()))
                && (y >= Math.min(line.start().getY(), line.end().getY())
                && y <= Math.max(line.start().getY(), line.end().getY()));
    }

    /**
     * Returns the intersection point between this line and another line.
     * @param other the other line to find the intersection with.
     * @return the intersection point if the lines intersect, null otherwise.
     */
    public Point intersectionWith(Line other) {
        if (!this.isIntersecting(other)) {
            return null;
        }
        if (this.equals(other)) {
            return null;
        }

        double xIntersection;
        double yIntersection;

        if (this.getSlope() == other.getSlope()
                && !(this.isVertical && !other.isVertical || !this.isVertical && other.isVertical)) {
            if (!isOverlapping(other)) {
                return null;
            }
            if (this.start().equals(other.start()) || this.start().equals(other.end())) {
                xIntersection = this.a.getX();
                yIntersection = this.a.getY();
            } else if (this.end().equals(other.end()) || this.end().equals(other.start())) {
                xIntersection = this.b.getX();
                yIntersection = this.b.getY();
            } else {
                return null;
            }
        } else if (isVertical) {
            //if this line is vertical and the other is not
            xIntersection = this.a.getX();
            yIntersection = other.getSlope() * xIntersection + other.getYIntercept();
        } else if (other.isVertical) {
            //if the other is vertical and this is not
            xIntersection = other.a.getX();
            yIntersection = this.getSlope() * xIntersection + this.getYIntercept();
        } else {
            xIntersection = (this.yIntercept - other.getYIntercept()) / (other.getSlope() - this.slope);
            yIntersection = (xIntersection * this.slope) + this.getYIntercept();
        }
        return new Point(xIntersection, yIntersection);
    }

    /**
     * Returns the closest intersection point between this line and the given rectangle,
     * measured from the start of this line. Returns {@code null} if there is no intersection.
     *
     * @param rect the rectangle to check for intersection
     * @return the closest intersection point to the start of this line, or {@code null} if none
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        List<Point> intersectionPoints = rect.intersectionPoints(this);

        if (intersectionPoints.isEmpty()) {
            return null;
        }

        Point start = this.start();
        Point closestPoint = null;
        double minDistance = Double.MAX_VALUE;

        for (Point point : intersectionPoints) {
            double distance = point.distance(start);
            if (distance < minDistance) {
                minDistance = distance;
                closestPoint = point;
            }
        }

        return closestPoint;
    }


    /**
     * Checks if this line is equal to another line.
     * @param other the other line to compare with.
     * @return true if the lines are equal (same start and end points), false otherwise.
     */
    public boolean equals(Line other) {
        return (this.start().equals(other.start()) && this.end().equals(other.end()))
                || (this.start().equals(other.end()) && this.end().equals(other.start()));
    }

    private boolean isOverlapping(Line other) {
        return Math.min(this.start().getX(), this.end().getX()) >= Math.max(other.start().getX(), other.end().getX())
            || Math.max(this.start().getX(), this.end().getX()) <= Math.min(other.start().getX(), other.end().getX());
    }

    /**
     * Checks whether the given point lies on this line segment.
     * This includes two checks:
     * <ul>
     *     <li>Whether the point lies on the infinite line defined by this segment (using the line equation).</li>
     *     <li>Whether the point is within the segment bounds (start to end).</li>
     * </ul>
     * @param p the point to check.
     * @return true if the point is exactly on the line segment; false otherwise.
     */
    public boolean isPointOnLine(Point p) {
        // Handle vertical lines separately to avoid division by zero
        if (this.start().getX() == this.end().getX()) {
            return DoubleComparator.areEqual(p.getX(), this.start().getX())
                    && isWithinSegment(p.getX(), p.getY(), this);
        }

        double expectedY = this.slope * p.getX() + this.yIntercept;
        return DoubleComparator.areEqual(p.getY(), expectedY)
                && isWithinSegment(p.getX(), p.getY(), this);
    }
}

