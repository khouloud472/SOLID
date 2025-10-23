package com.directi.training.srp.exercise;

import java.util.List;

public class CarPrinter {
    public String getCarsNames(List<Car> cars) {
        StringBuilder sb = new StringBuilder();
        for (Car car : cars) {
            sb.append(car.getBrand()).append(" ").append(car.getModel()).append(", ");
        }
        if (sb.length() > 0) sb.setLength(sb.length() - 2); 
        return sb.toString();
    }
}
