package algorithm.game.move;

import algorithm.game.Game;
import algorithm.game.gamerepo.player.Player;
import algorithm.game.location.Direction;
import algorithm.game.location.Location;

public class MoveForward extends Move {

    public MoveForward(Game game, MoveListener listener) {
        super(game, listener);
    }

    /** Yonu bu adimda denendi diye isaretler, yeni kareye gecer ve adim numarasini yazar. */
    @Override
    public void play(Direction direction) {
        listener.beforeForward(direction);

        Player player = game.getPlayer();
        Location location = player.getLocation();
        player.markTried(direction);
        location.set(location.getX() + direction.dx, location.getY() + direction.dy);
        player.increaseStep();
        game.getModel().placeStep(player.getStep(), location.getX(), location.getY());
    }
}
