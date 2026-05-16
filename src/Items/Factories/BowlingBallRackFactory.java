package Items.Factories;

import Items.BowlingBallRack;
import Items.Interactable;

public class BowlingBallRackFactory implements InteractableFactory{
    @Override
    public Interactable createInteractable() {
        return new BowlingBallRack();
    }
}
