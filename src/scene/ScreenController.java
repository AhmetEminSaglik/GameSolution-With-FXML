package scene;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;

/** Bir ekranin controller'i. */
public abstract class ScreenController {

    @FXML
    private AnchorPane anchorPane;

    public abstract String fxmlPath();

    protected void goTo(ScreenController next) {
        Scenes.show(anchorPane.getScene(), next);
    }
}
