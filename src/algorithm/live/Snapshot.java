package algorithm.live;

/**
 * Cozucunun bir andaki hali; ekrana bu cizilir.
 *
 * @param path      gidilen yol, sirayla: x * tahta kenari + y
 * @param totalStep atilan ileri + geri adim
 * @param finished  butun baslangic kareleri bitti mi
 */
public record Snapshot(byte[] path, long totalStep, long solutions, boolean finished) {
}
