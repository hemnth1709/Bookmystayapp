import java.io.*;
import java.util.*;

// Booking class representing a hotel booking
class Booking implements Serializable {
    private static final long serialVersionUID = 1L;
    private String guestName;
    private String roomNumber;

    public Booking(String guestName, String roomNumber) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    @Override
    public String toString() {
        return "Booking{" + "guestName='" + guestName + '\'' + ", roomNumber='" + roomNumber + '\'' + '}';
    }
}

// Inventory class representing rooms available in the hotel
class Inventory implements Serializable {
    private static final long serialVersionUID = 1L;
    private Set<String> availableRooms;

    public Inventory() {
        availableRooms = new HashSet<>();
    }

    public void addRoom(String roomNumber) {
        availableRooms.add(roomNumber);
    }

    public boolean bookRoom(String roomNumber) {
        return availableRooms.remove(roomNumber);
    }

    public void releaseRoom(String roomNumber) {
        availableRooms.add(roomNumber);
    }

    public Set<String> getAvailableRooms() {
        return availableRooms;
    }

    @Override
    public String toString() {
        return "Inventory{" + "availableRooms=" + availableRooms + '}';
    }
}

// Persistence service to save and load system state
class PersistenceService {

    private static final String FILE_NAME = "hotelSystemState.dat";

    public static void saveState(List<Booking> bookings, Inventory inventory) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(bookings);
            oos.writeObject(inventory);
            System.out.println("System state saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving system state: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> loadState() {
        Map<String, Object> state = new HashMap<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No saved state found. Starting with empty data.");
            state.put("bookings", new ArrayList<Booking>());
            state.put("inventory", new Inventory());
            return state;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            List<Booking> bookings = (List<Booking>) ois.readObject();
            Inventory inventory = (Inventory) ois.readObject();
            state.put("bookings", bookings);
            state.put("inventory", inventory);
            System.out.println("System state loaded successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading system state: " + e.getMessage());
            state.put("bookings", new ArrayList<Booking>());
            state.put("inventory", new Inventory());
        }

        return state;
    }
}

// Main program demonstrating Use Case 12
public class Bookmystayapp {

    public static void main(String[] args) {
        // Load previous state
        Map<String, Object> state = PersistenceService.loadState();
        List<Booking> bookings = (List<Booking>) state.get("bookings");
        Inventory inventory = (Inventory) state.get("inventory");

        // Example inventory initialization (only if empty)
        if (inventory.getAvailableRooms().isEmpty()) {
            inventory.addRoom("101");
            inventory.addRoom("102");
            inventory.addRoom("103");
        }

        // Sample booking
        Booking newBooking = new Booking("Alice", "101");
        if (inventory.bookRoom(newBooking.getRoomNumber())) {
            bookings.add(newBooking);
            System.out.println("Room booked successfully: " + newBooking);
        } else {
            System.out.println("Room is not available: " + newBooking.getRoomNumber());
        }

        // Show current state
        System.out.println("Current Bookings: " + bookings);
        System.out.println("Current Inventory: " + inventory);

        // Save state before shutdown
        PersistenceService.saveState(bookings, inventory);
    }
}