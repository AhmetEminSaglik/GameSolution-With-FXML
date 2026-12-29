package algorithm.game;

import algorithm.game.gamerepo.Model;
import algorithm.game.gamerepo.player.Player;

/** Bir tahta ve onda oynayan oyuncu. */
public class Game {

    public static final int MIN_SIZE = 5;
    public static final int MAX_SIZE = 10;

    private final Model model;
    private final Player player;

    public Game(int size) {
        if (size < MIN_SIZE || size > MAX_SIZE) {
            throw new IllegalArgumentException("Tahta " + MIN_SIZE + " ile " + MAX_SIZE + " arasinda olmali: " + size);
        }
        model = new Model(size);
        player = new Player(this);
    }

    public Model getModel() {
        return model;
    }

    public Player getPlayer() {
        return player;
    }
}
