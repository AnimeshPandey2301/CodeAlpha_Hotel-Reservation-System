# Hotel Reservation System

A Java-based command-line application for managing hotel room reservations.

## Features

- **Search Available Rooms**: Filter rooms by category (Standard, Deluxe, Suite)
- **Make Reservations**: Book rooms with guest details
- **Cancel Reservations**: Remove existing reservations
- **View Booking Details**: Check specific reservation information
- **View All Bookings**: See all active reservations

## Room Categories

- **Standard**: Rs.2000/night
- **Deluxe**: Rs.4500/night
- **Suite**: Rs.8000/night

## Project Structure

```
src/
├── HotelReservationApp.java    # Main application with user interface
├── HotelManager.java            # Business logic for reservations
├── Room.java                    # Room model class
└── Reservation.java             # Reservation model class
```

## How to Run

### Compile
```bash
javac src/*.java -d out/
```

### Run
```bash
java -cp out HotelReservationApp
```

## Usage

1. Launch the application
2. Choose from the main menu options
3. Follow the prompts to search, book, or manage reservations
4. Exit when done

## Technologies Used

- Java (Console Application)
- Object-Oriented Programming
- Java Collections (ArrayList, HashMap)

## Author

Created as part of CodeAlpha internship program

---

For more information, please visit [CodeAlpha](https://www.codealpha.tech)
