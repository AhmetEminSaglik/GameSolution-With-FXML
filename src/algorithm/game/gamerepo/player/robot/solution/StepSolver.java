package algorithm.game.gamerepo.player.robot.solution;

import algorithm.game.Game;
import algorithm.game.gamerepo.player.Player;
import algorithm.game.location.Direction;
import algorithm.game.location.Location;
import algorithm.live.LiveSolver;

import java.util.function.Function;

/** 1. ve 2. cozumu calistirir: yonu {@link BaseSolution}'a sorar, hamleyi {@link Player} yapar. */
public final class StepSolver extends LiveSolver {

    private final Game game;
    private final Function<Game, BaseSolution> newSolution;

    public StepSolver(int size, Function<Game, BaseSolution> newSolution) {
        super(size);
        this.game = new Game(size);
        this.newSolution = newSolution;
    }

    @Override
    protected void solveFrom(int x, int y) {
        Player player = game.getPlayer();
        BaseSolution solution = newSolution.apply(game);    // hafizasi bos baslasin
        player.listenMoves(solution);
        player.startAt(x, y);
        while (true) {
            Direction direction = solution.getLocationInput(game);
            if (direction == Direction.BACK) {
                if (player.getStep() == 1) {
                    return;
                }
                player.play(direction);
                stepBack();
                continue;
            }
            player.play(direction);
            Location location = player.getLocation();
            stepForward(location.getX() * size + location.getY());
        }
    }
}
