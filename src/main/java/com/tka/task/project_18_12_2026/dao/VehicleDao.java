package com.tka.task.project_18_12_2026.dao;

import java.util.List;

import com.tka.task.project_18_12_2026.pojo.Vehicle;

public interface VehicleDao {

    public void addVehicle(Vehicle vehicle);

    public List<Vehicle> getAllVehicleData();

    public List<Vehicle> searchVehicleById(int id);

    public List<Vehicle> searchVehicleByType(String type);

    public void updateVehicle(Vehicle vehicle);

    public void deleteVehicle(int id);
    
    public void startMenu();
}