package algorithm.game.gamerepo.player.robot.solution.third;

import algorithm.game.location.Direction;
import algorithm.live.LiveSolver;

/**
 * {@link ThirdSolver}'in 9x9 ve 10x10 hali: kurallar ve sayaclar ayni, tahta iki {@code long}'da durur
 * ({@code low}: ilk 64 kare, {@code high}: gerisi). Ayri sinif, cunku tek long'a sigan tahtalar yavaslamasin.
 */
public final class WideThirdSolver extends LiveSolver {

    private final long[] lowNeighbours;
    private final long[] highNeighbours;

    public WideThirdSolver(int size) {
        super(size);
        int squares = size * size;
        lowNeighbours = new long[squares];
        highNeighbours = new long[squares];
        for (int square = 0; square < squares; square++) {
            for (Direction direction : Direction.FORWARD) {
                int x = square / size + direction.dx;
                int y = square % size + direction.dy;
                if (x >= 0 && y >= 0 && x < size && y < size) {
                    int to = x * size + y;
                    lowNeighbours[square] |= lowBit(to);
                    highNeighbours[square] |= highBit(to);
                }
            }
        }
    }

    private static long lowBit(int square) {
        return square < Long.SIZE ? 1L << square : 0;
    }

    private static long highBit(int square) {
        return square < Long.SIZE ? 0 : 1L << (square - Long.SIZE);
    }

    private static int first(long low, long high) {
        return low != 0 ? Long.numberOfTrailingZeros(low) : Long.SIZE + Long.numberOfTrailingZeros(high);
    }

    private static int count(long low, long high) {
        return Long.bitCount(low) + Long.bitCount(high);
    }

    @Override
    protected void solveFrom(int startX, int startY) {
        int start = startX * size + startY;
        int left = size * size - 1;
        long low = 0;
        long high = 0;
        for (int square = 0; square <= left; square++) {
            if (square != start) {
                low |= lowBit(square);
                high |= highBit(square);
            }
        }
        long oneWayLow = 0;
        long oneWayHigh = 0;
        for (int square = 0; square <= left; square++) {
            if (square != start && count(lowNeighbours[square] & low, highNeighbours[square] & high) == 1) {
                oneWayLow |= lowBit(square);
                oneWayHigh |= highBit(square);
            }
        }
        moveOn(lowNeighbours[start] & low, highNeighbours[start] & high, low, high, oneWayLow, oneWayHigh, left);
    }

    private void visit(int square, long low, long high, long oneWayLow, long oneWayHigh, int left) {
        stepForward(square);
        if (left > 0) {
            moveOn(lowNeighbours[square] & low, highNeighbours[square] & high, low, high,
                    oneWayLow & low, oneWayHigh & high, left);
        }
        stepBack();
    }

    private void moveOn(long nextLow, long nextHigh, long low, long high, long oneWayLow, long oneWayHigh, int left) {
        if ((nextLow | nextHigh) == 0) {
            return;
        }
        if (left == 1) {
            visit(first(nextLow, nextHigh), 0, 0, 0, 0, 0);
            return;
        }
        for (long restLow = nextLow, restHigh = nextHigh; (restLow | restHigh) != 0; ) {
            int square = first(restLow, restHigh);
            restLow &= ~lowBit(square);
            restHigh &= ~highBit(square);
            int ways = count(lowNeighbours[square] & low, highNeighbours[square] & high);
            if (ways == 0) {
                return;
            }
            if (ways == 1) {
                oneWayLow |= lowBit(square);
                oneWayHigh |= highBit(square);
            }
        }
        int oneWayCount = count(oneWayLow, oneWayHigh);
        if (oneWayCount > 2 || count(oneWayLow & ~nextLow, oneWayHigh & ~nextHigh) > 1) {
            return;
        }
        if (oneWayCount == 2) {
            nextLow &= oneWayLow;
            nextHigh &= oneWayHigh;
        }
        while ((nextLow | nextHigh) != 0) {
            int square = first(nextLow, nextHigh);
            nextLow &= ~lowBit(square);
            nextHigh &= ~highBit(square);
            visit(square, low & ~lowBit(square), high & ~highBit(square), oneWayLow, oneWayHigh, left - 1);
        }
    }
}
