package algorithm.game.move;

import algorithm.game.Game;
import algorithm.game.location.Direction;

/** Tahtada bir adim: ileri ({@link MoveForward}) ya da geri ({@link MoveBack}). */
public abstract class Move {

    protected final Game game;
    protected final MoveListener listener;

    protected Move(Game game, MoveListener listener) {
        this.game = game;
        this.listener = listener;
    }

    public abstract void play(Direction direction);
}
