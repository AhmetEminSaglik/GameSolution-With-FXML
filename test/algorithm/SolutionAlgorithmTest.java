package algorithm;

import algorithm.game.gamerepo.player.robot.solution.SolutionAlgorithm;
import algorithm.game.gamerepo.player.robot.solution.third.WideThirdSolver;
import algorithm.live.LiveSolver;
import algorithm.live.Snapshot;
import algorithm.live.Speed;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Beklenen sayilar konsol projesinin testlerinden ve olcumlerinden. */
@Timeout(60)
class SolutionAlgorithmTest {

    @Test
    void firstAndSecond_5x5_stepsAreSameAsConsole() throws Exception {
        assertResult(12_400, 4_809_736, SolutionAlgorithm.FIRST.newSolver(5));
        assertResult(12_400, 1_023_656, SolutionAlgorithm.SECOND.newSolver(5));
    }

    @Test
    void fastSolvers_5x5_findSameSolutions() throws Exception {
        assertEquals(12_400, solve(SolutionAlgorithm.SECOND_FAST.newSolver(5)).solutions());
        assertEquals(12_400, solve(SolutionAlgorithm.THIRD.newSolver(5)).solutions());
    }

    @Test
    void fastSolvers_6x6_findSameSolutions() throws Exception {
        assertEquals(8_250_272, solve(SolutionAlgorithm.THIRD.newSolver(6)).solutions());
        assertEquals(8_250_272, solve(SolutionAlgorithm.SECOND_FAST.newSolver(6)).solutions());
    }

    /** 9x9 ve 10x10'daki sinif, kucuk tahtada adim adim ayni sayilari vermeli. */
    @Test
    void wideThirdSolver_worksLikeThirdSolver() throws Exception {
        Snapshot third = solve(SolutionAlgorithm.THIRD.newSolver(5));
        assertResult(third.solutions(), third.totalStep(), new WideThirdSolver(5));
    }

    @Test
    void everyAlgorithm_showsAValidPathOnItsBiggestBoard() throws Exception {
        for (SolutionAlgorithm algorithm : SolutionAlgorithm.values()) {
            int size = algorithm.maxSize();
            LiveSolver solver = algorithm.newSolver(size);
            solver.setSpeed(Speed.MAX);
            solver.start();
            for (int i = 0; i < 20; i++) {
                assertValid(solver.latest().path(), size);
                Thread.sleep(5);
            }
            assertTrue(solver.latest().totalStep() > 0, algorithm + " calismadi");
            solver.stop();
        }
    }

    @Test
    void pause_keepsTheBoardStill() throws Exception {
        LiveSolver solver = SolutionAlgorithm.THIRD.newSolver(8);
        solver.setSpeed(Speed.MAX);
        solver.start();
        Thread.sleep(50);
        solver.setPaused(true);
        Thread.sleep(50);
        long steps = solver.latest().totalStep();
        Thread.sleep(50);
        assertEquals(steps, solver.latest().totalStep());
        solver.setPaused(false);
        Thread.sleep(50);
        solver.latest();
        Thread.sleep(50);
        assertTrue(solver.latest().totalStep() > steps);
        solver.stop();
    }

    private static void assertResult(long solutions, long steps, LiveSolver solver) throws Exception {
        Snapshot result = solve(solver);
        assertEquals(solutions, result.solutions(), "cozum");
        assertEquals(steps, result.totalStep(), "adim");
    }

    private static Snapshot solve(LiveSolver solver) throws InterruptedException {
        solver.setSpeed(Speed.MAX);
        solver.start();
        while (!solver.latest().finished()) {
            Thread.sleep(5);
        }
        return solver.latest();
    }

    /** Her hamle 3 duz ya da 2 capraz; hicbir kareye iki kez girilmez. */
    private static void assertValid(byte[] path, int size) {
        Set<Byte> visited = new HashSet<>();
        for (int i = 0; i < path.length; i++) {
            assertTrue(visited.add(path[i]), "ayni kareye iki kez girildi");
            if (i > 0) {
                int dx = Math.abs(path[i] / size - path[i - 1] / size);
                int dy = Math.abs(path[i] % size - path[i - 1] % size);
                assertTrue(dx == 2 && dy == 2 || dx + dy == 3 && dx * dy == 0, "gecersiz hamle " + dx + "," + dy);
            }
        }
    }
}
