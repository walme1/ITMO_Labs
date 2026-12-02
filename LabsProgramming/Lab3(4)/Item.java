public class Item {
    int id;
    ItemType type;
    String name;
    Item(int id, ItemType type) {
        this.id = id;
        this.type = type;
    }
    public int getId(int id) {
        return this.id;
    }
    public ItemType getType(ItemType type) {
        return this.type;
    }
}