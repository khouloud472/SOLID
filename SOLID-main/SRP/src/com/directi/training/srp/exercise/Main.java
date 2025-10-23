package com.directi.training.srp.exercise;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CarRepository repo = new CarRepository();
        CarService service = new CarService();
        CarPrinter printer = new CarPrinter();

        List<Car> cars = repo.getAll();
        System.out.println("Cars: " + printer.getCarsNames(cars));

        Car bestCar = service.getBestCar(cars);
        System.out.println("Best car: " + bestCar.getBrand() + " " + bestCar.getModel());
    }
}
