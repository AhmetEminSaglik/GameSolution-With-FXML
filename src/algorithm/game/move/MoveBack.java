package algorithm.game.move;

import algorithm.game.Game;
import algorithm.game.gamerepo.Model;
import algorithm.game.gamerepo.player.Player;
import algorithm.game.location.Direction;
import algorithm.game.location.Location;

public class MoveBack extends Move {

    public MoveBack(Game game, MoveListener listener) {
        super(game, listener);
    }

    /** Kareyi bosaltir ve onceki adimin karesine doner. 1. adimdan geri donulmez. */
    @Override
    public void play(Direction direction) {
        Player player = game.getPlayer();
        Model model = game.getModel();
        Location location = player.getLocation();
        player.forgetTriedDirections();
        model.clearSquare(location.getX(), location.getY());

        player.decreaseStep();
        int cell = model.cellAtStep(player.getStep());
        location.set(cell / model.getSize(), cell % model.getSize());

        listener.afterBack();
    }
}
