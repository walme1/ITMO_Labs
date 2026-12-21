public class Ghost extends Character {
    private int energy;
    private final int scareIntensity;
    public Ghost(int id, String name, Room location, int energy, int scareIntensity) {
        super(id, name, location);
        this.energy = energy;
        this.scareIntensity = scareIntensity;
    }
    public void scare(Scareable target) {
        if (this.getEnergy() > 0 && target.getLocation() == this.getLocation()) {
            System.out.println("Привидение пытается напугать персонажа");
            target.getScared(scareIntensity);
        }
    }
    public int getEnergy() {
        return this.energy;
    }
    public void shout() {
        if (this.energy > 0) {
            this.energy = Math.max(0, this.energy - 10);
            System.out.println("Привидение издает страшный крик");
            System.out.println("У привидения осталось энергии " + energy);
        }
    }
    public boolean isTired() {
        if (this.getEnergy() == 0) {
            return true;
        } else {
            return false;
        }
    }
    @Override
    public boolean canShareRoomWith(Character other) {
        return true;
    }
    public void follow(Character target, House house) throws RoomAccessException {
        if (this.isTired()) {
            return;
        }
        else if (this.getLocation() == target.getLocation()) {
            return;
        }
        this.moveTo(target.getLocation(), house);
        this.energy = Math.max(0, this.energy - 5);
        System.out.println("Привидение преследует персонажа по имени " + target.getName());
        System.out.println("У привидения осталось энергии " + energy);
        if (isTired()) {
            System.out.println("Привидение устало");
        }
    }
}