package com.tka.task.project_18_12_2026.pojo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Car extends Vehicle {

	private int seatingCapacity;

	public Car(int id, String brand, String model,
			double price, String fuelType,
			int seatingCapacity) {

		super(id, brand, model, price, fuelType);
		this.seatingCapacity = seatingCapacity;
	}

	@Override
    public void vehicleDetails() {
        System.out.println("Car Details: " + this);
    }

}
