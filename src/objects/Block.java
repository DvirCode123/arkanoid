    package objects;

    import biuoop.DrawSurface;
    import game.GameLevel;
    import game.GameSettings;
    import geometry.Line;
    import geometry.Point;
    import geometry.Rectangle;
    import interfaces.Collidable;
    import interfaces.Sprite;
    import listeners.HitListener;
    import listeners.HitNotifier;
    import physics.Velocity;

    import java.awt.*;
    import java.util.ArrayList;
    import java.util.List;

    /**
     * The Block class represents a rectangular object that can be collided with.
     * It implements the Collidable interface and provides collision detection
     * and response logic.
     * A Block has a color and a collision rectangle that defines its shape.
     * When a Ball hits the block, the velocity is updated according to the
     * edge it hits (horizontal edge inverts vertical velocity, vertical edge
     * inverts horizontal velocity).
     */
    public class Block implements Collidable, Sprite, HitNotifier {
        private final Rectangle collisionRectangle;
        private final Color color;
        private List<HitListener> hitListeners;

        /**
         * Constructs a Block instance with a specified collision rectangle and color.
         *
         * @param collisionRectangle the rectangle that defines the boundaries of the block for collision detection
         * @param color the color of the block
         */
        public Block(Rectangle collisionRectangle, Color color) {
            this.collisionRectangle = collisionRectangle;
            this.color = color;
            this.hitListeners = new ArrayList<>();
        }

        /**
         * Returns the shape (a rectangle) that defines the bounds
         * of the object for collision detection.
         *
         * @return the rectangle representing the object's collision shape
         */
        @Override
        public Rectangle getCollisionRectangle() {
            return collisionRectangle;
        }

        /**
         * Notifies the object that a collision occurred at the given point,
         * with the specified current velocity. The object calculates the response
         * and returns a new velocity after applying any collision logic (e.g., bounce).
         *
         * @param collisionPoint  the point where the collision occurred
         * @param currentVelocity the current velocity of the object before collision
         * @return the new velocity after the collision
         */
        @Override
        public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
            if (!ballColorMatch(hitter)) {
                this.notifyHit(hitter);
            }

            Line top = collisionRectangle.getTopLine();          // top edge of rect
            Line bottom = collisionRectangle.getBottomLine();   // bottom edge
            Line left = collisionRectangle.getLeftLine();      // left edge
            Line right = collisionRectangle.getRightLine();   // right edge

            double dx = currentVelocity.getDx();
            double dy = currentVelocity.getDy();

            if (top.isPointOnLine(collisionPoint) || bottom.isPointOnLine(collisionPoint)) {
                dy = -dy;
            }

            if (left.isPointOnLine(collisionPoint) || right.isPointOnLine(collisionPoint)) {
                dx = -dx;
            }

            return new Velocity(dx, dy);
        }

        /**
         * Checks if the color of the current block matches the color of the specified ball.
         *
         * @param ball the ball whose color needs to be compared with the block's color
         * @return true if the colors match, false otherwise
         */
        public boolean ballColorMatch(Ball ball) {
            return this.color.equals(ball.getColor());
        }

        /**
         * Renders the block on a given {@code DrawSurface}. This method draws
         * the block using its color and collision rectangle, with additional
         * visual effects such as shadows.
         * @param d the {@code DrawSurface} on which the block is drawn
         */
        @Override
        public void drawOn(DrawSurface d) {
            int x = (int) Math.round(collisionRectangle.getUpperLeft().getX());
            int y = (int) Math.round(collisionRectangle.getUpperLeft().getY());
            int w = (int) collisionRectangle.getWidth();
            int h = (int) collisionRectangle.getHeight();

            d.setColor(color.darker());
            d.fillRectangle(x, y, w, h);

            d.setColor(color);
            d.fillRectangle(x, y, w - GameSettings.SHADOW_PADDING, h - GameSettings.SHADOW_PADDING);

            d.setColor(color.darker().darker());
            d.drawRectangle(x, y, w - GameSettings.SHADOW_PADDING, h - GameSettings.SHADOW_PADDING);
            d.drawRectangle(x, y, w, h);
        }

        /**
         * Notifies the sprite that time has passed, allowing it to update its state.
         * This method is called periodically to allow the sprite to update its internal
         * state, such as moving, changing color, or any other time-dependent behavior.
         */
        @Override
        public void timePassed() {
            return;
        }

        /**
         * Adds this object to the specified game instance as both a sprite and a collidable.
         * The object will be rendered on the screen and participate in collision handling
         * during the game's runtime.
         * @param gameLevel the {@code Game} instance to which this object is added
         */
        public void addToGame(GameLevel gameLevel) {
            gameLevel.addSprite(this);
            gameLevel.addCollidable(this);
        }

        /**
         * Removes this object from the specified game instance.
         * The object will no longer participate as a sprite or a collidable in the game.
         *
         * @param gameLevel the {@code Game} instance from which this object is removed
         */
        public void removeFromGame(GameLevel gameLevel) {
            gameLevel.removeSprite(this);
            gameLevel.removeCollidable(this);
        }

        private void notifyHit(Ball  hitter) {
            List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
            for (HitListener  hl  : listeners) {
                hl.hitEvent(this, hitter);
            }
        }

        /**
         * Adds a {@code HitListener} to this notifier. The listener will be notified
         * of hit events when they occur.
         *
         * @param hl the {@code HitListener} to be added for receiving notifications
         *           about hit events
         */
        @Override
        public void addHitListener(HitListener hl) {
            this.hitListeners.add(hl);
        }

        /**
         * Removes a {@code HitListener} from this notifier. The listener will no longer
         * receive notifications about hit events.
         *
         * @param hl the {@code HitListener} to be removed from receiving notifications
         *           about hit events
         */
        @Override
        public void removeHitListener(HitListener hl) {
            this.hitListeners.remove(hl);
        }

        /**
         * Returns the color of the block.
         *
         * @return the color of this block
         */
        public Color getColor() {
            return this.color;
        }
    }