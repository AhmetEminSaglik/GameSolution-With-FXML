package scene.game;

import algorithm.game.gamerepo.player.robot.solution.SolutionAlgorithm;
import algorithm.live.LiveSolver;
import algorithm.live.Snapshot;
import algorithm.live.Speed;

/** Robot oynar: secilen cozum kendi thread'inde calisir, ekran onun son halini cizer. */
public class RobotPlayingStyle extends PlayingStyle {

    private final SolutionAlgorithm algorithm;
    private LiveSolver solver;
    private Speed speed = Speed.NORMAL;

    public RobotPlayingStyle(SolutionAlgorithm algorithm, int size) {
        super(size);
        this.algorithm = algorithm;
    }

    @Override
    String playerName() {
        return algorithm.title();
    }

    @Override
    void start() {
        stop();
        solver = algorithm.newSolver(size);
        solver.setSpeed(speed);
        solver.start();
    }

    @Override
    void stop() {
        if (solver != null) {
            solver.stop();
        }
    }

    @Override
    Snapshot current() {
        return solver.latest();
    }

    void setSpeed(Speed speed) {
        this.speed = speed;
        solver.setSpeed(speed);
    }

    /** @return artik duruyor mu */
    boolean togglePause() {
        solver.setPaused(!solver.isPaused());
        return solver.isPaused();
    }
}
