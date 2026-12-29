package scene.game;

import javafx.scene.Cursor;
import javafx.scene.control.Button;

/** Tahtadaki bir kare. Gorunusu menu.css'teki id'lerden gelir. */
class SquareButton extends Button {

    static final String EMPTY = "SquareBtn";
    static final String VISITED = "visitedSquareBtn";
    static final String CURRENT = "currentBtn";
    static final String HINT = "hintBtn";

    SquareButton() {
        setId(EMPTY);
        setCursor(Cursor.HAND);
    }

    /** Sadece degiseni gunceller; saniyede 60 kez cagrilir. */
    void show(String look, String text) {
        if (!look.equals(getId())) {
            setId(look);
        }
        if (!text.equals(getText())) {
            setText(text);
        }
    }
}
