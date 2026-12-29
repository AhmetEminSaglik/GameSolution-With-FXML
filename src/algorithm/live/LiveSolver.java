package algorithm.live;

import java.util.Arrays;
import java.util.concurrent.locks.LockSupport;

/**
 * Ekranda izlenebilen cozucu. Kendi thread'inde calisir; ekran onu beklemez, o da ekrani beklemez:
 * ekran {@link #latest()} ile son hali alir.
 *
 * <p>Butun baslangic karelerini sirayla gezer. Alt sinif tek bir kareyi cozer ve her adimi
 * {@link #stepForward} ve {@link #stepBack} ile bildirir.
 */
public abstract class LiveSolver {

    /** Tam hizda ancak bu kadar adimda bir disariya (durdur, yavasla, ekran) bakilir; her adimda bakmak pahali. */
    private static final int FULL_SPEED_MASK = (1 << 12) - 1;

    protected final int size;
    private final byte[] path;
    private int depth;
    private long totalStep;
    private long solutions;
    private int checkMask;

    private final Thread thread = new Thread(this::run, "cozucu");
    private volatile Speed speed = Speed.NORMAL;
    private volatile boolean paused;
    private volatile boolean stopped;
    private volatile boolean snapshotWanted;
    private volatile Snapshot latest;

    /** Ozyinelemeden tek seferde cikmak icin. */
    private static final class Stopped extends RuntimeException {
        Stopped() {
            super(null, null, false, false);
        }
    }

    protected LiveSolver(int size) {
        this.size = size;
        this.path = new byte[size * size];
        this.latest = new Snapshot(new byte[0], 0, 0, false);
        thread.setDaemon(true);     // pencere kapaninca program da kapansin
    }

    /** {@code (x, y)} karesinden baslayan butun yollari gezer. */
    protected abstract void solveFrom(int x, int y);

    // ---- ekran tarafi ----

    public void start() {
        thread.start();
    }

    /** Cozucuyu birakir; sonuc gelmez. */
    public void stop() {
        stopped = true;
        LockSupport.unpark(thread);
    }

    public void setSpeed(Speed speed) {
        this.speed = speed;
        LockSupport.unpark(thread);
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
        LockSupport.unpark(thread);
    }

    public boolean isPaused() {
        return paused;
    }

    /** Son bilinen hal; tam hizdayken bir sonraki cagri icin yenisini de ister. */
    public Snapshot latest() {
        snapshotWanted = true;
        return latest;
    }

    // ---- cozucu tarafi ----

    private void run() {
        try {
            for (int y = 0; y < size; y++) {        // konsolla ayni sira: once x ilerler
                for (int x = 0; x < size; x++) {
                    depth = 0;
                    path[depth++] = (byte) (x * size + y);
                    if (x + y > 0) {
                        totalStep++;                // sonraki baslangic karesine gecis de bir adim
                    }
                    lookOutside();
                    solveFrom(x, y);
                }
            }
            publish(true);
        } catch (Stopped stop) {
            // ekran artik izlemiyor
        }
    }

    protected final void stepForward(int square) {
        path[depth++] = (byte) square;
        if (depth == path.length) {
            solutions++;            // tahta doldu
        }
        countStep();
    }

    protected final void stepBack() {
        depth--;
        countStep();
    }

    private void countStep() {
        if ((++totalStep & checkMask) == 0) {
            lookOutside();
        }
    }

    private void lookOutside() {
        long from = System.nanoTime();
        boolean published = false;
        while (true) {
            if (stopped) {
                throw new Stopped();
            }
            long wait = paused ? Long.MAX_VALUE : speed.waitNanos - (System.nanoTime() - from);
            if (!published && (wait > 0 || snapshotWanted)) {
                snapshotWanted = false;
                publish(false);
                published = true;
            }
            if (wait <= 0) {
                break;
            }
            LockSupport.parkNanos(this, wait);
        }
        checkMask = speed == Speed.MAX ? FULL_SPEED_MASK : 0;
    }

    private void publish(boolean finished) {
        latest = new Snapshot(Arrays.copyOf(path, depth), totalStep, solutions, finished);
    }
}
