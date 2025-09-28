package objects;

import game.GameLevel;
import geometry.Rectangle;

import java.awt.*;

/**
 * The Screen class is a specialized type of Block. It represents a rectangular area
 * that can act as both a collidable object and a sprite.
 * Unlike a standard Block, the Screen does not add itself as a Collidable object
 * when added to a game, and it is primarily designed to be a visual component.
 */
public class Screen extends Block {
    /**
     * Constructs a Block instance with a specified collision rectangle and color.
     *
     * @param collisionRectangle the rectangle that defines the boundaries of the block for collision detection
     * @param color              the color of the block
     */
    public Screen(Rectangle collisionRectangle, Color color) {
        super(collisionRectangle, color);
    }

    @Override
    public void addToGame(GameLevel gameLevel) {
        gameLevel.addSprite(this);
    }
}
