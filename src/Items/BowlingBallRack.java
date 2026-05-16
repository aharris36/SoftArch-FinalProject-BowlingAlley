package Items;

import Items.Strategies.InteractGetBowlingBall;
import Items.Strategies.InteractStrategy;
import PlayerInput.Player;

public class BowlingBallRack implements Interactable {
    private InteractStrategy interactStrategy;

    public BowlingBallRack(){
        this.interactStrategy = new InteractGetBowlingBall();
    }
    @Override
    public String[] doInteraction(Player player, Carriable selectedCarriable) {
        return interactStrategy.interact(player, selectedCarriable);
    }

    @Override
    public String getObserveString() {
        return "It's a rack of bowling balls. Interact with it to grab one.";
    }

    @Override
    public String getName() {
        return "rack";
    }

    @Override
    public String[] doInteraction(Player player) {
        return doInteraction(player, null);
    }
}
