import java.util.*;

// Custom exception for booking errors
class BookingException extends Exception {
    public BookingException(String message) {
        super(message);
    }
}

// Represents the hotel inventory and bookings
class HotelInventory {
    private Map<String, Integer> rooms; // Room type -> available count
    private Map<String, Stack<String>> bookedRooms; // Room type -> stack of booked room IDs
    private int roomCounter = 1; // Unique room ID generator

    public HotelInventory() {
        rooms = new HashMap<>();
        bookedRooms = new HashMap<>();

        rooms.put("Single", 5);
        rooms.put("Double", 3);
        rooms.put("Suite", 2);

        // Initialize stacks for each room type
        for (String roomType : rooms.keySet()) {
            bookedRooms.put(roomType, new Stack<>());
        }
    }

    // Validate room type
    private void validateRoomType(String roomType) throws BookingException {
        if (!rooms.containsKey(roomType)) {
            throw new BookingException("Invalid room type: " + roomType);
        }
    }

    // Book a room
    public String bookRoom(String roomType) throws BookingException {
        validateRoomType(roomType);

        int available = rooms.get(roomType);
        if (available <= 0) {
            throw new BookingException("No " + roomType + " rooms available.");
        }

        // Generate room ID
        String roomID = roomType.substring(0, 1).toUpperCase() + roomCounter++;
        rooms.put(roomType, available - 1);
        bookedRooms.get(roomType).push(roomID);

        System.out.println("Booking successful! Room ID: " + roomID);
        return roomID;
    }

    // Cancel a booking
    public void cancelBooking(String roomType) throws BookingException {
        validateRoomType(roomType);

        Stack<String> roomStack = bookedRooms.get(roomType);

        if (roomStack.isEmpty()) {
            throw new BookingException("No bookings to cancel for room type: " + roomType);
        }

        // LIFO rollback: most recent booking canceled first
        String releasedRoomID = roomStack.pop();
        rooms.put(roomType, rooms.get(roomType) + 1);

        System.out.println("Cancellation successful! Released Room ID: " + releasedRoomID);
    }

    // Display current inventory and bookings
    public void displayInventory() {
        System.out.println("\n=== Current Room Status ===");
        for (String type : rooms.keySet()) {
            System.out.println(type + " Rooms Available: " + rooms.get(type) + ", Booked: " + bookedRooms.get(type));
        }
    }
}

// Main program
public class Bookmystayapp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelInventory inventory = new HotelInventory();

        System.out.println("=== Welcome to Book My Stay: Booking & Cancellation System ===");

        while (true) {
            System.out.println("\nOptions: book | cancel | exit");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("exit")) {
                System.out.println("Exiting system. Thank you!");
                break;
            }

            try {
                System.out.print("Enter Room Type (Single/Double/Suite): ");
                String roomType = scanner.nextLine();

                switch (choice.toLowerCase()) {
                    case "book":
                        inventory.bookRoom(roomType);
                        break;
                    case "cancel":
                        inventory.cancelBooking(roomType);
                        break;
                    default:
                        System.out.println("Invalid option! Choose 'book', 'cancel', or 'exit'.");
                }
            } catch (BookingException e) {
                System.out.println("Operation Failed: " + e.getMessage());
            }

            inventory.displayInventory();
        }

        scanner.close();
    }
}