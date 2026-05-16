package Items.Strategies;

import Items.Carriable;
import PlayerInput.Player;

public class InteractDoBowling implements InteractStrategy{
    @Override
    public String[] interact(Player player, Carriable carriable) {
        if(carriable!=null){
            if(carriable.getName().equals("bowling ball")){
                player.drop(carriable);
                return new String[]{"You roll the ball down the lane... and get a strike! You have successfully bowled.\nYou Win!","end"};
            }
            return new String[]{"Attempting to throw anything but a bowling ball is probably a bad idea.",""};
        }
        else{
            return new String[]{"You pretend to roll a ball down the lane.\n...This obviously does nothing.",""};
        }
    }
}
