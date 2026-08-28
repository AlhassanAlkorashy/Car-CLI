package com.amigoscode.booking;

import com.amigoscode.car.Car;

import java.util.UUID;

public class CarBookingDAO {

    private static CarBooking[] allCarBookings;
    private static int size;

    public CarBookingDAO() {
        this.allCarBookings = new CarBooking[100];
        this.size = 0;
    }


    public boolean addBooking(CarBooking booking) {
        if (booking == null) return false;

        if (size >= allCarBookings.length) {
            CarBooking[] grown = new CarBooking[allCarBookings.length * 2];
            System.arraycopy(allCarBookings, 0, grown, 0, size);
            allCarBookings = grown;
        }

        allCarBookings[size++] = booking;
        return true;
    }


    public CarBooking[] getAllBookings() {
        CarBooking[] carBookings = new CarBooking[size];
        System.arraycopy(allCarBookings, 0, carBookings, 0, size);
        return carBookings;
    }

    public static CarBooking getBookingByID(UUID bookingID) {
        for (int i = 0; i < size; i++) {
            if (allCarBookings[i].getBookingID().equals(bookingID)) {
                return allCarBookings[i];
            }
        }
        return null;
    }

    public CarBooking[] getBookingByUser(UUID userID) {

        int count = 0;
        for (int i = 0; i < size; i++) {
            if (allCarBookings[i].getUser().getUserID().equals(userID)) {
                count++;
            }
        }

        CarBooking[] carBookings = new CarBooking[count];
        int index = 0;
        for (int i = 0; i < size; i++) {
            if (allCarBookings[i].getUser().getUserID().equals(userID)) {
                carBookings[index++] = allCarBookings[i];
            }
        }
        return carBookings;
    }

    public boolean isCarCurrentlyBooked(Car car) {
        for (int i = 0; i < size; i++) {
            if (allCarBookings[i].getCar().getCarID().equals(car.getCarID())
                    && allCarBookings[i].getBookingStatus() == BookingStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }

    public boolean cancelBooking(UUID bookingID) {
        for (int i = 0; i < size; i++) {
            if (allCarBookings[i].getBookingID().equals(bookingID)) {
                if (allCarBookings[i].getBookingStatus() != BookingStatus.ACTIVE) {
                    return false;
                }
                allCarBookings[i].setBookingStatus(BookingStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }

    public boolean deleteBooking(UUID bookingID) {
        for (int i = 0; i < size; i++) {
            if (allCarBookings[i].getBookingID().equals(bookingID)) {
                System.arraycopy(allCarBookings, i + 1, allCarBookings, i, size - i - 1);
                size--;
                return true;
            }
        }
        return false;
    }
}
