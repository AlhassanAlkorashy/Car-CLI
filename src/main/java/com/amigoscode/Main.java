package com.amigoscode;

import com.amigoscode.booking.BookingStatus;
import com.amigoscode.booking.CarBooking;
import com.amigoscode.booking.CarBookingServices;
import com.amigoscode.car.Car;
import com.amigoscode.car.CarServices;
import com.amigoscode.user.User;
import com.amigoscode.user.UserServices;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static CarBookingServices carBookingServices = new CarBookingServices();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   CAR RENTAL BOOKING SYSTEM (CLI)");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: bookCar(); break;
                case 2: deleteBooking(); break;
                case 3: viewUserBookings(); break;
                case 4: viewAllBookings(); break;
                case 5: viewAvailableCars(); break;
                case 6: viewAvailableElectricCars(); break;
                case 7: viewAllUsers(); break;
                case 8:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-8.");
            }
        }
        scanner.close();
    }


    private static void printMenu() {
        System.out.println("\n");
        System.out.println("┌──────────────────────────────────┐");
        System.out.println("│  1 - Book Car                    │");
        System.out.println("│  2 - Delete Booking              │");
        System.out.println("│  3 - View All User Booked Cars   │");
        System.out.println("│  4 - View All Bookings           │");
        System.out.println("│  5 - View Available Cars         │");
        System.out.println("│  6 - View Available Electric Cars│");
        System.out.println("│  7 - View All Users              │");
        System.out.println("│  8 - Exit                        │");
        System.out.println("└──────────────────────────────────┘");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static LocalDateTime readDateTime(String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return LocalDateTime.parse(input, DATE_FORMAT);
            } catch (Exception e) {
                System.out.print("Invalid format. Use: yyyy-MM-dd HH:mm  →  ");
            }
        }
    }

    private static UUID readUUID(String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return UUID.fromString(input);
            } catch (Exception exception) {
                System.out.print("Invalid UUID. Try again: ");
            }
        }
    }

    private static void printCar(Car car) {
        System.out.printf("  [%s] %-10s %-8s  Reg: %-8s  $%-8s/day  %s%n",
                car.getCarID(),
                car.getCarBrand(),
                car.getModel(),
                car.getRegistrationNumber(),
                car.getDailyRentPrice(),
                car.isElectric() ? "ELECTRIC" : "Petrol");
    }

    private static void printBooking(CarBooking carBooking) {
        System.out.printf("  [%s]%n", carBooking.getBookingID());
        System.out.printf("    User:   %s%n", carBooking.getUser().getFullName());
        System.out.printf("    Car:    %s %s (%s)%n", carBooking.getCar().getCarBrand(), carBooking.getCar().getModel(), carBooking.getCar().getRegistrationNumber());
        System.out.printf("    Start:  %s%n", carBooking.getStartDateTime());
        System.out.printf("    End:    %s%n", carBooking.getEndDateTime());
        System.out.printf("    Days:   %d%n", carBooking.getRentDays());
        System.out.printf("    Price:  $%s%n", carBooking.getPrice());
        System.out.printf("    Status: %s%n", carBooking.getBookingStatus());
        System.out.println();
    }


    private static void bookCar() {
        System.out.println("\n--- BOOK A CAR ---");

        User[] users = UserServices.getAllUsers();
        System.out.println("Available users:");
        for (User u : users) {
            System.out.printf("  %s  %s (age %d)%n", u.getUserID(), u.getFullName(), u.getAge());
        }

        Car[] availableCars = carBookingServices.getAvailableCars();
        System.out.println("\nAvailable cars:");
        for (Car car : availableCars) {
            printCar(car);
        }
        if (availableCars.length == 0) {
            System.out.println("No Cars Available.");
            return;
        }

        UUID userID = readUUID("Enter User ID: ");
        String registrationNumber = readLine("Enter Car Registration Number: ");
        LocalDateTime start = readDateTime("Enter Start Date/Time (yyyy-MM-dd HH:mm): ");
        LocalDateTime end   = readDateTime("Enter End Date/Time   (yyyy-MM-dd HH:mm): ");

        try {
            CarBooking booking = carBookingServices.bookCar(userID, registrationNumber, start, end);
            System.out.println("\nBooking confirmed!");
            printBooking(booking);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }


    private static void deleteBooking() {
        System.out.println("\n--- DELETE BOOKING ---");

        CarBooking[] all = carBookingServices.getAllBookings();
        if (all.length == 0) {
            System.out.println("No bookings exist.");
            return;
        }

        System.out.println("Existing bookings:");
        for (CarBooking b : all) {
            System.out.printf("  %s  –  %s  [%s]%n", b.getBookingID(), b.getCar().getModel(), b.getBookingStatus());
        }

        UUID bookingID = readUUID("Enter Booking ID to DELETE: ");
        try {
            carBookingServices.deleteBooking(bookingID);
            System.out.println("Booking deleted.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static void viewUserBookings() {
        System.out.println("\n--- USER BOOKED CARS ---");

        User[] users = UserServices.getAllUsers();
        for (User u : users) {
            System.out.printf("  %s  %s%n", u.getUserID(), u.getFullName());
        }

        UUID userID = readUUID("Enter User ID: ");
        CarBooking[] bookings = carBookingServices.getUserBookings(userID);

        if (bookings.length == 0) {
            System.out.println("No bookings found for this user.");
            return;
        }

        System.out.println("\nBookings for this user:");
        for (CarBooking b : bookings) {
            printBooking(b);
        }
    }


    private static void viewAllBookings() {
        System.out.println("\n--- ALL BOOKINGS ---");

        CarBooking[] all = carBookingServices.getAllBookings();
        if (all.length == 0) {
            System.out.println("No bookings yet.");
            return;
        }

        for (CarBooking b : all) {
            printBooking(b);
        }
    }


    private static void viewAvailableCars() {
        System.out.println("\n--- AVAILABLE CARS ---");

        Car[] available = carBookingServices.getAvailableCars();
        if (available.length == 0) {
            System.out.println("No cars available at this time.");
            return;
        }

        for (Car c : available) {
            printCar(c);
        }
    }


    private static void viewAvailableElectricCars() {
        System.out.println("\n--- AVAILABLE ELECTRIC CARS ---");

        Car[] availableEVs = carBookingServices.getAvailableElectricCars();
        if (availableEVs.length == 0) {
            System.out.println("No electric cars available at this time.");
            return;
        }

        for (Car c : availableEVs) {
            printCar(c);
        }
    }


    private static void viewAllUsers() {
        System.out.println("\n--- ALL USERS ---");

        User[] users = UserServices.getAllUsers();
        for (User user : users) {
            System.out.printf("  %s  %s  (age %d)%n", user.getUserID(), user.getFullName(), user.getAge());
        }
    }
}
