package game;

import GUI.AnimationRunner;
import biuoop.GUI;
import levels.LevelInformation;
import listeners.ScoreTrackingListener;
import GUI.*;
import utils.Counter;

import java.util.List;

public class GameFlow {
    private AnimationRunner runner;
    private GUI gui;
    private Counter scoreCounter;

    public GameFlow(AnimationRunner runner, GUI gui){
        this.runner = runner;
        this.gui = gui;
        this.scoreCounter = new Counter();
    }

    public void runLevels(List<LevelInformation> levels){
        for(LevelInformation levelInformation : levels){
            GameLevel level = new GameLevel(levelInformation, this.runner, this.gui, this.scoreCounter);
            level.initialize();
            boolean nextLevel = level.run();

            if(!nextLevel){
                String text = "Game Over. \nYour score is: " + scoreCounter.getValue() + "\n";
                this.runner.run(new EndScreen(this.gui.getKeyboardSensor(), text));
                gui.close();
            }
        }

        String text = "You Win! \nYour score is: " + scoreCounter.getValue() + "\n";
        this.runner.run(new EndScreen(this.gui.getKeyboardSensor(), text));
        gui.close();
    }
}
