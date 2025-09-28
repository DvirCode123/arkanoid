package collections;

import biuoop.DrawSurface;
import interfaces.Sprite;

import java.util.ArrayList;

/**
 * The {@code SpriteCollection} class represents a collection of {@code Sprite} objects.
 * It is responsible for managing a group of sprites, notifying them of time passage, and
 * drawing them on a given {@code DrawSurface}.
 * A {@code SpriteCollection} allows for the organization of multiple sprite objects,
 * making it easier to handle their behavior in the game loop, such as updating their states
 * and rendering them to the screen.
 */
public class SpriteCollection {
    private ArrayList<Sprite> sprites;

    /**
     * Constructs a new {@code SpriteCollection} instance.
     * This constructor initializes an empty list of sprites that can later be populated
     * by adding individual {@code Sprite} objects using the {@code addSprite} method.
     */
    public SpriteCollection() {
        sprites = new ArrayList<Sprite>();
    }

    /**
     * Adds a {@code Sprite} object to the collection.
     * This method allows for adding new sprites to the collection. Once added,
     * the sprite will be included in future calls to {@code notifyAllTimePassed}
     * and {@code drawAllOn}.
     *
     * @param s the {@code Sprite} object to add to the collection
     */
    public void addSprite(Sprite s) {
        sprites.add(s);
    }

    /**
     * Removes a {@code Sprite} object from the collection.
     * This method is used to remove a specific sprite from the {@code SpriteCollection}.
     * Once removed, the sprite will no longer be included in subsequent calls to
     * {@code notifyAllTimePassed} and {@code drawAllOn}.
     *
     * @param s the {@code Sprite} object to be removed from the collection
     */
    public void removeSprite(Sprite s) {
        sprites.remove(s);
    }

    /**
     * Notifies all sprites in the collection that time has passed.
     * This method calls the {@code timePassed()} method on every sprite in the collection.
     * It allows each sprite to update its internal state, such as position or behavior,
     * as time progresses (e.g., for movement or animations).
     */
    public void notifyAllTimePassed() {
        ArrayList<Sprite> copy = new ArrayList<>(this.sprites);
        for (Sprite s : copy) {
            s.timePassed();
        }
    }

    /**
     * Draws all sprites in the collection onto the provided {@code DrawSurface}.
     * This method calls the {@code drawOn(DrawSurface)} method on each sprite,
     * which causes each sprite to be rendered on the given drawing surface.
     * This is typically used to render all sprites to the screen during each game frame.
     *
     * @param d the {@code DrawSurface} to draw all the sprites on
     */
    public void drawAllOn(DrawSurface d) {
        ArrayList<Sprite> copy = new ArrayList<>(this.sprites);
        for (Sprite s : copy) {
            s.drawOn(d);
        }
    }
}
