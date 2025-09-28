package game;

import java.awt.*;

/**
 * The GameSettings class defines constants used for configuring the game.
 * These constants include dimensions, sizes, and other parameters that
 * specify the properties of the game's elements and layout.
 */
public class GameSettings {
    //The screen:
    public static final int SCREEN_WIDTH = 800;
    public static final int SCREEN_HEIGHT = 600;
    public static final int BORDER_SIZE = 25;

    //The ball:
    public static final int BALL_SIZE = 4;

    //The blocks:
    public static final int SHADOW_PADDING = 0;

    //The paddle:
    public static final int PADDLE_HEIGHT = 20;
    public static final int PADDLE_PADDING = -5;

    //Score:
    public static final int SCORE_PER_BLOCK = 5;
    public static final int SCORE_TEXT_X = SCREEN_WIDTH / 2 - 45;
    public static final int SCORE_TEXT_Y = BORDER_SIZE / 2 + 6;
    public static final int SCORE_TEXT_SIZE = 17;


    //Colors:
    public static final Color[] BLOCK_COLORS = {
            new Color(0, 43, 91),
            new Color(26, 95, 122),
            new Color(21, 152, 149),
            new Color(87, 197, 182),
            new Color(154, 220, 211),
            new Color(204, 237, 233)
    };

    public static final Color BORDER_COLOR = new Color(187, 62, 0);
    public static final Color SCREEN_COLOR = new Color(207, 120, 77);
    public static final Color PADDLE_COLOR = new Color(187, 62, 0);

    //Animation:
    public static final int FRAMES_PER_SECOND = 60;
    public static final int MILLISECONDS_PER_FRAME = 1000 / FRAMES_PER_SECOND;
}
