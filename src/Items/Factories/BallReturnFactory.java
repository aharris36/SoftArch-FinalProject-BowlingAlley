package Items.Factories;

import Items.BallReturn;
import Items.Interactable;

public class BallReturnFactory implements InteractableFactory{
    @Override
    public Interactable createInteractable() {
        return new BallReturn();
    }
}
