package algorithm.game.gamerepo.player.robot.solution;

import algorithm.game.Game;
import algorithm.game.gamerepo.player.robot.solution.bitboard.BitboardSolver;
import algorithm.game.gamerepo.player.robot.solution.first.FirstSolution_Combination;
import algorithm.game.gamerepo.player.robot.solution.second.SecondSolution_CalculateForwardAvailableWays;
import algorithm.game.gamerepo.player.robot.solution.second.fast.FastSecondSolver;
import algorithm.game.gamerepo.player.robot.solution.third.ThirdSolver;
import algorithm.game.gamerepo.player.robot.solution.third.WideThirdSolver;
import algorithm.live.LiveSolver;

/** Ekrandan secilebilen cozumler. */
public enum SolutionAlgorithm {
    FIRST("First Solution", Game.MAX_SIZE) {
        @Override
        public LiveSolver newSolver(int size) {
            return new StepSolver(size, FirstSolution_Combination::new);
        }
    },
    SECOND("Second Solution", Game.MAX_SIZE) {
        @Override
        public LiveSolver newSolver(int size) {
            return new StepSolver(size, SecondSolution_CalculateForwardAvailableWays::new);
        }
    },
    SECOND_FAST("Second Solution (Fast)", BitboardSolver.MAX_SIZE) {
        @Override
        public LiveSolver newSolver(int size) {
            return new FastSecondSolver(size);
        }
    },
    THIRD("Third Solution", Game.MAX_SIZE) {
        @Override
        public LiveSolver newSolver(int size) {
            return size <= BitboardSolver.MAX_SIZE ? new ThirdSolver(size) : new WideThirdSolver(size);
        }
    };

    private final String title;
    private final int maxSize;

    SolutionAlgorithm(String title, int maxSize) {
        this.title = title;
        this.maxSize = maxSize;
    }

    public abstract LiveSolver newSolver(int size);

    public String title() {
        return title;
    }

    /** Bu cozumun calisabildigi en buyuk tahta kenari. */
    public int maxSize() {
        return maxSize;
    }
}
