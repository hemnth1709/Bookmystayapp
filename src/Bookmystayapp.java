import java.util.LinkedList;
import java.util.Queue;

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

    public void displayQueue() {
        System.out.println("Current Booking Request Queue:");
        for (Reservation r : queue) {
            r.displayReservation();
        }
        System.out.println();
    }
}

public class Bookmystayapp{
    public static void main(String[] args) {
        BookingRequestQueue requestQueue = new BookingRequestQueue();

        Reservation r1 = new Reservation("Alice", "Single Room");
        Reservation r2 = new Reservation("Bob", "Double Room");
        Reservation r3 = new Reservation("Charlie", "Suite Room");
        Reservation r4 = new Reservation("Diana", "Single Room");

        requestQueue.addRequest(r1);
        requestQueue.addRequest(r2);
        requestQueue.addRequest(r3);
        requestQueue.addRequest(r4);

        System.out.println("Welcome to Book My Stay App - Booking Requests (FIFO)");
        System.out.println("------------------------------------------------------");

        requestQueue.displayQueue();

        System.out.println("Processing Requests in Order:");
        while (!requestQueue.isEmpty()) {
            Reservation r = requestQueue.pollRequest();
            r.displayReservation();
        }
    }
}