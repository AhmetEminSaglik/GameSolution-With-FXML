package algorithm.game.gamerepo.player.robot.solution.second;

import algorithm.game.Game;
import algorithm.game.gamerepo.player.Player;
import algorithm.game.gamerepo.player.robot.solution.BaseSolution;
import algorithm.game.location.Direction;

/**
 * Bir sonraki karenin kac cikisi kaldigina bakarak ilerler, cikmaza giren dali erken birakir.
 *
 * <ol>
 *   <li>Bu adimda daha once zorunlu yon belirlendiyse onu dondur ({@link ExitMemory}).</li>
 *   <li>Komsulari tara, en az cikisi olani sec ({@link ForwardScanner}).</li>
 *   <li>Tek girisli kare goruldu ve cikmaz degilse ({@link DeadEndRule}) hafizaya yaz.</li>
 * </ol>
 */
public class SecondSolution_CalculateForwardAvailableWays extends BaseSolution {

    private final ForwardScanner scanner = new ForwardScanner();
    private final ExitMemory memory;

    public SecondSolution_CalculateForwardAvailableWays(Game game) {
        super(game);
        memory = new ExitMemory(game.getModel().getTotalSquareCount());
    }

    @Override
    public Direction getLocationInput(Game game) {
        Player player = game.getPlayer();
        int step = player.getStep();

        Direction forced = memory.forcedDirectionAt(step);
        if (forced != null) {
            return forced;
        }
        scanner.scan(player, game.getModel(), memory.isExitLocated());
        if (scanner.oneWayCount() > 0 && !DeadEndRule.isDeadEnd(memory.isExitLocated(), scanner.oneWayCount())) {
            memory.remember(step, scanner.oneWayCount(), scanner.forced());
        }
        return scanner.selected();
    }

    @Override
    public void beforeForward(Direction direction) {
        memory.onForward(getGame().getPlayer().getStep(), direction);
    }

    @Override
    public void afterBack() {
        memory.onBack(getGame().getPlayer().getStep());
    }
}
