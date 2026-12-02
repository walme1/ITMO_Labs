public abstract class Character {
    private final int id;
    private final String name;
    private Room location;
    
    protected Character(int id, String name, Room location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }
    public int getId() {
        return this.id;
    }
    public String getName() {
        return this.name;
    }
    public Room getLocation() {
        return this.location;
    }
    public abstract boolean canShareRoomWith(Character other);
}
