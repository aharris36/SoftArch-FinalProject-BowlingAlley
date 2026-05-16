package Items;

import Items.Strategies.InteractGetBowlingBall;
import Items.Strategies.InteractStrategy;
import PlayerInput.Player;

import java.util.ArrayList;

public class BallReturn implements Interactable{
    private InteractStrategy interactStrategy;

    public BallReturn(){
        interactStrategy = new InteractGetBowlingBall();
    }

    @Override
    public String getObserveString() {
        return "The bowling ball return. A bowling ball is currently sitting in it.";
    }

    @Override
    public String getName() {
        return "ball return";
    }

    @Override
    public String[] doInteraction(Player player) {
        return new String[0];
    }

    @Override
    public String[] doInteraction(Player player, Carriable selectedCarriable) {
        return interactStrategy.interact(player, selectedCarriable);
    }
}
