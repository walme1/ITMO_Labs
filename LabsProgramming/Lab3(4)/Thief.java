public class Thief extends Person {
    public Thief(int id, String name, Room location, Traits traits) {
        super(id, name, location, traits);
    }
    @Override
    public boolean canShareRoomWith(Character other) {
        return !(other instanceof Child);
    }
    public void openSecretaire(Secretaire secretaire, int count) {
        if (this.getLocation() != secretaire.getLocation()) {
            return;
        }
        System.out.println(getName() + " открывает секретер");
        secretaire.spillItems(count);
    }
}