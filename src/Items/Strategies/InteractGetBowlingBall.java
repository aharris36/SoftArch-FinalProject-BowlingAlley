package Items.Strategies;

import Items.BowlingBall;
import Items.Carriable;
import PlayerInput.Player;

import java.util.ArrayList;

public class InteractGetBowlingBall implements InteractStrategy{
    @Override
    public String[] interact(Player player, Carriable carriable) {
        if(carriable!=null){
            if(carriable.getName().equals("bowling ball")){
                player.drop(carriable);
                return new String[]{"You return the bowling ball.",""};
            }
            else{
                return new String[]{"This isn't a bowling ball, so you probably shouldn't leave it here...",""};
            }
        }
        else{
            player.pickUp(new BowlingBall());
            return new String[]{"You pick up one of the bowling balls.",""};
        }
    }
}
