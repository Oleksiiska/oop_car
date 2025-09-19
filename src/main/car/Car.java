package main.car;

import main.constants.AppConstants;

public class Car {

    public final String brand;
    public final String model;
    public final int year;

    private float mileage;
    private float fuelLevel;
    private final Tire[] tires;

    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;

        this.tires = new Tire[4];
        for (int i = 0; i < 4; i++) {
            tires[i] = new Tire();
        }
    }

    public void setMileage(float mileage) {
        this.mileage = mileage;
    }

    public void setFuelLevel(float fuelLevel) {
        if ((fuelLevel < AppConstants.DEFAULT_MIN_FUEL_LEVEL) || (fuelLevel > AppConstants.DEFAULT_MAX_FUEL_LEVEL)) {
            throw new IllegalArgumentException("Рівень палива не може бути менше за 0 та більше за 100!");
        }
        this.fuelLevel = fuelLevel;
    }

    public float getMileage() {
        return mileage;
    }

    public float getFuelLevel() {
        return fuelLevel;
    }

    public void drive(float distance) {
        if (distance / 10 > fuelLevel) {
            throw new IllegalStateException("Недостатньо палива для поїздки на " + distance + " км!");
        }

        for (int i = 0; i < tires.length; i++) {
            if (tires[i].isDamaged()) {
                throw new IllegalStateException("Не можна їхати, шина " + (i + 1) + " пошкоджена!");
            }
        }

        for (int i = 0; i < tires.length; i++) {
            if (tires[i].checkForDamage()) {
                System.out.println("Шина " + (i + 1) + " пошкоджена під час поїздки!");
                return; // Перериваємо поїздку, якщо шина зламалась
            }
        }

        mileage += distance;
        fuelLevel -= distance / 10;
    }

    public void refuel(float fuel) {
        fuelLevel += fuel;
        if (fuelLevel > AppConstants.DEFAULT_MAX_FUEL_LEVEL) {
            fuelLevel = AppConstants.DEFAULT_MAX_FUEL_LEVEL;
        }
    }

    public void repairTire(int tireIndex) {
        if (tireIndex < 0 || tireIndex >= tires.length) {
            throw new IllegalArgumentException("Невірний індекс шини! Має бути від 0 до 3.");
        }
        tires[tireIndex].repair();
        System.out.println("Шина " + (tireIndex + 1) + " відремонтована.");
    }

    public void getInfo() {
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("Iнформація про автомобіль:");

        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Mileage: " + mileage);
        System.out.println("Fuel Level: " + fuelLevel);

        for (int i = 0; i < tires.length; i++) {
            System.out.println("Шина " + (i + 1) + ": " + (tires[i].isDamaged() ? "Пошкоджена" : "Ціла"));
        }

        System.out.println(AppConstants.SEPARATOR);
    }

}
