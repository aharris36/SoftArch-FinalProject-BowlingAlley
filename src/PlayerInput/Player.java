package PlayerInput;

import Items.Carriable;
import Locations.Location;

import java.util.ArrayList;

public class Player {
    private String name;
    private Location playerLocation;
    private ArrayList<Carriable> playerItems = new ArrayList<>();

    public Player (String name){
        this.name = name;
    }
    public String getName() {return name;}

    public Location getLocation() {return playerLocation;}

    public ArrayList<Carriable> getItems(){return playerItems;}

    public void moveTo(Location location){
        playerLocation = location;
    }

    public void pickUp(Carriable item){
        playerItems.add(item);
    }
    public void drop(int slot){
        playerItems.remove(slot);
    }
    public void drop(Carriable item){
        playerItems.remove(item);
    }

}
