package scene.game;

import algorithm.game.location.Direction;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.function.BiConsumer;

/** Ekrandaki tahta: verilen yolu cizer. (0,0) sol alttadir. */
class Board {

    private static final int SPACE = 15;

    private final int size;
    private final SquareButton[] squares;
    private byte[] shown = new byte[0];

    Board(VBox parent, int size, BiConsumer<Integer, Integer> onClick) {
        this.size = size;
        this.squares = new SquareButton[size * size];
        parent.setSpacing(SPACE);
        for (int y = size - 1; y >= 0; y--) {
            HBox row = new HBox(SPACE);
            row.setAlignment(Pos.CENTER);
            for (int x = 0; x < size; x++) {
                int column = x;
                int line = y;
                SquareButton square = new SquareButton();
                square.setOnAction(event -> onClick.accept(column, line));
                squares[x * size + y] = square;
                row.getChildren().add(square);
            }
            parent.getChildren().add(row);
        }
    }

    /** {@code path}: gidilen kareler sirayla (x * size + y); son kare oyuncunun yeri. */
    void show(byte[] path) {
        if (path == shown) {
            return;
        }
        shown = path;
        int[] step = new int[squares.length];
        for (int i = 0; i < path.length; i++) {
            step[path[i]] = i + 1;
        }
        int current = path.length == 0 ? -1 : path[path.length - 1];
        for (int square = 0; square < squares.length; square++) {
            if (step[square] > 0) {
                squares[square].show(square == current ? SquareButton.CURRENT : SquareButton.VISITED, String.valueOf(step[square]));
            } else {
                squares[square].show(isReachable(current, square) ? SquareButton.HINT : SquareButton.EMPTY, "");
            }
        }
    }

    private boolean isReachable(int from, int to) {
        return from >= 0 && Direction.of(to / size - from / size, to % size - from % size) != null;
    }
}
