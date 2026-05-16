package PlayerInput;

import Items.Carriable;
import Items.Interactable;
import Items.Item;
import Locations.Location;

import java.util.ArrayList;

public class PlayerInputConverter {
    private String input;

    public PlayerInputConverter(String input){
        this.input = replaceAlias(input);
    }

    private String replaceAlias(String input) {
        switch(input){
            default: return input;
        }
    }

    public int getAction() {
        if(input.contains("go to")||input.contains("move")){
            return 1;
        }
        else if(input.contains("look")||input.contains("observe")||input.contains("search")||input.contains("inspect")){
            return 2;
        }
        else if(input.contains("inventory")||input.contains("holding")){
            return 3;
        }
        else if(input.contains("use")||input.contains("interact")){
            return 4;
        }
        else if(input.contains("help")||input.contains("options")){
            return 5;
        }
        else{return 0;}
    }

    public Location getLocationParameter(Location[] alleyLocations) {
        for (Location alleyLocation : alleyLocations) {
            if (input.contains(alleyLocation.getName())) {
                return alleyLocation;
            }
        }
        return null;
    }

    public ArrayList<Item> getSelectedItems(ArrayList<Carriable> items, Interactable[] interactables) {
        ArrayList<Item> returnList = new ArrayList<>();
        for(Item item : items){
            if(input.contains(item.getName())){returnList.add(item);}
        }
        for(Item item : interactables){
            if(input.contains(item.getName())){returnList.add(item);}
        }
        return returnList;
    }

    public Interactable getInteractable(Interactable[] interactables) {
        for(Interactable interactable : interactables){
            if(input.contains(interactable.getName())){return interactable;}
        }
        return null;
    }

    public Carriable getCarriable(ArrayList<Carriable> items) {
        for(Carriable item : items){
            if(input.contains(item.getName())){return item;}
        }
        return null;
    }
}
