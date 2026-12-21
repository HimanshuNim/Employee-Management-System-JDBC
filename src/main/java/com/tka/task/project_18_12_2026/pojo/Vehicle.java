package com.tka.task.project_18_12_2026.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Vehicle {

	private int id;
	private String brand;
	private String model;
	private double price;
	private String fuelType;

    public abstract void vehicleDetails();
}
