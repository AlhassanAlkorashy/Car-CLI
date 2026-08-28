package com.amigoscode.car;

import java.math.BigDecimal;
import java.util.UUID;

public class CarDAO {

    private static final Car[] ALL_CARS = {
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000001"), "A10123", new BigDecimal("120.00"), Brand.PROTON,   "Persona", 2025, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000002"), "B20456", new BigDecimal("500.00"), Brand.BMW,      "iX",      2025, true),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000003"), "M30789", new BigDecimal("450.00"), Brand.MERCEDES, "S500",    2025, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000004"), "T40321", new BigDecimal("150.00"), Brand.TOYOTA,   "Rav4",    2026, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000005"), "N50654", new BigDecimal("135.00"), Brand.NISSAN,   "Maxima",  2024, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000006"), "H60987", new BigDecimal("160.00"), Brand.HONDA,    "Accord",  2024, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000007"), "Y70123", new BigDecimal("350.00"), Brand.HYUNDAI,  "Azera",   2025, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000008"), "K80456", new BigDecimal("140.00"), Brand.KIA,      "Sportage",2025, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000009"), "V90789", new BigDecimal("200.00"), Brand.VOLVO,    "S60",     2024, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000010"), "F01321", new BigDecimal("140.00"), Brand.FIAT,     "Tipo",    2025, false),
            new Car(UUID.fromString("10010001-0000-0000-0000-000000000011"), "S12654", new BigDecimal("175.00"), Brand.SEAT,     "Leon",    2026, false)
    };

    public Car[] getAllCars() {
        return ALL_CARS;
    }

    public Car getCarByRegistrationNumber(String registrationNumber) {
        for (Car car : ALL_CARS) {
            if (car.getRegistrationNumber().equalsIgnoreCase(registrationNumber)) {
                return car;
            }
        }
        return null;
    }

    public Car getCarByID(UUID carID) {
        for (Car car : ALL_CARS) {
            if (car.getCarID().equals(carID)) {
                return car;
            }
        }
        return null;
    }

    public Car[] getAllEVs() {

        int evCount = 0;
        for (Car car : ALL_CARS) {
            if (car.isElectric()) evCount++;
        }

        Car[] allEVs = new Car[evCount];
        int index = 0;
        for (Car car : ALL_CARS) {
            if (car.isElectric()) allEVs[index++] = car;
        }
        return allEVs;
    }
}
