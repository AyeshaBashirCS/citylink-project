
package citylink;

import java.util.ArrayList;

public class CityGraph {

    ArrayList<Location> locations;

    public CityGraph() {
        locations = new ArrayList<>();
    }

    public void addLocation(String name, char type) {

        Location location = new Location(name, type);

        locations.add(location);

        System.out.println(name + " added successfully.");
    }

    public void displayLocations() {

        System.out.println("\nCITY LOCATIONS");

        for (Location location : locations) {
            location.display();
            System.out.println("----------------");
        }
    }

    public int getTotalLocations() {
        return locations.size();
    }
}
