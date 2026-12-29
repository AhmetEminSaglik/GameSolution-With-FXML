package scene.menu.main;

import javafx.application.Platform;
import javafx.fxml.FXML;
import scene.ScreenController;
import scene.menu.playgame.PlayGameMenuController;

public class MainMenuController extends ScreenController {

    @Override
    public String fxmlPath() {
        return "/scene/menu/main/MainMenu.fxml";
    }

    @FXML
    void openPlayGameMenu() {
        goTo(new PlayGameMenuController());
    }

    @FXML
    void exitFromApplication() {
        Platform.exit();
    }
}
