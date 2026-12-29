package algorithm.game.gamerepo.player.robot.solution.third;

import algorithm.game.gamerepo.player.robot.solution.bitboard.BitboardSolver;

/**
 * 3. cozum: komsu sayisi. Her bos karenin kac bos komsusu kaldigi izlenir; adim atilinca sadece
 * o karenin komsulari degisir, bu yuzden her adimda tum tahtaya degil en fazla 8 kareye bakilir.
 *
 * <p>Kural ("tek komsulu" = tek bos komsusu kalan bos kare):
 * <ul>
 *   <li>Bos komsusu kalmayan kare varsa ve o son kare degilse geri don.</li>
 *   <li>Su anki kareye komsu olmayan tek komsulu kare bitis karesidir; en fazla 1 tane olabilir.</li>
 *   <li>Tek komsulu kareler toplam 2'den fazlaysa geri don; tam 2 ise komsu olan birine girmek zorunlu.</li>
 * </ul>
 */
public final class ThirdSolver extends BitboardSolver {

    public ThirdSolver(int size) {
        super(size);
    }

    @Override
    protected void solveFrom(int start, long free, int left) {
        long oneWay = 0;
        for (long rest = free; rest != 0; rest &= rest - 1) {
            int square = Long.numberOfTrailingZeros(rest);
            if (Long.bitCount(neighbours[square] & free) == 1) {
                oneWay |= 1L << square;
            }
        }
        moveOn(neighbours[start] & free, free, oneWay, left);
    }

    /** Kareye gir, devamini cozdur, geri al. {@code oneWay}: girmeden onceki tek komsulu kareler. */
    private void visit(int square, long free, long oneWay, int left) {
        stepForward(square);
        if (left > 0) {
            moveOn(neighbours[square] & free, free, oneWay & free, left);
        }
        stepBack();
    }

    private void moveOn(long candidates, long free, long oneWay, int left) {
        if (candidates == 0) {
            return;
        }
        if (left == 1) {
            visit(Long.numberOfTrailingZeros(candidates), 0, 0, 0);
            return;
        }
        // Girilen kare artik dolu: komsularinin bos komsu sayisi 1 azaldi.
        for (long rest = candidates; rest != 0; rest &= rest - 1) {
            int square = Long.numberOfTrailingZeros(rest);
            long ways = neighbours[square] & free;
            if (ways == 0) {
                return;
            }
            if (isSingle(ways)) {
                oneWay |= 1L << square;
            }
        }
        long end = oneWay & ~candidates;
        int oneWayCount = Long.bitCount(oneWay);
        if (oneWayCount > 2 || !(end == 0 || isSingle(end))) {
            return;
        }
        long next = oneWayCount == 2 ? oneWay & candidates : candidates;
        for (long rest = next; rest != 0; rest &= rest - 1) {
            int square = Long.numberOfTrailingZeros(rest);
            visit(square, free & ~(1L << square), oneWay, left - 1);
        }
    }

    private static boolean isSingle(long squares) {
        return (squares & (squares - 1)) == 0;
    }
}
