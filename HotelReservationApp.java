import java.util.Scanner;

public class HotelReservationApp {

    static Scanner sc = new Scanner(System.in);
    static HotelManager manager = new HotelManager();

    public static void main(String[] args) {
        System.out.println("\n========================================");
        System.out.println("   GRAND HORIZON HOTEL - Booking System");
        System.out.println("========================================\n");

        boolean running = true;
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Search Available Rooms");
            System.out.println("2. Make a Reservation");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. View All Bookings");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": searchRooms(); break;
                case "2": makeReservation(); break;
                case "3": cancelReservation(); break;
                case "4": viewBooking(); break;
                case "5": viewAllBookings(); break;
                case "6":
                    running = false;
                    System.out.println("\nThank you for using the hotel system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    // search rooms by category
    static void searchRooms() {
        System.out.println("\nFilter by category:");
        System.out.println("1. Standard (Rs.2000/night)");
        System.out.println("2. Deluxe (Rs.4500/night)");
        System.out.println("3. Suite (Rs.8000/night)");
        System.out.println("4. Show All");
        System.out.print("Choice: ");
        String ch = sc.nextLine().trim();

        String category = "";
        if (ch.equals("1")) category = "Standard";
        else if (ch.equals("2")) category = "Deluxe";
        else if (ch.equals("3")) category = "Suite";

        manager.showAvailableRooms(category);
    }

    // book a room
    static void makeReservation() {
        System.out.println("\n--- New Reservation ---");

        System.out.print("Guest Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name cannot be empty."); return; }

        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();
        if (phone.isEmpty()) { System.out.println("Phone cannot be empty."); return; }

        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        // show room categories
        System.out.println("\nRoom Categories:");
        System.out.println("1. Standard - Rs.2000/night");
        System.out.println("2. Deluxe   - Rs.4500/night");
        System.out.println("3. Suite    - Rs.8000/night");
        System.out.print("Select category (1-3): ");
        String catChoice = sc.nextLine().trim();

        String category;
        if (catChoice.equals("1")) category = "Standard";
        else if (catChoice.equals("2")) category = "Deluxe";
        else if (catChoice.equals("3")) category = "Suite";
        else { System.out.println("Invalid choice."); return; }

        // show available rooms in that category
        manager.showAvailableRooms(category);

        System.out.print("Enter room number to book: ");
        int roomNum;
        try {
            roomNum = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid room number.");
            return;
        }

        Room room = manager.findRoom(roomNum);
        if (room == null || !room.isAvailable || !room.category.equalsIgnoreCase(category)) {
            System.out.println("Room not available or invalid.");
            return;
        }

        System.out.print("Check-in date (dd/mm/yyyy): ");
        String checkIn = sc.nextLine().trim();
        System.out.print("Check-out date (dd/mm/yyyy): ");
        String checkOut = sc.nextLine().trim();

        int nights = manager.calculateNights(checkIn, checkOut);
        if (nights <= 0) {
            System.out.println("Invalid dates. Check-out must be after check-in.");
            return;
        }

        double total = nights * room.pricePerNight;

        // create reservation
        Reservation res = new Reservation(manager.nextReservationId++, name, phone, email,
            roomNum, category, checkIn, checkOut, nights, total);

        // payment
        System.out.println("\nBooking Summary:");
        System.out.println("  Room " + roomNum + " (" + category + ") x " + nights + " nights = Rs." + (int)total);

        System.out.println("\nPayment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. UPI");
        System.out.println("4. Cash");
        System.out.print("Choose (1-4): ");
        String payChoice = sc.nextLine().trim();

        String payMethod;
        if (payChoice.equals("1")) payMethod = "Credit Card";
        else if (payChoice.equals("2")) payMethod = "Debit Card";
        else if (payChoice.equals("3")) payMethod = "UPI";
        else if (payChoice.equals("4")) payMethod = "Cash";
        else { payMethod = "Cash"; } // default to cash

        // simulate payment processing
        System.out.println("\nProcessing payment...");
        try { Thread.sleep(1000); } catch (Exception e) {}

        // 95% success rate
        boolean success = (Math.random() < 0.95);

        if (success) {
            res.paymentMethod = payMethod;
            res.isPaid = true;
            room.isAvailable = false;
            manager.reservations.add(res);
            manager.saveRooms();
            manager.saveReservations();

            System.out.println("\nPayment Successful!");
            System.out.println("\n--- Booking Confirmed ---");
            res.display();
            System.out.println("  >> Your Reservation ID: " + res.reservationId);
            System.out.println("  >> Please save this ID for future reference.\n");
        } else {
            // payment failed, still save the reservation but unpaid
            room.isAvailable = false;
            manager.reservations.add(res);
            manager.saveRooms();
            manager.saveReservations();
            System.out.println("\nPayment Failed! Reservation saved but unpaid.");
            System.out.println("Please visit the front desk to complete payment.");
            System.out.println("Your Reservation ID: " + res.reservationId);
        }
    }

    // cancel a reservation
    static void cancelReservation() {
        System.out.print("\nEnter Reservation ID to cancel: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid ID.");
            return;
        }

        Reservation res = manager.findReservation(id);
        if (res == null) {
            System.out.println("Reservation not found.");
            return;
        }
        if (res.isCancelled) {
            System.out.println("This reservation is already cancelled.");
            return;
        }

        System.out.println("\nReservation Details:");
        res.display();

        System.out.print("Are you sure you want to cancel? (yes/no): ");
        String confirm = sc.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            res.isCancelled = true;
            // free up the room
            Room room = manager.findRoom(res.roomNumber);
            if (room != null) room.isAvailable = true;
            manager.saveRooms();
            manager.saveReservations();
            System.out.println("Reservation " + id + " cancelled. Room " + res.roomNumber + " is now available.");
        } else {
            System.out.println("Cancellation aborted.");
        }
    }

    // view a single booking
    static void viewBooking() {
        System.out.print("\nEnter Reservation ID: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid ID.");
            return;
        }

        Reservation res = manager.findReservation(id);
        if (res == null) {
            System.out.println("Reservation not found.");
            return;
        }
        res.display();
    }

    // show all bookings
    static void viewAllBookings() {
        if (manager.reservations.isEmpty()) {
            System.out.println("\nNo bookings found.");
            return;
        }

        System.out.println("\n--- All Bookings ---");
        for (Reservation r : manager.reservations) {
            r.display();
        }
        System.out.println("Total bookings: " + manager.reservations.size());
    }
}
