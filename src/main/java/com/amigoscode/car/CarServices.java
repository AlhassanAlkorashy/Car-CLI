package com.amigoscode.car;

import java.util.UUID;

public class CarServices {

    private static final CarDAO carDAO = new CarDAO();

    public static Car[] getAllCars() {
        return carDAO.getAllCars();
    }

    public static Car getCarByRegistrationNumber(String registrationNumber) {
        return carDAO.getCarByRegistrationNumber(registrationNumber);
    }

    public static Car getCarByID(UUID carID) {
        return carDAO.getCarByID(carID);
    }

    public static Car[] getAllEVs() {
        return carDAO.getAllEVs();
    }
}
