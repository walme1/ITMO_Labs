import java.util.ArrayList;
import java.util.List;
public abstract class Person extends Character {
    private Mood mood = Mood.CALM;
    private final Traits traits;
    private final ArrayList<Item> inventory = new ArrayList<>();
    
    protected Person(int id, String name, Room location, Traits traits) {
        super(id, name, location);
        this.traits = traits;
    }
    public Mood getMood() {
        return this.mood;
    }
    public Traits getTraits() {
        return this.traits;
    }
    public List<Item> getInventory() {
        return List.copyOf(inventory);
    }
}
