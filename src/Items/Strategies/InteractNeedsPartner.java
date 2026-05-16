package Items.Strategies;

import Items.Carriable;
import PlayerInput.Player;

public class InteractNeedsPartner implements InteractStrategy{
    @Override
    public String[] interact(Player player, Carriable carriable) {
        return new String[]{"This object cannot be used on its own. You must use it on something!"};
    }
}
