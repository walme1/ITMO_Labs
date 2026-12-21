public class Child extends Person{
    public Child(int id, String name, Room location, Traits traits) {
        super(id, name, location, traits);
    }
    @Override
    public boolean canShareRoomWith(Character other) {
        return !(other instanceof Thief);
    }
    public void collectItems(ItemType type) {
        for (Item i : this.getLocation().getFloorItems()) {
            if (i.getType() == type) {
                this.pickUp(i);
            }
        }
    }
}
