package algorithm.game.location;

/**
 * 8 hareket yonu + geri adim. Bir yon hakkinda bilinmesi gereken her sey burada:
 * tahtada ne kadar kaydirdigi ({@link #dx}, {@link #dy}).
 *
 * <p>Sira ONEMLI: {@link #ordinal()} 1. ve 2. cozumun deneme sirasidir; konsol projesiyle aynidir.
 */
public enum Direction {
    NORTH(0, 3),
    NORTH_EAST(2, 2),
    EAST(3, 0),
    SOUTH_EAST(2, -2),
    SOUTH(0, -3),
    SOUTH_WEST(-2, -2),
    WEST(-3, 0),
    NORTH_WEST(-2, 2),
    /** Geri adim. Kaymasi yok; hangi kareye donulecegini gidilen yol belirler. */
    BACK(0, 0);

    /** Ileri gidilebilen 8 yon. {@code values()} her cagrida dizi kopyalar, bu yuzden bir kez alinir. */
    public static final Direction[] FORWARD = {
            NORTH, NORTH_EAST, EAST, SOUTH_EAST, SOUTH, SOUTH_WEST, WEST, NORTH_WEST
    };
    /** BACK dahil. */
    public static final int COUNT = 9;

    public final int dx;
    public final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /** Bu kadar kayan yon; boyle bir hamle yoksa null. */
    public static Direction of(int dx, int dy) {
        for (Direction direction : FORWARD) {
            if (direction.dx == dx && direction.dy == dy) {
                return direction;
            }
        }
        return null;
    }
}
