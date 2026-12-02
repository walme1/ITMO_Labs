public class Main {
    public static void main(String [] args) {
        Item ring = new Item(1, ItemType.RING);
        Room kitchen = new Room("Кухня");
        Room canteen = new Room("Столовая");
        kitchen.connect(canteen);
        canteen.connect(kitchen);
        
    }
}
