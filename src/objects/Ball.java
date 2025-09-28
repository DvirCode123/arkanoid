package objects;

import biuoop.DrawSurface;
import collections.GameEnvironment;
import game.GameLevel;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import interfaces.Collidable;
import interfaces.Sprite;
import physics.CollisionInfo;
import physics.Velocity;

import java.awt.*;

/**
 * A class that represents a ball (actually a circle) with a center point, color, and velocity.
 * The ball can be drawn on a surface and move inside given boundary frames.
 * */
public class Ball implements Sprite {
    private final int radius;
    private Point center;
    private Color color;
    private Velocity velocity;
    private final GameEnvironment game;

    /**
     * Constructs a new Ball with a given center, radius, and color.
     * @param center the center point of the ball (use the Point class from the first assignment)
     * @param r the radius (size) of the ball
     * @param color the color of the ball (use the Color class from java.awt)
     * @param game the game environment
     */
    public Ball(Point center, int r, Color color, GameEnvironment game) {
        this(center.getX(), center.getY(), r, color, game);
    }

    /**
     * Constructs a new Ball using x and y coordinates for the center,
     * along with a specified radius and color.
     * This constructor is useful when the center point is not already
     * represented as a {@code Point} object, and you want to define the
     * position directly using coordinates.
     * @param x the x-coordinate of the center point
     * @param y the y-coordinate of the center point
     * @param r the radius (size) of the ball
     * @param color the color of the ball
     * @param game the game environment
     */
    public Ball(double x, double y, int r, Color color, GameEnvironment game) {
        this.radius = r;
        this.center = new Point(x, y);
        this.color = color;
        this.game = game;
    }

    /**
     * Returns the x-coordinate of the ball's center.
     * @return the x value of the center point
     */
    public int getX() {
        return  (int) Math.round(this.center.getX());
    }

    /**
     * Returns the y-coordinate of the ball's center.
     * @return the y value of the center point
     */
    public int getY() {
        return  (int) Math.round(this.center.getY());
    }

    /**
     * Returns the radius (size) of the ball.
     * @return the radius of the ball
     */
    public int getSize() {
        return this.radius;
    }

    /**
     * Returns the color of the ball.
     * @return the color of the ball
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Sets the velocity of the ball using a {@code Velocity} object.
     * @param v the velocity to set
     */
    public void setVelocity(Velocity v) {
        this.setVelocity(v.getDx(), v.getDy());
    }

    /**
     * Sets the velocity of the ball using horizontal and vertical components.
     * @param dx the change in position along the x-axis
     * @param dy the change in position along the y-axis
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * Returns the current velocity of the ball.
     * @return the velocity of the ball
     */
    public Velocity getVelocity() {
        return new Velocity(this.velocity.getDx(), this.velocity.getDy());
    }

    /**
     * Returns the center point of the ball.
     * @return the center point
     */
    public Point getCenter() {
        return this.center;
    }

    /**
     * Moves the ball one step based on its current velocity.
     * Checks for collisions with any defined frames and updates direction accordingly.
     */
    public void moveOneStep() {
        Collidable collided = game.getCollidableContaintPoint(this.center);
        if (collided != null) {
            ejectBallOutOfRectangle(collided.getCollisionRectangle());
            return;
        }

        Point futureCenter = this.velocity.applyToPoint(this.center);
        Line trajectory = new Line(this.center, futureCenter);

        // Check for the closest collision along the trajectory
        CollisionInfo info = game.getClosestCollision(trajectory);

        if (info == null) {
            // No collision, move the ball freely
            this.center = futureCenter;
        } else {
            // Adjust the ball's position to just before the collision point
            this.center = calculateAlmostHitPoint(info.collisionPoint());

            // Update the velocity after the collision (ball's response to hitting the surface)
            this.velocity = info.collisionObject().hit(this, info.collisionPoint(), this.velocity);
        }
    }

    private void ejectBallOutOfRectangle(Rectangle rect) {
        double ballX = this.center.getX();
        double ballY = this.center.getY();
        double rectLeft = rect.getUpperLeft().getX();
        double rectRight = rectLeft + rect.getWidth();
        double rectTop = rect.getUpperLeft().getY();

        double distanceToLeft = Math.abs(ballX - rectLeft);
        double distanceToRight = Math.abs(ballX - rectRight);
        double distanceToTop = Math.abs(ballY - rectTop);

        if (distanceToTop <= distanceToLeft && distanceToTop <= distanceToRight) {
            this.center = new Point(ballX, rectTop - this.radius - 1);
        } else if (distanceToLeft <= distanceToRight) {
            this.center = new Point(rectLeft - this.radius - 1, rectTop - this.radius - 1);
        } else {
            this.center = new Point(rectRight + this.radius + 1, rectTop - this.radius - 1);
        }
    }



    private Point calculateAlmostHitPoint(Point collisionPoint) {
        double epsilon = 0.1;
        double dx = velocity.getDx();
        double dy = velocity.getDy();

        return new Point(
            collisionPoint.getX() - Math.signum(dx) * epsilon,
            collisionPoint.getY() - Math.signum(dy) * epsilon
        );
    }


    /**
     * Draws the ball (as a filled circle) on the given drawing surface.
     * @param surface the DrawSurface to draw the ball on
     */
    @Override
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(getX(), getY(), radius);
        surface.setColor(this.color.darker());
        surface.drawCircle(getX(), getY(), radius);
    }

    /**
     * Notifies the sprite that time has passed, allowing it to update its state.
     * This method is called periodically to allow the sprite to update its internal
     * state, such as moving, changing color, or any other time-dependent behavior.
     */
    @Override
    public void timePassed() {
        moveOneStep();
    }

    /**
     * Adds the ball to the game as a sprite. This method ensures that the
     * ball is included in the game's sprite collection, enabling it to be
     * rendered and updated during the game loop.
     * @param gameLevel the {@code Game} instance to which the ball should be added
     */
    public void addToGame(GameLevel gameLevel) {
        gameLevel.addSprite(this);
    }

    /**
     * Removes the ball from a given game environment by removing it from the
     * sprite collection of the specified game.
     *
     * @param gameLevel the game from which the ball should be removed
     */
    public void removeFromGame(GameLevel gameLevel) {
        gameLevel.removeSprite(this);
    }

    /**
     * Sets the color of the ball.
     *
     * @param color the new color to set for the ball
     */
    public void setColor(Color color) {
        this.color = color;
    }
}