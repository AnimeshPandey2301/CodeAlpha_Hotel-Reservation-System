// Reservation class - stores booking info
public class Reservation {
    int reservationId;
    String guestName;
    String phone;
    String email;
    int roomNumber;
    String roomCategory;
    String checkInDate;
    String checkOutDate;
    int nights;
    double totalAmount;
    String paymentMethod; // Credit Card, Debit Card, UPI, Cash
    boolean isPaid;
    boolean isCancelled;

    Reservation(int reservationId, String guestName, String phone, String email,
                int roomNumber, String roomCategory, String checkInDate,
                String checkOutDate, int nights, double totalAmount) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.phone = phone;
        this.email = email;
        this.roomNumber = roomNumber;
        this.roomCategory = roomCategory;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.nights = nights;
        this.totalAmount = totalAmount;
        this.paymentMethod = "";
        this.isPaid = false;
        this.isCancelled = false;
    }

    void display() {
        System.out.println("  -----------------------------------------");
        System.out.println("  Reservation ID : " + reservationId);
        System.out.println("  Guest Name     : " + guestName);
        System.out.println("  Phone          : " + phone);
        System.out.println("  Email          : " + email);
        System.out.println("  Room Number    : " + roomNumber);
        System.out.println("  Room Category  : " + roomCategory);
        System.out.println("  Check-in       : " + checkInDate);
        System.out.println("  Check-out      : " + checkOutDate);
        System.out.println("  Nights         : " + nights);
        System.out.printf("  Total Amount   : Rs.%.0f%n", totalAmount);
        System.out.println("  Payment        : " + (isPaid ? paymentMethod + " (Paid)" : "Not Paid"));
        System.out.println("  Status         : " + (isCancelled ? "Cancelled" : "Confirmed"));
        System.out.println("  -----------------------------------------");
    }
}
