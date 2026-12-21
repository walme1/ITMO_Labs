import java.util.List;
public class Scenario {
    private final House house;
    private final Secretaire secretaire;
    private final Thief rulle;
    private final Thief fille;
    private final Child baby;
    private final Child gunilla;
    private final Child krister;
    private final Ghost ghost;
    private final List<Room> robberyRoute;
    private final List<Room> escapeRoute;
    private final List<Room> childrenRoute;
    
    Scenario(House house, Secretaire secretaire, 
        Thief rulle, Thief fille, Child baby, Child gunilla, 
        Child krister, Ghost ghost, List<Room> robberyRoute,
    List<Room> escapeRoute, List<Room> childrenRoute) {
            this.house = house;
            this.secretaire = secretaire;
            this.rulle = rulle;
            this.fille = fille;
            this.baby = baby;
            this.gunilla = gunilla;
            this.krister = krister;
            this.ghost = ghost;
            this.robberyRoute = robberyRoute;
            this.escapeRoute = escapeRoute;
            this.childrenRoute = childrenRoute;
    }
    private boolean followRoute(Character character, List<Room> route) {
        try {
            for (Room room : route) {
                character.moveTo(room, house);
            }
            return true;
        }
        catch(RoomAccessException ex) {
            System.out.println(ex.getMessage());
            return false;
        }
    }
    private boolean robbery() {
        System.out.println("Воры пробрались в дом!");
        if (followRoute(rulle, robberyRoute) == false || followRoute(fille, robberyRoute) == false) {
            return false;
        }
        if (rulle.getLocation() != secretaire.getLocation() || fille.getLocation() != secretaire.getLocation()) {
            return false;
        } 
        System.out.println("Рулле и Филле нашли секретер");
        int size = secretaire.getItems().size();
        if (size != 0) {
            int count = (int) (Math.random() * size) + 1;
            rulle.openSecretaire(secretaire, count);
        }
        return true;
    }
    private boolean chase() {
        System.out.println("Появилось привидение");
        ghost.scare(rulle);
        ghost.scare(fille);
        if (rulle.getMood() != Mood.SCARED || fille.getMood() != Mood.SCARED) {
            System.out.println("Не все воры испугались привидения");
            System.out.println("Дети остаются в своей комнате");
            return false;
        }
        System.out.println("Воры испугались и начали убегать");
        try {
            for (Room room : escapeRoute) {
                rulle.moveTo(room, house);
                fille.moveTo(room, house);
                ghost.follow(rulle, house);
                if (ghost.isTired() == false) {
                double probability = 0.5;
                    if (Math.random() < probability) {
                    ghost.shout();
                    }
                }
            }
        } catch (RoomAccessException ex) {
            System.out.println(ex.getMessage());
            return false;
        }
        System.out.println("Воры покинули дом");
        return true;
    }
    private boolean collectItems() {
        if (followRoute(baby, childrenRoute) == false || followRoute(gunilla, childrenRoute) == false || followRoute(krister, childrenRoute) == false) {
            return false;
        }
        if (gunilla.getLocation() != secretaire.getLocation() ||
        baby.getLocation() != secretaire.getLocation() || 
        krister.getLocation() != secretaire.getLocation()) {
            return false;
        }
        System.out.println("Дети обнаружили разбросанные предметы");
        System.out.println("Дети начинают собирать предметы");
        baby.collectItems(ItemType.MONEY);
        baby.collectItems(ItemType.RING);
        baby.collectItems(ItemType.BROOCH);
        gunilla.collectItems(ItemType.FORK);
        krister.collectItems(ItemType.SPOON);
        baby.happiness();
        gunilla.happiness();
        krister.happiness();
        return true;
    }
    public void run() {
        if (robbery() == false || chase() == false || collectItems() == false) {
            return;
        }
        System.out.println("КОНЕЦ!");
    }
}
