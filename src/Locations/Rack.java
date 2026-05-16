package Locations;

import Items.BowlingBallRack;
import Items.Factories.BowlingBallRackFactory;
import Items.Interactable;

public class Rack extends Location{
    public Rack(){
        observeString = "You walk up to the bowling ball rack. Interact with it to grab a ball!";
        interactables = new Interactable[]{
                new BowlingBallRackFactory().createInteractable()
        };

    }
    @Override
    public String getName() {
        return "rack";
    }
}
