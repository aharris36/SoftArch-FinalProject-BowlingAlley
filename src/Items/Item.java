package Items;

import IOHandlers.IOHandler;
import Items.Strategies.InteractStrategy;
import PlayerInput.Player;

public interface Item {
    IOHandler ioHandler = null;
    InteractStrategy interactStrategy = null;
    public String getObserveString();
    public String getName();
    public String[] doInteraction(Player player);
}
