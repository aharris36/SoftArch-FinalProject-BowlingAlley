package Locations.Factories;

import Locations.Location;
import Locations.Rack;

public class RackFactory implements LocationFactory {
    @Override
    public Location createLocation() {
        return new Rack();
    }
}
