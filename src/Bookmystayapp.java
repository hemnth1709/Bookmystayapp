import java.util.HashMap;

abstract class Room {
    private String roomType;
    private int numberOfBeds;
    private double size;
    private double pricePerNight;

    public Room(String roomType, int numberOfBeds, double size, double pricePerNight) {
        this.roomType = roomType;
        this.numberOfBeds = numberOfBeds;
        this.size = size;
        this.pricePerNight = pricePerNight;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public double getSize() {
        return size;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public abstract void displayDetails();
}

class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 1, 20.0, 50.0);
    }

    @Override
    public void displayDetails() {
        System.out.println(getRoomType() + " - Beds: " + getNumberOfBeds() +
                ", Size: " + getSize() + " sqm, Price: $" + getPricePerNight());
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 2, 30.0, 80.0);
    }

    @Override
    public void displayDetails() {
        System.out.println(getRoomType() + " - Beds: " + getNumberOfBeds() +
                ", Size: " + getSize() + " sqm, Price: $" + getPricePerNight());
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 3, 50.0, 150.0);
    }

    @Override
    public void displayDetails() {
        System.out.println(getRoomType() + " - Beds: " + getNumberOfBeds() +
                ", Size: " + getSize() + " sqm, Price: $" + getPricePerNight());
    }
}

class RoomInventory {
    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
    }

    public void registerRoomType(String roomType, int count) {
        inventory.put(roomType, count);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }
}

class RoomSearchService {
    private RoomInventory inventory;
    private Room[] rooms;

    public RoomSearchService(RoomInventory inventory, Room[] rooms) {
        this.inventory = inventory;
        this.rooms = rooms;
    }

    public void displayAvailableRooms() {
        System.out.println("Available Rooms:");
        for (Room room : rooms) {
            if (inventory.getAvailability(room.getRoomType()) > 0) {
                room.displayDetails();
                System.out.println("Available: " + inventory.getAvailability(room.getRoomType()));
                System.out.println();
            }
        }
    }
}

public class Bookmystayapp{
    public static void main(String[] args) {
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        RoomInventory inventory = new RoomInventory();
        inventory.registerRoomType(singleRoom.getRoomType(), 5);
        inventory.registerRoomType(doubleRoom.getRoomType(), 0);
        inventory.registerRoomType(suiteRoom.getRoomType(), 2);

        Room[] rooms = {singleRoom, doubleRoom, suiteRoom};

        RoomSearchService searchService = new RoomSearchService(inventory, rooms);

        System.out.println("Welcome to Book My Stay App - Room Search");
        System.out.println("-----------------------------------------");

        searchService.displayAvailableRooms();
    }
}