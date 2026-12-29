package scene.game;

import algorithm.live.Snapshot;
import algorithm.live.Speed;
import algorithm.print.NumberText;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import scene.ScreenController;
import scene.menu.main.MainMenuController;

/** Oyun ekrani. Her karede (saniyede en fazla 60) oyunun son halini sorar ve cizer. */
public class GameController extends ScreenController {

    private final PlayingStyle play;
    private final AnimationTimer frames = new AnimationTimer() {
        @Override
        public void handle(long now) {
            draw();
        }
    };
    private Board board;
    private Stopwatch stopwatch;

    @FXML
    private VBox vBoxToCenterButtons;
    @FXML
    private Label lblTimeField;
    @FXML
    private Label lblPlayerName;
    @FXML
    private Label lblTotalStepValue;
    @FXML
    private Label lblCurrentStepValue;
    @FXML
    private Label lblScoreValue;
    @FXML
    private Button btnStepBack;
    @FXML
    private Button btnPause;
    @FXML
    private HBox speedBox;
    /** Her dugmenin {@code userData}'si bir {@link Speed} adidir. */
    @FXML
    private ToggleGroup speedGroup;

    public GameController(PlayingStyle play) {
        this.play = play;
        play.attachTo(this);
    }

    @Override
    public String fxmlPath() {
        return "/scene/game/Game.fxml";
    }

    @FXML
    void initialize() {
        lblPlayerName.setText(play.playerName());
        board = new Board(vBoxToCenterButtons, play.size, play::onSquareClick);

        boolean robot = play instanceof RobotPlayingStyle;
        showOnly(btnStepBack, !robot);
        showOnly(btnPause, robot);
        showOnly(speedBox, robot);
        // Secili dugmeye basmak secimi kaldirmasin
        speedGroup.selectedToggleProperty().addListener((observable, before, selected) -> {
            if (selected == null) {
                speedGroup.selectToggle(before);
            } else if (play instanceof RobotPlayingStyle robotPlay) {
                robotPlay.setSpeed(Speed.valueOf((String) selected.getUserData()));
            }
        });

        resetGame();
        frames.start();
    }

    private static void showOnly(Node node, boolean visible) {
        node.setVisible(visible);
        node.setManaged(visible);
    }

    @FXML
    void goMainMenu() {
        frames.stop();
        play.stop();
        goTo(new MainMenuController());
    }

    @FXML
    void resetGame() {
        play.start();
        stopwatch = new Stopwatch();
        btnPause.setText("PAUSE");
        btnPause.setDisable(false);
    }

    @FXML
    void stepBack() {
        if (play instanceof PersonPlayingStyle person) {
            person.stepBack();
        }
    }

    @FXML
    void pause() {
        if (play instanceof RobotPlayingStyle robot) {
            boolean paused = robot.togglePause();
            btnPause.setText(paused ? "CONTINUE" : "PAUSE");
            if (paused) {
                stopwatch.pause();
            } else {
                stopwatch.resume();
            }
        }
    }

    private void draw() {
        Snapshot now = play.current();
        if (now.finished() && !btnPause.isDisabled()) {
            stopwatch.pause();
            btnPause.setText("FINISHED");
            btnPause.setDisable(true);
        }
        board.show(now.path());
        lblTotalStepValue.setText(NumberText.of(now.totalStep()));
        lblCurrentStepValue.setText(NumberText.of(now.path().length));
        lblScoreValue.setText(NumberText.of(now.solutions()));
        lblTimeField.setText("Elapsed Time : " + stopwatch);
    }

    /** Insan oyunu bitince; pencere kapanana kadar bekler. */
    void showResult(String title, Snapshot result) {
        stopwatch.pause();
        draw();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(vBoxToCenterButtons.getScene().getWindow());
        alert.setTitle("Path Explorer");
        alert.setHeaderText(title);
        alert.setContentText("Elapsed Time : " + stopwatch
                + "\nYour Step value is  " + result.path().length
                + "\nYour Score is  " + result.solutions());
        alert.showAndWait();
    }
}
