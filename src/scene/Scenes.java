package scene;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.io.UncheckedIOException;

/** Ekranlar arasi gecis. */
public final class Scenes {

    private Scenes() {
    }

    /** Ekrani kurar ve pencerede gosterir; FXML dosyasini controller soyler. */
    public static void show(Scene scene, ScreenController controller) {
        FXMLLoader loader = new FXMLLoader(Scenes.class.getResource(controller.fxmlPath()));
        loader.setController(controller);
        try {
            Parent root = loader.load();
            scene.setRoot(root);
        } catch (IOException e) {
            throw new UncheckedIOException("Ekran acilamadi: " + controller.fxmlPath(), e);
        }
    }
}
