package Items;

import Items.Strategies.InteractNeedsPartner;
import Items.Strategies.InteractStrategy;
import PlayerInput.Player;

public class BowlingBall implements Carriable{
    InteractStrategy interactStrategy;
    public BowlingBall(){
        interactStrategy = new InteractNeedsPartner();
    }
    @Override
    public String getObserveString() {
        return "It's a bowling ball. So this is how they make bowls!\nTo bowl, type \"use bowling ball lane\" at the bowling lane.";
    }

    @Override
    public String getName() {
        return "bowling ball";
    }

    @Override
    public String[] doInteraction(Player player) {
        return interactStrategy.interact(player, null);
    }
}
