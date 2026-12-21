import java.util.List;
public class Main {
    public static void main(String[] args) {
        try {
            House house = new House();
            Room exit = new Room("Выход");
            Room stair = new Room("Лестница");
            Room landing = new Room("Лестничная площадка");
            Room lobby = new Room("Прихожая");
            Room canteen = new Room("Столовая");
            Room kitchen = new Room("Кухня");
            Room childrenRoom = new Room("Комната детей");
            exit.connect(stair);
            stair.connect(landing);
            landing.connect(lobby);
            lobby.connect(canteen);
            canteen.connect(kitchen);
            canteen.connect(childrenRoom);
            house.addRoom(exit);
            house.addRoom(stair);
            house.addRoom(landing);
            house.addRoom(lobby);
            house.addRoom(canteen);
            house.addRoom(kitchen);
            house.addRoom(childrenRoom);

            Thief rulle = new Thief(
                1, "Рулле", exit,
                new Traits((int) (Math.random() * 51) + 20)
            );
            Thief fille = new Thief(
                2, "Филле", exit,
                new Traits((int) (Math.random() * 51) + 20)
            );
            Child baby = new Child(
                3, "Малыш", childrenRoom, new Traits(50)
            );
            Child gunilla = new Child(
                4, "Гунилла", childrenRoom, new Traits(60)
            );
            Child krister = new Child(
                5, "Кристер", childrenRoom, new Traits(70)
            );
            Ghost ghost = new Ghost(
                6, "Привидение", canteen,
                (int) (Math.random() * 81) + 20,
                (int) (Math.random() * 41) + 60
            );
            house.addCharacter(rulle);
            house.addCharacter(fille);
            house.addCharacter(baby);
            house.addCharacter(gunilla);
            house.addCharacter(krister);
            house.addCharacter(ghost);
            Secretaire secretaire = new Secretaire(1, canteen);
            secretaire.addItem(new Item(1, ItemType.MONEY));
            secretaire.addItem(new Item(2, ItemType.RING));
            secretaire.addItem(new Item(3, ItemType.BROOCH));
            secretaire.addItem(new Item(4, ItemType.FORK));
            secretaire.addItem(new Item(5, ItemType.SPOON));
            secretaire.addItem(new Item(6, ItemType.MONEY));
            secretaire.addItem(new Item(7, ItemType.RING));
            secretaire.addItem(new Item(8, ItemType.FORK));
            secretaire.addItem(new Item(9, ItemType.SPOON));
            secretaire.addItem(new Item(10, ItemType.BROOCH));
            List<Room> robberyRoute = List.of(
                stair, landing, lobby, canteen
            );
            List<Room> escapeRoute = List.of(
                lobby, landing, stair, exit
            );
            List<Room> childrenRoute = List.of(canteen);
            Scenario scenario = new Scenario(
                house, secretaire,
                rulle, fille, baby, gunilla, krister, ghost,
                robberyRoute, escapeRoute, childrenRoute
            );
            scenario.run();
        } catch (RoomAccessException ex) {
            System.out.println(ex.getMessage());
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}

