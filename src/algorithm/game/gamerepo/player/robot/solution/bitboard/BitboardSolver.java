package algorithm.game.gamerepo.player.robot.solution.bitboard;

import algorithm.game.location.Direction;
import algorithm.live.LiveSolver;

/** Tahtayi tek bir {@code long}'da tutan cozuculerin ortak govdesi. En fazla 64 kare (8x8). */
public abstract class BitboardSolver extends LiveSolver {

    public static final int MAX_SIZE = 8;

    /** {@code neighbours[kare]}: o kareden gidilebilen kareler. */
    protected final long[] neighbours;

    protected BitboardSolver(int size) {
        super(size);
        if (size > MAX_SIZE) {
            throw new IllegalArgumentException("En fazla " + MAX_SIZE + "x" + MAX_SIZE + ": " + size);
        }
        neighbours = buildNeighbours();
    }

    @Override
    protected final void solveFrom(int x, int y) {
        int start = x * size + y;
        int squareCount = size * size;
        long all = squareCount == Long.SIZE ? -1L : (1L << squareCount) - 1;
        solveFrom(start, all & ~(1L << start), squareCount - 1);
    }

    /**
     * {@code start}'tan baslayip butun bos kareleri gezen yollari bulur.
     * {@code free}: bos kareler, {@code left}: kac tane oldugu.
     */
    protected abstract void solveFrom(int start, long free, int left);

    private long[] buildNeighbours() {
        long[] result = new long[size * size];
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                for (Direction direction : Direction.FORWARD) {
                    int nx = x + direction.dx;
                    int ny = y + direction.dy;
                    if (nx >= 0 && ny >= 0 && nx < size && ny < size) {
                        result[x * size + y] |= 1L << (nx * size + ny);
                    }
                }
            }
        }
        return result;
    }
}
