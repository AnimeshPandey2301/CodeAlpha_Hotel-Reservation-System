import java.io.*;
import java.util.ArrayList;

// handles all the file reading/writing and hotel operations
public class HotelManager {
    ArrayList<Room> rooms;
    ArrayList<Reservation> reservations;
    int nextReservationId;

    HotelManager() {
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
        nextReservationId = 1001;
        loadRooms();
        loadReservations();
    }

    // setup rooms if file doesnt exist
    void loadRooms() {
        File file = new File("data/rooms.txt");
        if (!file.exists()) {
            initRooms();
            return;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    Room r = new Room(
                        Integer.parseInt(parts[0].trim()),
                        parts[1].trim(),
                        Double.parseDouble(parts[2].trim())
                    );
                    r.isAvailable = Boolean.parseBoolean(parts[3].trim());
                    rooms.add(r);
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error loading rooms: " + e.getMessage());
            initRooms();
        }
    }

    // create default rooms
    void initRooms() {
        rooms.clear();
        // 5 standard rooms
        for (int i = 101; i <= 105; i++)
            rooms.add(new Room(i, "Standard", 2000));
        // 5 deluxe rooms
        for (int i = 201; i <= 205; i++)
            rooms.add(new Room(i, "Deluxe", 4500));
        // 5 suites
        for (int i = 301; i <= 305; i++)
            rooms.add(new Room(i, "Suite", 8000));
        saveRooms();
    }

    void saveRooms() {
        try {
            new File("data").mkdirs();
            PrintWriter pw = new PrintWriter(new FileWriter("data/rooms.txt"));
            for (Room r : rooms) {
                pw.println(r.roomNumber + "," + r.category + "," + r.pricePerNight + "," + r.isAvailable);
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving rooms: " + e.getMessage());
        }
    }

    void loadReservations() {
        File file = new File("data/reservations.txt");
        if (!file.exists()) return;

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length >= 13) {
                    Reservation res = new Reservation(
                        Integer.parseInt(p[0].trim()),
                        p[1].trim(), p[2].trim(), p[3].trim(),
                        Integer.parseInt(p[4].trim()),
                        p[5].trim(), p[6].trim(), p[7].trim(),
                        Integer.parseInt(p[8].trim()),
                        Double.parseDouble(p[9].trim())
                    );
                    res.paymentMethod = p[10].trim();
                    res.isPaid = Boolean.parseBoolean(p[11].trim());
                    res.isCancelled = Boolean.parseBoolean(p[12].trim());
                    reservations.add(res);

                    // update next id counter
                    if (res.reservationId >= nextReservationId)
                        nextReservationId = res.reservationId + 1;
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error loading reservations: " + e.getMessage());
        }
    }

    void saveReservations() {
        try {
            new File("data").mkdirs();
            PrintWriter pw = new PrintWriter(new FileWriter("data/reservations.txt"));
            for (Reservation r : reservations) {
                pw.println(r.reservationId + "," + r.guestName + "," + r.phone + ","
                    + r.email + "," + r.roomNumber + "," + r.roomCategory + ","
                    + r.checkInDate + "," + r.checkOutDate + "," + r.nights + ","
                    + r.totalAmount + "," + r.paymentMethod + "," + r.isPaid + ","
                    + r.isCancelled);
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving reservations: " + e.getMessage());
        }
    }

    // find a room by number
    Room findRoom(int roomNumber) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNumber) return r;
        }
        return null;
    }

    // find reservation by id
    Reservation findReservation(int id) {
        for (Reservation r : reservations) {
            if (r.reservationId == id) return r;
        }
        return null;
    }

    // show available rooms, optionally filtered by category
    void showAvailableRooms(String category) {
        System.out.println("\n  Available Rooms:");
        System.out.println("  ---------------------------------------------------");
        boolean found = false;
        for (Room r : rooms) {
            if (r.isAvailable) {
                if (category.isEmpty() || r.category.equalsIgnoreCase(category)) {
                    r.display();
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("  No available rooms found.");
        }
        System.out.println("  ---------------------------------------------------");
    }

    // calculate number of nights between two dates (simple format: dd/mm/yyyy)
    int calculateNights(String checkIn, String checkOut) {
        try {
            String[] in = checkIn.split("/");
            String[] out = checkOut.split("/");
            int d1 = Integer.parseInt(in[0]);
            int m1 = Integer.parseInt(in[1]);
            int y1 = Integer.parseInt(in[2]);
            int d2 = Integer.parseInt(out[0]);
            int m2 = Integer.parseInt(out[1]);
            int y2 = Integer.parseInt(out[2]);

            // simple approximation using java date
            java.time.LocalDate date1 = java.time.LocalDate.of(y1, m1, d1);
            java.time.LocalDate date2 = java.time.LocalDate.of(y2, m2, d2);
            int nights = (int) java.time.temporal.ChronoUnit.DAYS.between(date1, date2);
            return nights > 0 ? nights : -1;
        } catch (Exception e) {
            return -1;
        }
    }
}
