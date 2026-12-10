public abstract class Character {
    private final int id;
    private final String name;
    private Room location;
    
    protected Character(int id, String name, Room location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }
    public String getName() {
        return this.name;
    }
    public Room getLocation() {
        return this.location;
    }
    public abstract boolean canShareRoomWith(Character other);

    public void moveTo(Room goal, House house) throws RoomAccessException {
        if (house.getCharacters().contains(this) == false) {
            throw new RoomAccessException("Персонаж отсутствует в доме");
        }
        else if (house.getRooms().contains(goal) == false) {
            throw new RoomAccessException("Комната отсутствует в доме");
        }
        else if (location.getNeighbours().contains(goal) == false) {
            throw new RoomAccessException("Комнаты не соединены");
        }
        else if (house.canEnter(this, goal) == false) {
            throw new RoomAccessException("Вход в комнату запрещён");
        }
        System.out.println(getName() + " перемещается из комнаты " + location.getName() + " в комнату " + goal.getName());
        location = goal;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Character) == false) {
            return false;
        }
        Character other = (Character) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return this.id;
    }
    @Override
    public String toString() {
        return name + " находится в комнате " + location.getName();
    }
}
