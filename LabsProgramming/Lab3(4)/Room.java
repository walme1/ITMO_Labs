import java.util.ArrayList;

public class Room {
    private final String name;
    private final ArrayList<Room> neighbours = new ArrayList<Room>();
    private final ArrayList<Item> floorItems = new ArrayList<Item>();
    Room(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
    public void connect(Room room) {
        if (this == room) {
            return;
        }
        if (neighbours.contains(room) == false) {
            this.neighbours.add(room);
            room.neighbours.add(this);
        }
    }
}
