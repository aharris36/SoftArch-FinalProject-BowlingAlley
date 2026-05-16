package Locations.Factories;

import Locations.Lane;
import Locations.Location;

public class LaneFactory implements LocationFactory{
    @Override
    public Location createLocation() {
        return new Lane();
    }
}
