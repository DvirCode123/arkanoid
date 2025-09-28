package interfaces;

import biuoop.DrawSurface;

/**
 * The {@code Sprite} interface represents an object that can be drawn on a surface
 * and can update its state over time.
 * A sprite typically represents objects that can be rendered to the screen, such as
 * game entities (balls, blocks, etc.), and can update their state, such as position,
 * color, or other properties, as time progresses.
 */
public interface Sprite {

    /**
     * Draws the sprite to the given drawing surface.
     * This method is called to render the sprite onto the screen. It receives a
     * {@code DrawSurface} object where the sprite will be drawn. The sprite should
     * know how to render itself using the provided surface.
     * @param d the {@code DrawSurface} object on which the sprite should be drawn
     */
    void drawOn(DrawSurface d);

    /**
     * Notifies the sprite that time has passed, allowing it to update its state.
     * This method is called periodically to allow the sprite to update its internal
     * state, such as moving, changing color, or any other time-dependent behavior.
     */
    void timePassed();
}
