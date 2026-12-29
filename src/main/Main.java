package main;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import scene.Scenes;
import scene.menu.main.MainMenuController;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        Scene scene = new Scene(new StackPane());
        scene.getStylesheets().add(Main.class.getResource("/resource/menu.css").toExternalForm());
        Scenes.show(scene, new MainMenuController());

        primaryStage.setTitle("Path Explorer");
        primaryStage.setScene(scene);
        primaryStage.initStyle(StageStyle.UNDECORATED);
        primaryStage.setWidth(1400);
        primaryStage.setHeight(900);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
