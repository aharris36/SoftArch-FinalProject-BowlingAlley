package Items.Factories;

import Items.BowlingLane;
import Items.Interactable;

public class BowlingLaneFactory implements  InteractableFactory{
    @Override
    public Interactable createInteractable() {
        return new BowlingLane();
    }
}
