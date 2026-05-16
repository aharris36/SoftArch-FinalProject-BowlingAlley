package Locations;

import Items.Factories.BallReturnFactory;
import Items.Factories.BowlingLaneFactory;
import Items.Interactable;

public class Lane extends Location{

    public Lane(){
        observeString = "You are standing at the lane you started at. " +
                "\nNear you, you can see the lane itself, the bowling ball return, the console you typed your name in, and the table behind it." +
                "\nThe bowling balls are stored on a rack at the back of the alley.";
        interactables = new Interactable[]{
                new BowlingLaneFactory().createInteractable(),
                new BallReturnFactory().createInteractable()
        };
    }

    @Override
    public String getName() {
        return "lane";
    }
}
