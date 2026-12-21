import java.util.ArrayList;
import java.util.List;
public class House {
    private final ArrayList<Room> rooms = new ArrayList<Room>();
    private final ArrayList<Character> characters = new ArrayList<Character>();

    public void addRoom(Room room) {
        rooms.add(room);
    }
    public void addCharacter(Character character) throws RoomAccessException {
        if (characters.contains(character)) {
            throw new RoomAccessException("Персонаж уже существует");
        }
        else if (rooms.contains(character.getLocation()) == false) {
            throw new RoomAccessException("Начальная комната отсутствует в доме");
        }
        else if (canEnter(character, character.getLocation()) == false) {
            throw new RoomAccessException("Персонаж не может находиться в начальной комнате");
        }
        characters.add(character);
    }
    public List<Room> getRooms() {
        return List.copyOf(rooms);
    }
    public List<Character> getCharacters() {
        return List.copyOf(characters);
    }
    public List<Character> getOccupants(Room room) {
        List<Character> occupants = new ArrayList<Character>();
        for (Character i : characters) {
            if (i.getLocation() == room) {
                occupants.add(i);
            }
        }
        return occupants;
    }
    public boolean canEnter(Character character, Room room) {
        if (rooms.contains(room) == false) {
            return false;
        }
        List<Character> characters1= getOccupants(room);
        for (Character i : characters1) {
            if (i == character) {
                continue;
            }
            if (!character.canShareRoomWith(i) || i.canShareRoomWith(character) == false)
                return false;
        }
        return true;
    }
}
