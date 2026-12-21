public class Item {
    private final int id;
    private final ItemType type;
    Item(int id, ItemType type) {
        this.id = id;
        this.type = type;
    }
    public ItemType getType() {
        return this.type;
    }
    public String getTypeName() {
        return type.getName();
    }
    @Override
    public boolean equals(Object obj) {
    if (this == obj) {
        return true;
    }
    if ((obj instanceof Item) == false) {
        return false;
    }
    Item other = (Item) obj;
    return this.id == other.id;
}

    @Override
    public int hashCode() {
        return this.id;
}
    @Override
    public String toString() {
        return "Предмет " + getTypeName() + " с номером " + id;
}
}