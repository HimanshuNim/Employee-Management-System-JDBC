package com.tka.task.project_18_12_2026.pojo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Bike extends Vehicle {

    private int engineCC;

    public Bike(int id, String brand, String model,
                double price, String fuelType,
                int engineCC) {

        super(id, brand, model, price, fuelType);
        this.engineCC = engineCC;
    }

    @Override
    public void vehicleDetails() {
        System.out.println("Bike Details: " + this);
    }
}