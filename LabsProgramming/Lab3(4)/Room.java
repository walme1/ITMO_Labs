import java.util.ArrayList;
import java.util.List;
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
    public List<Room> getNeighbours() {
        return List.copyOf(neighbours);
    }
    public List<Item> getFloorItems() {
        return List.copyOf(floorItems);
    }
    public void addItem(Item item) {
        this.floorItems.add(item);
    }
    public boolean removeItem(Item item) {
        return this.floorItems.remove(item);
    }
    @Override
    public String toString() {
        return this.name;
    }
}
