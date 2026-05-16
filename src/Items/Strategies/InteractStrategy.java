package Items.Strategies;

import Items.Carriable;
import PlayerInput.Player;

public interface InteractStrategy {
    String[] interact(Player player, Carriable carriable);
}
