package scene.menu.selectedgeevalue;

import algorithm.game.Game;
import algorithm.game.gamerepo.player.robot.solution.SolutionAlgorithm;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import scene.ScreenController;
import scene.game.GameController;
import scene.game.PersonPlayingStyle;
import scene.game.PlayingStyle;
import scene.game.RobotPlayingStyle;
import scene.menu.playgame.PlayGameMenuController;

import java.util.function.IntFunction;

/** Tahta boyutu secimi. */
public class EdgeValueController extends ScreenController {

    private final int maxSize;
    private final IntFunction<PlayingStyle> newPlay;

    /** Her secenegin {@code userData}'si tahta kenaridir. */
    @FXML
    private ToggleGroup edgeValueGroup;

    private EdgeValueController(int maxSize, IntFunction<PlayingStyle> newPlay) {
        this.maxSize = maxSize;
        this.newPlay = newPlay;
    }

    public static EdgeValueController forPerson() {
        return new EdgeValueController(Game.MAX_SIZE, PersonPlayingStyle::new);
    }

    public static EdgeValueController forRobot(SolutionAlgorithm algorithm) {
        return new EdgeValueController(algorithm.maxSize(), size -> new RobotPlayingStyle(algorithm, size));
    }

    @Override
    public String fxmlPath() {
        return "/scene/menu/selectedgeevalue/EdgeValue.fxml";
    }

    @FXML
    void initialize() {
        for (Toggle toggle : edgeValueGroup.getToggles()) {
            ((Node) toggle).setDisable(sizeOf(toggle) > maxSize);
        }
    }

    @FXML
    void startGame() {
        goTo(new GameController(newPlay.apply(sizeOf(edgeValueGroup.getSelectedToggle()))));
    }

    @FXML
    void goBack() {
        goTo(new PlayGameMenuController());
    }

    private static int sizeOf(Toggle toggle) {
        return Integer.parseInt((String) toggle.getUserData());
    }
}
