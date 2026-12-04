package com.company;


class Vehicle {

    double calculateRent(int days) {
        return days * 1000;
    }
}

class Car extends Vehicle {

    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + 2000;
    }
}

class LuxuryCar extends Vehicle {

    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + 5000;
    }
}

public class overriding_with_super_and_runtime_polymorphism {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Vehicle(),
                new Car(),
                new LuxuryCar()
        };

        int days = 3;

        for (Vehicle v : vehicles) {
            System.out.println(
                    "Rent: " + v.calculateRent(days)
            );
        }
    }
}

