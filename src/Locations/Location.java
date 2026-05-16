package Locations;

import Items.Interactable;

public abstract class Location {
    String observeString;
    boolean visited;
    boolean endsGame;
    Interactable[] interactables;
    public abstract String getName();
    public String getObserveString(){
        return observeString;
    }
    public boolean hasBeenVisited(){
        return visited;
    }
    public boolean endsGame(){
        return endsGame;
    }
    public Interactable[] getInteractables(){
        return interactables;
    }
    public void visit(){
        visited = true;
    }
}
