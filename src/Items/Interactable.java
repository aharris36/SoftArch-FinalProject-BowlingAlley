package Items;

import PlayerInput.Player;

public interface Interactable extends Item {
    public String[] doInteraction(Player Player, Carriable selectedCarriable);
}
