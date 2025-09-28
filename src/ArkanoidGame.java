import GUI.AnimationRunner;
import biuoop.GUI;
import game.GameFlow;
import game.GameLevel;
import game.GameSettings;
import levels.Level1;
import levels.Level2;
import levels.LevelInformation;

import java.util.ArrayList;
import java.util.List;

/**
 * The class contains the main method that serves as the
 * entry point for the application. It manages the initialization
 * and execution of the game logic by creating and utilizing an
 * instance of the Game class.
 */
public class ArkanoidGame {
    /**
     * The main method serves as the entry point for the application.
     * It initializes a new instance of the Game class and starts the game.
     *
     * @param args command-line arguments passed to the program, which are not used in this implementation
     */
    public static void main(String[] args) {
        GUI gui = new GUI("Arkanoid", GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
        GameFlow gameFlow = new GameFlow(new AnimationRunner(gui), gui);

        List<LevelInformation> levels = new ArrayList<>();
        levels.add(new Level1());
        levels.add(new Level2());

        gameFlow.runLevels(levels);
    }
}
