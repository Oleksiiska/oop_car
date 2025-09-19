package main;

import main.car.Car;
import main.constants.AppConstants;
import main.simulation.TripSimulator;

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Camry", 2020);
        myCar.setMileage(10000.0f);
        myCar.setFuelLevel(50.0f);

        System.out.println(AppConstants.DOUBLE_SEPARATOR);
        myCar.getInfo();

        TripSimulator simulator = new TripSimulator(myCar);

        System.out.println("Спроба поїздки на 150 км:");
        simulator.simulateTrip(150.0f, 1);

        System.out.println("Поїздки до поломки шини або нестачі палива:");
        simulator.simulateTrip(100.0f, 10);

        System.out.println(AppConstants.DOUBLE_SEPARATOR);

        System.out.println("Фінальна поїздка:");
        simulator.simulateTrip(100.0f, 1);

        myCar.getInfo();
        System.out.println(AppConstants.DOUBLE_SEPARATOR);
    }
}

