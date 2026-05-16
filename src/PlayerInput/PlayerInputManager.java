package PlayerInput;

import IOHandlers.IOHandler;
import Items.Carriable;
import Items.Interactable;
import Items.Item;
import Locations.Location;

import java.util.ArrayList;


public class PlayerInputManager {
    private Player player;
    private Location[] alleyLocations;
    public PlayerInputManager(Player player, Location[] locations) {
        this.player = player;
        alleyLocations = locations;
    }

    /**
     *
     * @param ioHandler The game's IOHandler. passed from main.
     * @return returns "true" to get another user input, returns "false" to end the game.
     */
    public boolean getPlayerInput(IOHandler ioHandler) {
        PlayerInputConverter pic = new PlayerInputConverter(ioHandler.getString("What now? - "));
        Location locationParameter = pic.getLocationParameter(alleyLocations);
        ArrayList<Item> itemParameters = pic.getSelectedItems(player.getItems(), player.getLocation().getInteractables());
        switch(pic.getAction()){
            case 0:
                //result of an unrecognized action
                ioHandler.outputString("Unfortunately, that doesn't seem possible...");
                return true;
            case 1:
                //attempts to move to input location
                if(locationParameter == null){
                    ioHandler.outputString("You look around... but it seems like there is no such location.");
                    return true;
                }
                else if(locationParameter == player.getLocation()){
                    ioHandler.outputString("Amazingly, you are already here.");
                    return true;
                }
                else{
                    player.moveTo(locationParameter);
                    ioHandler.outputString("You move to "+locationParameter.getName());
                    if(!locationParameter.hasBeenVisited()){
                        ioHandler.outputString(locationParameter.getObserveString());
                        locationParameter.visit();
                    }
                    return !locationParameter.endsGame();
                }
            case 2:
                //observes all items input. observes current location if nothing input
                if(!itemParameters.isEmpty()){
                    for(Item item: itemParameters){
                        ioHandler.outputString(item.getObserveString());
                    }
                }
                else{
                    ioHandler.outputString(player.getLocation().getObserveString());
                }
                return true;

            case 3:
                //prints items in player inventory
                ioHandler.outputString("Currently carrying:");
                for(Carriable item: player.getItems()){
                    if(item != null){ioHandler.outputString(item.getName());}
                }
                return true;
            case 4:
                //attempts use items input together.
                if(!itemParameters.isEmpty()){
                    Interactable selectedInteractable = pic.getInteractable(player.getLocation().getInteractables());
                    Carriable selectedCarriable = pic.getCarriable(player.getItems());

                    if(selectedInteractable!=null){
                        String[] results = selectedInteractable.doInteraction(player, selectedCarriable);
                        ioHandler.outputString(results[0]);
                        return !results[1].equals("end");
                    }
                    else if (selectedCarriable!=null){
                        String[] results = selectedCarriable.doInteraction(player);
                        ioHandler.outputString(results[0]);
                        return !results[1].equals("end");
                    }
                    else{
                        ioHandler.outputString("But you couldn't find anything to use. You might have to look for it first.");
                        return true;
                    }
                }
                else{
                    ioHandler.outputString("");
                    return true;
                }
            case 5:
                //lists possible actions.
                ListOptions(ioHandler);
                return true;
            default:
                ioHandler.outputString("Something went wrong.");
                return true;
        }
    }
    public void ListOptions(IOHandler ioHandler){
        ioHandler.outputString("go to / move (location)- move location");
        ioHandler.outputString("look / observe / search / inspect (parameter)- gives more information on objects. Will instead observe the current location with no parameter.");
        ioHandler.outputString("inventory / holding - returns the items you are currently carrying around");
        ioHandler.outputString("use / interact (item) - attempts to use the item you typed. You may interact with a carried item, environmental item, OR an environmental item *with* a carriable item");
        ioHandler.outputString("help / options - displays these tips again.");
    }


}
