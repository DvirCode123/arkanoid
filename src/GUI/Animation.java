package GUI;

import biuoop.DrawSurface;

/**
 * Represents an animation that consists of a sequence of frames to be
 * displayed and updated over time. Classes implementing this interface
 * define the behavior of rendering each frame and controlling the end of
 * the animation.
 */
public interface Animation {
    /**
     * Executes a single frame of the animation logic. This method is responsible
     * for updating the state of the animation and drawing the current frame onto
     * the provided drawing surface.
     *
     * @param d the DrawSurface on which the current frame is drawn
     */
    void doOneFrame(DrawSurface d);
    /**
     * Determines whether the animation should stop running. This method is
     * meant to act as a condition for exiting the animation loop, signaling
     * the completion or interruption of the animation.
     *
     * @return a boolean indicating if the animation should stop. Returns true
     *         if the animation has completed or needs to halt; otherwise, returns false.
     */
    boolean shouldStop();
}
