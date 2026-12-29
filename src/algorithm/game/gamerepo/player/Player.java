package algorithm.game.gamerepo.player;

import algorithm.game.Game;
import algorithm.game.location.Direction;
import algorithm.game.location.Location;
import algorithm.game.move.Move;
import algorithm.game.move.MoveBack;
import algorithm.game.move.MoveForward;
import algorithm.game.move.MoveListener;

import java.util.Arrays;

/** Tahtadaki oyuncu: nerede, kacinci adimda, hangi yonleri denedi. Hamleye kim karar verirse versin aynidir. */
public class Player {

    private final Game game;
    private final Location location = new Location();
    private Move moveForward;
    private Move moveBack;
    private int step = 0;
    /** {@code [adim][yon]}: o adimda hangi yonler denendi. */
    private boolean[][] visitedDirections;

    public Player(Game game) {
        this.game = game;
        listenMoves(MoveListener.NONE);
        clearVisitedDirections();
    }

    /** Hafiza tutan cozumler hamlelerden haberdar olsun. */
    public void listenMoves(MoveListener listener) {
        moveForward = new MoveForward(game, listener);
        moveBack = new MoveBack(game, listener);
    }

    /** Tahtayi bosaltir ve oyuncuyu (x, y) karesine 1. adimla koyar. */
    public void startAt(int x, int y) {
        game.getModel().clearBoard();
        clearVisitedDirections();
        location.set(x, y);
        step = 1;
        game.getModel().placeStep(1, x, y);
    }

    public void play(Direction direction) {
        Move move = direction == Direction.BACK ? moveBack : moveForward;
        move.play(direction);
    }

    /** Tahta doldu mu? */
    public boolean isSolved() {
        return step == game.getModel().getTotalSquareCount();
    }

    /** Bulunulan kareden gidilebilecek bos kare kalmadi mi? */
    public boolean isStuck() {
        for (Direction direction : Direction.FORWARD) {
            if (isFree(direction)) {
                return false;
            }
        }
        return true;
    }

    public boolean isFree(Direction direction) {
        return game.getModel().isFree(location.getX() + direction.dx, location.getY() + direction.dy);
    }

    // ---- denenen yonler ----

    /** Bu adimda, bulunulan kareden o yone gidilebilir mi? Kare bos olmali ve yon bu adimda denenmemis olmali. */
    public boolean canGo(Direction direction) {
        return isFree(direction) && !visitedDirections[step][direction.ordinal()];
    }

    public void markTried(Direction direction) {
        visitedDirections[step][direction.ordinal()] = true;
    }

    /** Bu adimdan geri donulurken: kareye baska yoldan gelinirse yonler yeniden denenebilmeli. */
    public void forgetTriedDirections() {
        if (step < visitedDirections.length) {
            Arrays.fill(visitedDirections[step], false);
        }
    }

    private void clearVisitedDirections() {
        visitedDirections = new boolean[game.getModel().getTotalSquareCount()][Direction.COUNT];
    }

    // ---- konum ve adim ----

    public Location getLocation() {
        return location;
    }

    public int getStep() {
        return step;
    }

    public void increaseStep() {
        step++;
    }

    public void decreaseStep() {
        step--;
    }

    @Override
    public String toString() {
        return "Player{location=" + location + ", step=" + step + '}';
    }
}
