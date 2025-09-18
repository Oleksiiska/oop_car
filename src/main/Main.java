package main;

import main.car.Car;

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Camry", 2020);
        myCar.setMileage(10000.0f);
        myCar.setFuelLevel(50.0f);

        System.out.println("----------");
        System.out.println("Початкова інформація про автомобіль:");
        myCar.getInfo();
        System.out.println("----------");

        try {
            System.out.println("Спроба поїздки на 150 км:");
            myCar.drive(150.0f);
            System.out.println("----------");
            myCar.getInfo();
            System.out.println("----------");

            System.out.println("Поїздки до поломки шини або нестачі палива:");
            int attempts = 0;
            while (attempts < 10) {
                try {
                    myCar.drive(100.0f);
                    System.out.println("Поїздка " + (attempts + 1) + " успішна.");
                } catch (IllegalStateException e) {
                    System.out.println("Помилка: " + e.getMessage());
                    if (e.getMessage().contains("Недостатньо палива")) {
                        myCar.refuel(30.0f);
                    } else if (e.getMessage().contains("шина")) {
                        String message = e.getMessage();
                        int tireIndex = Integer.parseInt(message.replaceAll("[^0-9]", "")) - 1;
                        myCar.repairTire(tireIndex);
                    }
                    System.out.println("----------");
                    myCar.getInfo();
                    System.out.println("----------");
                }
                attempts++;
            }
            System.out.println("----------");

            System.out.println("Поїздка після всіх спроб:");
            myCar.drive(100.0f);
            myCar.getInfo();
            System.out.println("----------");

        } catch (IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
            if (e.getMessage().contains("Недостатньо палива")) {
                myCar.refuel(30.0f);
                System.out.println("----------");
                myCar.getInfo();
                System.out.println("----------");
            }
            System.out.println("----------");
        }
    }
}
