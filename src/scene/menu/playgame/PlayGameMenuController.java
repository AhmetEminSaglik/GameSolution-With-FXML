package scene.menu.playgame;

import javafx.fxml.FXML;
import scene.ScreenController;
import scene.menu.main.MainMenuController;
import scene.menu.playgame.solutionChoice.SolutionChoiceController;
import scene.menu.selectedgeevalue.EdgeValueController;

public class PlayGameMenuController extends ScreenController {

    @Override
    public String fxmlPath() {
        return "/scene/menu/playgame/PlayGameMenu.fxml";
    }

    @FXML
    void playGameByPerson() {
        goTo(EdgeValueController.forPerson());
    }

    @FXML
    void playGameByRobot() {
        goTo(new SolutionChoiceController());
    }

    @FXML
    void goBackMenu() {
        goTo(new MainMenuController());
    }
}
