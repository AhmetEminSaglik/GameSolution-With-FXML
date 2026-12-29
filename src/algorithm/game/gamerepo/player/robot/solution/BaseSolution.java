package algorithm.game.gamerepo.player.robot.solution;

import algorithm.game.Game;
import algorithm.game.location.Direction;
import algorithm.game.move.MoveListener;

/** Robotun sirada nereye gidecegine karar veren algoritma. */
public abstract class BaseSolution implements MoveListener {

    private final Game game;

    protected BaseSolution(Game game) {
        this.game = game;
    }

    /** Siradaki yon; ilerlenemiyorsa {@link Direction#BACK}. */
    public abstract Direction getLocationInput(Game game);

    public Game getGame() {
        return game;
    }
}
