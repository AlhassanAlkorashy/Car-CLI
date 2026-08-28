package com.amigoscode.booking;

import com.amigoscode.car.Car;
import com.amigoscode.car.CarServices;
import com.amigoscode.user.User;
import com.amigoscode.user.UserServices;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class CarBookingServices {

    private static final CarBookingDAO carBookingDAO = new CarBookingDAO();

    public static CarBooking bookCar(UUID userID, String carRegistrationNumber,
                                     LocalDateTime startDateTime, LocalDateTime endDateTime) {

        User user = UserServices.getUserByID(userID);
        if (user == null) {
            throw new IllegalArgumentException("No user found with ID: " + userID);
        }

        Car car = CarServices.getCarByRegistrationNumber(carRegistrationNumber);
        if (car == null) {
            throw new IllegalArgumentException("No car found with registration: " + carRegistrationNumber);
        }

        LocalDateTime now = LocalDateTime.now();
        if (startDateTime.isBefore(now)) {
            throw new IllegalArgumentException("Start date/time cannot be in the past.");
        }
        if (endDateTime.isBefore(startDateTime)) {
            throw new IllegalArgumentException("End date/time must be after start date/time.");
        }

        if (carBookingDAO.isCarCurrentlyBooked(car)) {
            throw new IllegalStateException("This car is already booked and unavailable.");
        }

        // 5. Calculate rent days (minimum 1)
        long days = ChronoUnit.DAYS.between(startDateTime, endDateTime);
        if (days < 1) {
            days = 1;
        }

        BigDecimal price = car.getDailyRentPrice()
                .multiply(BigDecimal.valueOf(days))
                .setScale(2, RoundingMode.HALF_UP);

        UUID bookingID = UUID.randomUUID();

        CarBooking carBooking = new CarBooking(
                bookingID,
                user,
                car,
                startDateTime,
                endDateTime,
                (int) days,
                price,
                BookingStatus.ACTIVE,
                LocalDateTime.now()
        );

        carBookingDAO.addBooking(carBooking);

        return carBooking;
    }

    public static void deleteBooking(UUID bookingID) {
        CarBooking existing = carBookingDAO.getBookingByID(bookingID);
        if (existing == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingID);
        }
        carBookingDAO.deleteBooking(bookingID);
    }

    public static boolean cancelBooking(UUID bookingID) {
        CarBooking existing = carBookingDAO.getBookingByID(bookingID);
        if (existing == null) {
            return false;
        }
        return carBookingDAO.cancelBooking(bookingID);
    }

    public static CarBooking[] getAllBookings() {
        return carBookingDAO.getAllBookings();
    }

    public static CarBooking[] getUserBookings(UUID userID) {
        return carBookingDAO.getBookingByUser(userID);
    }

    public static CarBooking[] getActiveBookings() {
        CarBooking[] all = carBookingDAO.getAllBookings();
        int count = 0;
        for (CarBooking b : all) {
            if (b.getBookingStatus() == BookingStatus.ACTIVE) count++;
        }
        CarBooking[] active = new CarBooking[count];
        int idx = 0;
        for (CarBooking b : all) {
            if (b.getBookingStatus() == BookingStatus.ACTIVE) active[idx++] = b;
        }
        return active;
    }

    public static Car[] getAvailableCars() {
        Car[] allCars = CarServices.getAllCars();
        int count = 0;
        for (Car car : allCars) {
            if (!carBookingDAO.isCarCurrentlyBooked(car)) count++;
        }
        Car[] available = new Car[count];
        int idx = 0;
        for (Car car : allCars) {
            if (!carBookingDAO.isCarCurrentlyBooked(car)) available[idx++] = car;
        }
        return available;
    }

    public static Car[] getAvailableElectricCars() {
        Car[] allEVs = CarServices.getAllEVs();
        int count = 0;
        for (Car car : allEVs) {
            if (!carBookingDAO.isCarCurrentlyBooked(car)) count++;
        }
        Car[] available = new Car[count];
        int idx = 0;
        for (Car car : allEVs) {
            if (!carBookingDAO.isCarCurrentlyBooked(car)) available[idx++] = car;
        }
        return available;
    }
}
