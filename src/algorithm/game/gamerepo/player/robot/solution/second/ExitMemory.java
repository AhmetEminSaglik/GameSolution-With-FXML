package algorithm.game.gamerepo.player.robot.solution.second;

import algorithm.game.location.Direction;

/**
 * 2. cozumun hafizasi: bitis karesi bulundu mu ({@link #isExitLocated()}) ve tek girisli
 * kare gorulen adimlarin yigini. Yigin onceden ayrilmis dizilerde tutulur; ileri giderken
 * eklenir, geri donerken silinir, nesne uretilmez.
 */
final class ExitMemory {

    private final int[] steps;
    private final int[] oneWayCounts;
    private final Direction[] forced;
    private final boolean[] exitLocatedHere;
    private int size;
    private boolean exitLocated;

    ExitMemory(int capacity) {
        steps = new int[capacity];
        oneWayCounts = new int[capacity];
        forced = new Direction[capacity];
        exitLocatedHere = new boolean[capacity];
    }

    /** Bu adim icin kayitli zorunlu yon; kayit yoksa ya da yon serbestse null. */
    Direction forcedDirectionAt(int step) {
        if (!isTopAt(step)) {
            return null;
        }
        int top = size - 1;
        if (isBlockedByExit(top)) {
            forced[top] = Direction.BACK;
        }
        return forced[top];
    }

    /** {@code step}: hamleden onceki adim. */
    void onForward(int step, Direction direction) {
        if (!isTopAt(step)) {
            return;
        }
        int top = size - 1;
        if (oneWayCounts[top] == 2) {
            // Iki tek girisli kareden birine giriliyor, digeri artik bitis karesi.
            if (!exitLocated) {
                exitLocated = true;
                exitLocatedHere[top] = true;
            }
            if (direction == forced[top]) {
                forced[top] = Direction.BACK;
            }
        } else if (isBlockedByExit(top)) {
            forced[top] = Direction.BACK;
        }
    }

    /** {@code step}: geri donulen adim. */
    void onBack(int step) {
        if (size == 0) {
            return;
        }
        int top = size - 1;
        if (steps[top] == step) {
            // Tek girisli kareye girilip donuldu; bundan sonra girilmezse bitis karesi odur.
            if (!exitLocated && oneWayCounts[top] == 1) {
                exitLocated = true;
                exitLocatedHere[top] = true;
            }
        } else if (steps[top] > step) {
            size--;
            if (exitLocatedHere[top]) {
                exitLocated = false;
            }
        }
    }

    private boolean isTopAt(int step) {
        return size > 0 && steps[size - 1] == step;
    }

    /** Bitis baska bir adimda bulunduysa, buradaki tek girisli kare ikinci bir bitis olamaz. */
    private boolean isBlockedByExit(int index) {
        return oneWayCounts[index] == 1 && exitLocated && !exitLocatedHere[index];
    }

    boolean isExitLocated() {
        return exitLocated;
    }

    void remember(int step, int oneWayCount, Direction forcedDirection) {
        steps[size] = step;
        oneWayCounts[size] = oneWayCount;
        forced[size] = forcedDirection;
        exitLocatedHere[size] = false;
        size++;
    }
}
