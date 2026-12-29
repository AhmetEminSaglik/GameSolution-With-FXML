package scene.menu.playgame.solutionChoice;

import algorithm.game.gamerepo.player.robot.solution.SolutionAlgorithm;
import javafx.fxml.FXML;
import javafx.scene.control.ToggleGroup;
import scene.ScreenController;
import scene.menu.playgame.PlayGameMenuController;
import scene.menu.selectedgeevalue.EdgeValueController;

public class SolutionChoiceController extends ScreenController {

    /** Her secenegin {@code userData}'si bir {@link SolutionAlgorithm} adidir. */
    @FXML
    private ToggleGroup solutionGroup;

    @Override
    public String fxmlPath() {
        return "/scene/menu/playgame/solutionChoice/SolutionChoice.fxml";
    }

    @FXML
    void goBack() {
        goTo(new PlayGameMenuController());
    }

    @FXML
    void next() {
        String selected = (String) solutionGroup.getSelectedToggle().getUserData();
        goTo(EdgeValueController.forRobot(SolutionAlgorithm.valueOf(selected)));
    }
}
