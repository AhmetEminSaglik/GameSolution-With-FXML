package scene.game;

import algorithm.live.Snapshot;

/** Oyunu kim oynuyor: insan ya da robot. Ekran (GameController) ikisine de ayni sekilde davranir. */
public abstract class PlayingStyle {

    protected final int size;
    protected GameController screen;

    protected PlayingStyle(int size) {
        this.size = size;
    }

    void attachTo(GameController screen) {
        this.screen = screen;
    }

    abstract String playerName();

    /** Bastan baslar; RESET'te de cagrilir. */
    abstract void start();

    /** Ekrandan cikilirken. */
    void stop() {
    }

    /** Ekrana cizilecek son hal; saniyede 60 kez sorulur. */
    abstract Snapshot current();

    void onSquareClick(int x, int y) {
    }
}
