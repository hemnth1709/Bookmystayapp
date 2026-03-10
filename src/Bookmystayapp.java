import java.util.*;

class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayReservation() {
        System.out.println("Guest: " + guestName + ", Requested Room: " + roomType);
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

    public boolean allocateRoom(String roomType) {
        int available = getAvailability(roomType);
        if (available > 0) {
            inventory.put(roomType, available - 1);
            return true;
        }
        return false;
    }

    public void displayInventory() {
        System.out.println("Current Inventory:");
        for (String roomType : inventory.keySet()) {
            System.out.println(roomType + " - Available: " + inventory.get(roomType));
        }
        System.out.println();
    }
}

class BookingRequestQueue {
    private Queue<Reservation> queue;

    public BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {
        queue.add(reservation);
    }

    public Reservation pollRequest() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

class RoomAllocationService {
    private RoomInventory inventory;
    private HashMap<String, Set<String>> allocatedRooms;

    public RoomAllocationService(RoomInventory inventory) {
        this.inventory = inventory;
        allocatedRooms = new HashMap<>();
    }

    private String generateRoomID(String roomType) {
        return roomType.substring(0, 3).toUpperCase() + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public void processReservation(Reservation reservation) {
        String roomType = reservation.getRoomType();
        if (inventory.allocateRoom(roomType)) {
            String roomID = generateRoomID(roomType);
            allocatedRooms.computeIfAbsent(roomType, k -> new HashSet<>()).add(roomID);
            System.out.println("Reservation Confirmed: " + reservation.getGuestName() +
                    ", Room Type: " + roomType + ", Room ID: " + roomID);
        } else {
            System.out.println("Reservation Failed (No Availability): " + reservation.getGuestName() +
                    ", Room Type: " + roomType);
        }
    }

    public void displayAllocatedRooms() {
        System.out.println("\nAllocated Room IDs:");
        for (String roomType : allocatedRooms.keySet()) {
            System.out.println(roomType + ": " + allocatedRooms.get(roomType));
        }
        System.out.println();
    }
}

public class Bookmystayapp{
    public static void main(String[] args) {
        RoomInventory inventory = new RoomInventory();
        inventory.registerRoomType("Single Room", 2);
        inventory.registerRoomType("Double Room", 1);
        inventory.registerRoomType("Suite Room", 1);

        BookingRequestQueue requestQueue = new BookingRequestQueue();
        requestQueue.addRequest(new Reservation("Alice", "Single Room"));
        requestQueue.addRequest(new Reservation("Bob", "Double Room"));
        requestQueue.addRequest(new Reservation("Charlie", "Single Room"));
        requestQueue.addRequest(new Reservation("Diana", "Suite Room"));
        requestQueue.addRequest(new Reservation("Eve", "Single Room"));

        RoomAllocationService allocationService = new RoomAllocationService(inventory);

        System.out.println("Welcome to Book My Stay App - Room Allocation");
        System.out.println("--------------------------------------------\n");

        while (!requestQueue.isEmpty()) {
            Reservation r = requestQueue.pollRequest();
            allocationService.processReservation(r);
        }

        inventory.displayInventory();
        allocationService.displayAllocatedRooms();
    }
}