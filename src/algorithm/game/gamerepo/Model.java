package algorithm.game.gamerepo;

/** Oyun tahtasi: hangi kareler dolu ve gidilen yol. */
public class Model {

    private final int size;
    private boolean[][] visitedAreas;
    /** Gidilen yol: {@code path[k-1]} = k. adimin karesi (x * size + y). Geri donerken tahta taranmaz. */
    private byte[] path;

    public Model(int size) {
        this.size = size;
        clearBoard();
    }

    public void clearBoard() {
        visitedAreas = new boolean[size][size];
        path = new byte[size * size];
    }

    /** Kareyi dolu isaretler ve yola ekler. */
    public void placeStep(int step, int x, int y) {
        visitedAreas[x][y] = true;
        path[step - 1] = (byte) (x * size + y);
    }

    public void clearSquare(int x, int y) {
        visitedAreas[x][y] = false;
    }

    /** {@code step} numarali adimin karesi: x * size + y. */
    public int cellAtStep(int step) {
        return path[step - 1];
    }

    /** Kare tahtanin icinde mi ve henuz gezilmemis mi? */
    public boolean isFree(int x, int y) {
        return x >= 0 && y >= 0 && x < size && y < size && !visitedAreas[x][y];
    }

    /** Ilk {@code step} adimin kareleri. */
    public byte[] pathUntil(int step) {
        return java.util.Arrays.copyOf(path, step);
    }

    /** Bir kenardaki kare sayisi. */
    public int getSize() {
        return size;
    }

    /** Toplam kare sayisi. Oyunun bitis adimi bu degere esittir. */
    public int getTotalSquareCount() {
        return size * size;
    }
}
