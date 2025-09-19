package main.simulation;

import main.car.Car;

public record TripSimulator(Car car) {

    public void simulateTrip(float distance, int attempts) {
        for (int i = 0; i < attempts; i++) {
            try {
                car.drive(distance);
                System.out.println("Поїздка " + (i + 1) + " успішна.");
            } catch (IllegalStateException e) {
                handleError(e);
            }
        }
    }

    private void handleError(IllegalStateException e) {
        System.out.println("Помилка: " + e.getMessage());
        if (e.getMessage().contains("Недостатньо палива")) {
            car.refuel(30.0f);
            System.out.println("Машина поповнена на 30 літрів палива");
        } else if (e.getMessage().contains("шина")) {
            int tireIndex = Integer.parseInt(e.getMessage().replaceAll("[^0-9]", "")) - 1;
            car.repairTire(tireIndex);
        }
    }
}


