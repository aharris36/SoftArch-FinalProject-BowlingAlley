import Locations.*;
import Locations.Factories.LaneFactory;
import Locations.Factories.RackFactory;
import PlayerInput.Player;
import PlayerInput.PlayerInputManager;
import IOHandlers.IOHandler;

public class Alley {
    Player player;
    PlayerInputManager playerInputManager;
    Location[] locations = new Location[]{
            new LaneFactory().createLocation(),
            new RackFactory().createLocation()
    };

    public void StartGame(IOHandler ioHandler) {
        player = new Player(ioHandler.getName());
        playerInputManager = new PlayerInputManager(player, locations);
        ioHandler.outputString("After entering your name into the console, you remember something... You forgot to actually get a bowling ball.");
        player.moveTo(locations[0]);
        ioHandler.outputString(locations[0].getObserveString());
        locations[0].visit();
        playerInputManager.ListOptions(ioHandler);
        //this continues to get player input until an action closes the game by returning false.
        boolean cont = true;
        while (cont){
            cont = playerInputManager.getPlayerInput(ioHandler);
        }
    }
}
