import java.util.*;

// Custom Exception for Invalid Booking
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Room Inventory Manager
class HotelInventory {
    private Map<String, Integer> rooms;

    public HotelInventory() {
        rooms = new HashMap<>();
        rooms.put("Single", 5);
        rooms.put("Double", 3);
        rooms.put("Suite", 2);
    }

    // Validate room type
    public void validateRoomType(String roomType) throws InvalidBookingException {
        if (!rooms.containsKey(roomType)) {
            throw new InvalidBookingException("Invalid room type: " + roomType);
        }
    }

    // Check availability
    public void checkAvailability(String roomType, int quantity) throws InvalidBookingException {
        int available = rooms.get(roomType);

        if (quantity <= 0) {
            throw new InvalidBookingException("Booking quantity must be greater than zero.");
        }

        if (quantity > available) {
            throw new InvalidBookingException("Not enough rooms available. Requested: "
                    + quantity + ", Available: " + available);
        }
    }

    // Book rooms safely
    public void bookRoom(String roomType, int quantity) throws InvalidBookingException {
        validateRoomType(roomType);
        checkAvailability(roomType, quantity);

        int updated = rooms.get(roomType) - quantity;

        // Guard against invalid state
        if (updated < 0) {
            throw new InvalidBookingException("System error: Inventory cannot be negative.");
        }

        rooms.put(roomType, updated);
        System.out.println("Booking successful! " + quantity + " " + roomType + " room(s) booked.");
    }

    // Display current inventory
    public void displayInventory() {
        System.out.println("\nCurrent Room Availability:");
        for (Map.Entry<String, Integer> entry : rooms.entrySet()) {
            System.out.println(entry.getKey() + " Rooms: " + entry.getValue());
        }
    }
}

// Main Class
public class Bookmystayapp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelInventory inventory = new HotelInventory();

        System.out.println("=== Welcome to Book My Stay ===");

        while (true) {
            try {
                System.out.print("\nEnter Room Type (Single/Double/Suite) or 'exit': ");
                String roomType = scanner.nextLine();

                if (roomType.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting system. Thank you!");
                    break;
                }

                System.out.print("Enter number of rooms: ");
                int quantity = Integer.parseInt(scanner.nextLine());

                // Attempt booking
                inventory.bookRoom(roomType, quantity);

            } catch (InvalidBookingException e) {
                // Graceful failure handling
                System.out.println("Booking Failed: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            } catch (Exception e) {
                // Catch unexpected errors
                System.out.println("Unexpected error occurred: " + e.getMessage());
            }

            // System continues running safely
            inventory.displayInventory();
        }

        scanner.close();
    }
}