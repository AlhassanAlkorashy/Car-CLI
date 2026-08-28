package com.amigoscode.booking;

import com.amigoscode.car.Car;
import com.amigoscode.user.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class CarBooking {

    private UUID bookingID;
    private User user;
    private Car car;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private int rentDays;
    private BigDecimal price;
    private BookingStatus bookingStatus;
    private LocalDateTime bookedAt;

    public CarBooking(UUID bookingID, User user, Car car,
                      LocalDateTime startDateTime, LocalDateTime endDateTime,
                      int rentDays, BigDecimal price,
                      BookingStatus bookingStatus, LocalDateTime bookedAt) {
        this.bookingID = bookingID;
        this.user = user;
        this.car = car;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.rentDays = rentDays;
        this.price = price;
        this.bookingStatus = bookingStatus;
        this.bookedAt = bookedAt;
    }

    public UUID getBookingID() {
        return bookingID;
    }

    public void setBookingID(UUID bookingID) {
        this.bookingID = bookingID;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public int getRentDays() {
        return rentDays;
    }

    public void setRentDays(int rentDays) {
        this.rentDays = rentDays;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public void setBookedAt(LocalDateTime bookedAt) {
        this.bookedAt = bookedAt;
    }

    @Override
    public String toString() {
        return "CarBooking{" +
                "bookingID=" + bookingID +
                ", user=" + user +
                ", car=" + car +
                ", startDate=" + startDateTime +
                ", endDate=" + endDateTime +
                ", rentDays=" + rentDays +
                ", price=" + price +
                ", bookingStatus=" + bookingStatus +
                ", bookedAt=" + bookedAt +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        CarBooking that = (CarBooking) object;
        return rentDays == that.rentDays && bookingStatus == that.bookingStatus && Objects.equals(bookingID, that.bookingID) && Objects.equals(user, that.user) && Objects.equals(car, that.car) && Objects.equals(startDateTime, that.startDateTime) && Objects.equals(endDateTime, that.endDateTime) && Objects.equals(price, that.price) && Objects.equals(bookedAt, that.bookedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingID, user, car, startDateTime, endDateTime, rentDays, price, bookingStatus, bookedAt);
    }
}
