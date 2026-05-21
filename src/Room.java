// Room class to store room details
public class Room {
    int roomNumber;
    String category; // Standard, Deluxe, Suite
    double pricePerNight;
    boolean isAvailable;

    Room(int roomNumber, String category, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.isAvailable = true;
    }

    void display() {
        System.out.printf("  Room %-4d | %-10s | Rs.%-8.0f | %s%n",
            roomNumber, category, pricePerNight,
            isAvailable ? "Available" : "Booked");
    }
}
