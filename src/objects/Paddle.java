package objects;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import game.GameLevel;
import game.GameSettings;
import geometry.Point;
import geometry.Rectangle;
import interfaces.Collidable;
import interfaces.Sprite;
import physics.Velocity;

import java.awt.*;

/**
 * The Paddle class represents a player-controlled paddle in the game.
 * It can move left and right based on keyboard input and handles collisions with other game objects.
 * The paddle implements both Sprite and Collidable interfaces.
 */
public class Paddle implements Sprite, Collidable {
    private static final int REGIONS = 5;
    private static final int[] REGION_ANGLES = {300, 330, 0, 30, 60};
    private final KeyboardSensor keyboard;
    private Rectangle collisionRectangle;
    private final Color color;
    private final double moveSpeed;
    private final int paddleWidth;

    /**
     * Constructs a new Paddle with specified parameters.
     *
     * @param keyboard The keyboard sensor for detecting player input
     * @param collisionRectangle The rectangle representing the paddle's position and size
     * @param color The color of the paddle
     */
    public Paddle(KeyboardSensor keyboard, Rectangle collisionRectangle, Color color, double moveSpeed, int paddleWidth) {
        this.keyboard = keyboard;
        this.color = color;
        this.collisionRectangle = collisionRectangle;
        this.moveSpeed = moveSpeed;
        this.paddleWidth = paddleWidth;
    }

    /**
     * Moves the paddle left while keeping it within screen boundaries.
     */
    public void moveLeft() {
        updatePaddlePosition(-moveSpeed);
    }

    /**
     * Moves the paddle right while keeping it within screen boundaries.
     */
    public void moveRight() {
        updatePaddlePosition(moveSpeed);
    }

    /**
     * Updates the paddle's position based on the movement speed.
     *
     * @param moveSpeed The speed and direction of movement (positive for right, negative for a left)
     */
    private void updatePaddlePosition(double moveSpeed) {
        double x = collisionRectangle.getUpperLeft().getX();
        double newX = x + moveSpeed;

        // Check if the paddle crosses the left or right edge
        if (newX + collisionRectangle.getWidth() < paddleWidth) {
            newX = GameSettings.SCREEN_WIDTH - paddleWidth;
        } else if (newX > GameSettings.SCREEN_WIDTH - paddleWidth) {
            newX = 0 - collisionRectangle.getWidth() + paddleWidth;
        }

        Point newPoint = new Point(newX, collisionRectangle.getUpperLeft().getY());
        this.collisionRectangle
                = new Rectangle(newPoint, collisionRectangle.getWidth(), collisionRectangle.getHeight());
    }

    @Override
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        } else if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    @Override
    public void drawOn(DrawSurface d) {
        int x = (int) Math.round(collisionRectangle.getUpperLeft().getX());
        int y = (int) Math.round(collisionRectangle.getUpperLeft().getY());
        int width = (int) collisionRectangle.getWidth();
        int height = (int) collisionRectangle.getHeight();

        d.setColor(color.darker());
        d.fillRectangle(x, y, width, height);

        d.setColor(color);
        d.fillRectangle(x, y, width - GameSettings.SHADOW_PADDING, height - GameSettings.SHADOW_PADDING);

        d.setColor(color.darker().darker());
        d.drawRectangle(x, y, width - GameSettings.SHADOW_PADDING, height - GameSettings.SHADOW_PADDING);
        d.drawRectangle(x, y, width, height);
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return collisionRectangle;
    }

    /**
     * Handles collision between the ball and the paddle.
     * The paddle is divided into 5 regions that affect the ball's return angle differently.
     * @param collisionPoint The point where the collision occurred
     * @param currentVelocity The current velocity of the ball
     * @return The new velocity after the collision
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        if (isTopCollision(collisionPoint)) {
            return handleTopCollision(collisionPoint, currentVelocity);
        }
        return handleSideCollision(collisionPoint, currentVelocity);
    }

    /**
     * Checks if the collision occurred on the top of the paddle.
     *
     * @param collisionPoint The point of collision
     * @return true if the collision is on the top edge
     */
    private boolean isTopCollision(Point collisionPoint) {
        return collisionRectangle.getTopLine().isPointOnLine(collisionPoint);
    }

    /**
     * Handles collision with the top of the paddle by calculating a new angle based on a region.
     *
     * @param collisionPoint The point of collision
     * @param currentVelocity The current velocity of the ball
     * @return The new velocity after top collision
     */
    private Velocity handleTopCollision(Point collisionPoint, Velocity currentVelocity) {
        double regionWidth = collisionRectangle.getWidth() / REGIONS;
        double collisionX = collisionPoint.getX() - collisionRectangle.getUpperLeft().getX();
        int region = Math.max(0, Math.min(REGIONS - 1, (int) (collisionX / regionWidth)));
        Velocity newVel = Velocity.fromAngleAndSpeed(REGION_ANGLES[region], currentVelocity.getSpeed());
        if (newVel.getDy() > 0) {
            return new Velocity(newVel.getDx(), -newVel.getDy());
        }
        return newVel;
    }

    /**
     * Handles collision with the sides of the paddle.
     *
     * @param collisionPoint The point of collision
     * @param currentVelocity The current velocity of the ball
     * @return The new velocity after a side collision
     */
    private Velocity handleSideCollision(Point collisionPoint, Velocity currentVelocity) {
        double dx = currentVelocity.getDx();
        double dy = currentVelocity.getDy();

        if (collisionRectangle.getLeftLine().isPointOnLine(collisionPoint)
                || collisionRectangle.getRightLine().isPointOnLine(collisionPoint)) {
            dx = -dx;
        }
        if (collisionRectangle.getBottomLine().isPointOnLine(collisionPoint)) {
            dy = -dy;
        }

        return new Velocity(dx, dy);
    }

    /**
     * Adds this paddle to the game's sprite and collidable collections.
     *
     * @param g The game object to add the paddle to
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}