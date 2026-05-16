package Items;

import Items.Strategies.InteractDoBowling;
import Items.Strategies.InteractStrategy;
import PlayerInput.Player;

public class BowlingLane implements Interactable {
    private InteractStrategy interactStrategy;
    public BowlingLane(){
        interactStrategy = new InteractDoBowling();

    }

    @Override
    public String[] doInteraction(Player player, Carriable selectedCarriable) {
        return interactStrategy.interact(player, selectedCarriable);
    }

    @Override
    public String getName() {
        return "lane";
    }

    @Override
    public String[] doInteraction(Player player) {
        //this shouldn't activate, but if it somehow does it'll just use it without a carriable
        return doInteraction(player, null);
    }

    @Override
    public String getObserveString() {
        return "A standard bowling lane. Down the lane, ";
    }
}
