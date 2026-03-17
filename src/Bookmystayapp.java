import java.util.*;

// Reservation class (represents a confirmed booking)
class Reservation {
    private static int idCounter = 1;
    private int reservationId;
    private String customerName;
    private String roomType;
    private int nights;

    public Reservation(String customerName, String roomType, int nights) {
        this.reservationId = idCounter++;
        this.customerName = customerName;
        this.roomType = roomType;
        this.nights = nights;
    }

    public int getReservationId() {
        return reservationId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNights() {
        return nights;
    }

    @Override
    public String toString() {
        return "Reservation ID: " + reservationId +
                ", Customer: " + customerName +
                ", Room: " + roomType +
                ", Nights: " + nights;
    }
}

// Booking History (stores confirmed bookings)
class BookingHistory {
    private List<Reservation> reservations = new ArrayList<>();

    // Add confirmed reservation
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    // Retrieve all reservations (read-only)
    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }
}

// Booking Report Service (generates reports)
class BookingReportService {

    public void printAllBookings(List<Reservation> reservations) {
        System.out.println("\n--- Booking History ---");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    public void printSummary(List<Reservation> reservations) {
        System.out.println("\n--- Booking Summary Report ---");

        int totalBookings = reservations.size();
        int totalNights = 0;

        Map<String, Integer> roomTypeCount = new HashMap<>();

        for (Reservation r : reservations) {
            totalNights += r.getNights();

            roomTypeCount.put(
                    r.getRoomType(),
                    roomTypeCount.getOrDefault(r.getRoomType(), 0) + 1
            );
        }

        System.out.println("Total Bookings: " + totalBookings);
        System.out.println("Total Nights Booked: " + totalNights);

        System.out.println("\nRoom Type Distribution:");
        for (String roomType : roomTypeCount.keySet()) {
            System.out.println(roomType + ": " + roomTypeCount.get(roomType));
        }
    }
}

// Main class
public class Bookmystayapp {

    public static void main(String[] args) {

        // Booking history (acts like persistence)
        BookingHistory history = new BookingHistory();

        // Simulating confirmed bookings
        Reservation r1 = new Reservation("Alice", "Deluxe", 3);
        Reservation r2 = new Reservation("Bob", "Standard", 2);
        Reservation r3 = new Reservation("Charlie", "Suite", 5);

        // Add to history
        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);

        // Admin retrieves data
        BookingReportService reportService = new BookingReportService();

        // Display all bookings
        reportService.printAllBookings(history.getReservations());

        // Generate summary report
        reportService.printSummary(history.getReservations());
    }
}