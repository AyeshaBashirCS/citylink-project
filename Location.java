
package citylink;

public class Location {

    String name;
    char type;

    public Location(String name, char type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public char getType() {
        return type;
    }

    public void display() {
        System.out.println("Location: " + name);

        if (type == 'H') {
            System.out.println("Type: Hospital");
        } else {
            System.out.println("Type: Normal");
        }
    }
}
