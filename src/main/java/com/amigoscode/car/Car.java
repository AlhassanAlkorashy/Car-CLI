package com.amigoscode.car;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class Car {
    private UUID carID;
    private String model;
    private int productionYear;
    private Brand carBrand;
    private String registrationNumber;
    private BigDecimal dailyRentPrice;
    private boolean isElectric;

    public Car(UUID carID, String registrationNumber, BigDecimal dailyRentPrice,
               Brand carBrand, String model, int productionYear, boolean isElectric) {
        this.carID = carID;
        this.registrationNumber = registrationNumber;
        this.dailyRentPrice = dailyRentPrice;
        this.carBrand = carBrand;
        this.model = model;
        this.productionYear = productionYear;
        this.isElectric = isElectric;
    }

    public UUID getCarID() {
        return carID;
    }

    public void setCarID(UUID carID) {
        this.carID = carID;
    }

    public Brand getCarBrand() {
        return carBrand;
    }

    public void setCarBrand(Brand carBrand) {
        this.carBrand = carBrand;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public BigDecimal getDailyRentPrice() {
        return dailyRentPrice;
    }

    public void setDailyRentPrice(BigDecimal dailyRentPrice) {
        this.dailyRentPrice = dailyRentPrice;
    }

    public boolean isElectric() {
        return isElectric;
    }

    public void setElectric(boolean electric) {
        this.isElectric = electric;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(int productionYear) {
        this.productionYear = productionYear;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }


    @Override
    public String toString() {
        return "Car{" +
                "carID=" + carID +
                ", model='" + model + '\'' +
                ", productionYear=" + productionYear +
                ", brand=" + carBrand +
                ", regNo='" + registrationNumber + '\'' +
                ", dailyPrice=" + dailyRentPrice +
                ", electric=" + isElectric +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Car car = (Car) object;
        return Objects.equals(carID, car.carID)
                && productionYear == car.productionYear
                && isElectric == car.isElectric
                && Objects.equals(model, car.model)
                && carBrand == car.carBrand
                && Objects.equals(registrationNumber, car.registrationNumber)
                && Objects.equals(dailyRentPrice, car.dailyRentPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(carID, model, productionYear, carBrand, registrationNumber, dailyRentPrice, isElectric);
    }
}
