package scene.game;

import algorithm.game.Game;
import algorithm.game.gamerepo.player.Player;
import algorithm.game.location.Direction;
import algorithm.live.Snapshot;

/** Insan oynar: ilk kareyi secer, sonra isaretli karelerden birine tiklar. */
public class PersonPlayingStyle extends PlayingStyle {

    private Game game;
    private long totalStep;
    private Snapshot current;

    public PersonPlayingStyle(int size) {
        super(size);
    }

    @Override
    String playerName() {
        return "Person";
    }

    @Override
    void start() {
        game = new Game(size);
        totalStep = 0;
        publish();
    }

    @Override
    Snapshot current() {
        return current;
    }

    @Override
    void onSquareClick(int x, int y) {
        Player player = game.getPlayer();
        if (player.getStep() == 0) {
            player.startAt(x, y);
        } else {
            Direction direction = Direction.of(x - player.getLocation().getX(), y - player.getLocation().getY());
            if (direction == null || !player.isFree(direction)) {
                return;
            }
            player.play(direction);
        }
        totalStep++;
        publish();
        if (player.isSolved()) {
            screen.showResult("Congratulations You succeed", current);
        } else if (player.isStuck()) {
            screen.showResult("Game Over", current);
            screen.resetGame();
        }
    }

    void stepBack() {
        Player player = game.getPlayer();
        if (player.getStep() > 1 && !player.isSolved()) {
            player.play(Direction.BACK);
            totalStep++;
            publish();
        }
    }

    private void publish() {
        Player player = game.getPlayer();
        current = new Snapshot(game.getModel().pathUntil(player.getStep()), totalStep, player.isSolved() ? 1 : 0, player.isSolved());
    }
}
