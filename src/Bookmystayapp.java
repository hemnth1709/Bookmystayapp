import java.util.*;
import java.util.concurrent.*;

// Represents a hotel room
class Room {
    private final int roomNumber;
    private boolean isBooked;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.isBooked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void book() {
        isBooked = true;
    }
}

// Represents a booking request from a guest
class BookingRequest {
    private final String guestName;

    public BookingRequest(String guestName) {
        this.guestName = guestName;
    }

    public String getGuestName() {
        return guestName;
    }
}

// Manages hotel rooms and handles booking requests
class Hotel {
    private final List<Room> rooms;
    private final Queue<BookingRequest> bookingQueue;

    public Hotel(int totalRooms) {
        rooms = new ArrayList<>();
        for (int i = 1; i <= totalRooms; i++) {
            rooms.add(new Room(i));
        }
        bookingQueue = new LinkedList<>();
    }

    // Add a booking request to the shared queue
    public synchronized void addBookingRequest(BookingRequest request) {
        bookingQueue.add(request);
        System.out.println("Booking request added for " + request.getGuestName());
    }

    // Process a single booking request
    public void processBooking() {
        BookingRequest request;

        synchronized (this) { // Critical section for queue access
            request = bookingQueue.poll();
            if (request == null) return; // No requests to process
        }

        synchronized (rooms) { // Critical section for room allocation
            for (Room room : rooms) {
                if (!room.isBooked()) {
                    room.book();
                    System.out.println("Room " + room.getRoomNumber() + " booked for " + request.getGuestName());
                    return;
                }
            }
            System.out.println("No rooms available for " + request.getGuestName());
        }
    }

    public int availableRooms() {
        synchronized (rooms) {
            int count = 0;
            for (Room room : rooms) {
                if (!room.isBooked()) count++;
            }
            return count;
        }
    }
}

// Runnable that simulates booking requests being processed concurrently
class BookingProcessor implements Runnable {
    private final Hotel hotel;

    public BookingProcessor(Hotel hotel) {
        this.hotel = hotel;
    }

    @Override
    public void run() {
        hotel.processBooking();
    }
}

public class Bookmystayapp {
    public static void main(String[] args) throws InterruptedException {
        Hotel hotel = new Hotel(5); // Hotel with 5 rooms

        // Simulate multiple guests sending booking requests concurrently
        String[] guests = {"Alice", "Bob", "Charlie", "Diana", "Ethan", "Fiona", "George"};

        for (String guest : guests) {
            hotel.addBookingRequest(new BookingRequest(guest));
        }

        // Create a thread pool to process booking requests concurrently
        ExecutorService executor = Executors.newFixedThreadPool(3); // 3 threads
        for (int i = 0; i < guests.length; i++) {
            executor.execute(new BookingProcessor(hotel));
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Booking simulation completed. Available rooms: " + hotel.availableRooms());
    }
}