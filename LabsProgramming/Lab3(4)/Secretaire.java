import java.util.ArrayList;
import java.util.List;

public class Secretaire {
    private final int id;
    private final Room location;
    private final ArrayList<Item> items = new ArrayList<Item>();
    Secretaire(int id, Room location) {
        this.id = id;
        this.location = location;
    }
    public Room getLocation() {
        return location;
    }
    public List<Item> getItems() {
        return List.copyOf(items);
    }
    public void addItem(Item item) {
        this.items.add(item);
    }  
    public void spillItems(int count) {
    for (int i = 0; i < count; i++) {
        if (items.isEmpty()) {
            break;
        }
        Item item = items.remove(0);
        location.addItem(item);
        System.out.println("Из секретера падает " + item.getTypeName());
        }
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Secretaire) == false) {
            return false;
        }
        Secretaire other = (Secretaire) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return this.id;
    }

    @Override
    public String toString() {
        return "Секретер находится в комнате " + location.getName() + " и содержит предметов " + items.size();
    }
}
