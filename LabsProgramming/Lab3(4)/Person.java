import java.util.ArrayList;
import java.util.List;
public abstract class Person extends Character implements Scareable{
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
    public List<Item> getInventory() {
        return List.copyOf(inventory);
    }
    @Override
    public void getScared(int intensity) {
        if (intensity > traits.courage()) {
            mood = Mood.SCARED;
            System.out.println(getName() + " испугался привидения");
        } else {
            System.out.println(getName() + " не испугался привидения");
        }
    }
    public void pickUp(Item item) {
        if (this.getLocation().removeItem(item)) {
            inventory.add(item);
            System.out.println(getName() + " поднимает предмет " + item.getTypeName());
        }
    }
    public void dropItem(Item item) {
        if (inventory.remove(item)) {
            getLocation().addItem(item);
            System.out.println(getName() + " роняет предмет " + item.getTypeName());
        }
    }
    public void putItem(Item item, Secretaire secretaire) {
        if (secretaire.getLocation() != this.getLocation()) {
            return;
        } else if (inventory.remove(item)) {
            secretaire.addItem(item);
            System.out.println(getName() + " кладет в секретер " + item.getTypeName());
        }
    }
    public void happiness() {
        this.mood = Mood.HAPPY;
        System.out.println(getName() + " радуется");
    }
}
