package scene.game;

/** Durdurulup devam ettirilebilen sure olcer. */
class Stopwatch {

    private long startedAt = System.nanoTime();
    private long before;
    private boolean running = true;

    void pause() {
        before = elapsedNanos();
        running = false;
    }

    void resume() {
        startedAt = System.nanoTime();
        running = true;
    }

    private long elapsedNanos() {
        return running ? before + System.nanoTime() - startedAt : before;
    }

    /** "saat:dakika:saniye:milisaniye" */
    @Override
    public String toString() {
        long ms = elapsedNanos() / 1_000_000;
        return String.format("%d:%02d:%02d:%03d", ms / 3_600_000, ms / 60_000 % 60, ms / 1000 % 60, ms % 1000);
    }
}
