package algorithm.live;

/** Robotun ekrandaki hizi. */
public enum Speed {
    SLOW(250_000_000L),
    NORMAL(10_000_000L),
    /** Beklemez: cozucu tam hizda calisir, ekrana saniyede en fazla 60 kez son hali cizilir. */
    MAX(0);

    final long waitNanos;

    Speed(long waitNanos) {
        this.waitNanos = waitNanos;
    }
}
