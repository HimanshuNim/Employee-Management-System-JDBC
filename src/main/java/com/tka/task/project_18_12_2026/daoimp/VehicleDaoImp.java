package com.tka.task.project_18_12_2026.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tka.task.project_18_12_2026.dao.VehicleDao;
import com.tka.task.project_18_12_2026.pojo.Bike;
import com.tka.task.project_18_12_2026.pojo.Car;
import com.tka.task.project_18_12_2026.pojo.Vehicle;
import com.tka.task.project_18_12_2026.utility.DBConnection;

public class VehicleDaoImp implements VehicleDao {

    Scanner sc = new Scanner(System.in);
    private String getStringInput(String message) {
        System.out.print(message);
        return sc.nextLine();
    }
    

    // ADD VEHICLE
    @Override
    public void addVehicle(Vehicle vehicle) {

        String query = "INSERT INTO vehicle "
                + "(vehicle_type, brand, model, price, fuel_type, "
                + "seating_capacity, engine_cc) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            String type = vehicle instanceof Car ? "Car" : "Bike";

            ps.setString(1, type);
            ps.setString(2, vehicle.getBrand());
            ps.setString(3, vehicle.getModel());
            ps.setDouble(4, vehicle.getPrice());
            ps.setString(5, vehicle.getFuelType());

            if (vehicle instanceof Car) {
                Car car = (Car) vehicle;
                ps.setInt(6, car.getSeatingCapacity());
                ps.setNull(7, java.sql.Types.INTEGER);
            } else {
                Bike bike = (Bike) vehicle;
                ps.setNull(6, java.sql.Types.INTEGER);
                ps.setInt(7, bike.getEngineCC());
            }

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Vehicle added successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // GET ALL VEHICLES
    @Override
    public List<Vehicle> getAllVehicleData() {

        List<Vehicle> vehicleList = new ArrayList<>();

        String query = "SELECT * FROM vehicle";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Vehicle vehicle = createVehicleObject(rs);
                vehicleList.add(vehicle);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicleList;
    }

    // SEARCH VEHICLE BY ID
    @Override
    public List<Vehicle> searchVehicleById(int id) {

        List<Vehicle> vehicleList = new ArrayList<>();

        String query = "SELECT * FROM vehicle WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Vehicle vehicle = createVehicleObject(rs);
                    vehicleList.add(vehicle);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicleList;
    }

    // SEARCH VEHICLE BY TYPE
    @Override
    public List<Vehicle> searchVehicleByType(String type) {

        List<Vehicle> vehicleList = new ArrayList<>();

        String query = "SELECT * FROM vehicle WHERE vehicle_type = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, type);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Vehicle vehicle = createVehicleObject(rs);
                    vehicleList.add(vehicle);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicleList;
    }

    // UPDATE VEHICLE
    @Override
    public void updateVehicle(Vehicle vehicle) {

        String query = "UPDATE vehicle SET brand=?, model=?, price=?, "
                + "fuel_type=?, seating_capacity=?, engine_cc=? "
                + "WHERE id=?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, vehicle.getBrand());
            ps.setString(2, vehicle.getModel());
            ps.setDouble(3, vehicle.getPrice());
            ps.setString(4, vehicle.getFuelType());

            if (vehicle instanceof Car) {
                Car car = (Car) vehicle;
                ps.setInt(5, car.getSeatingCapacity());
                ps.setNull(6, java.sql.Types.INTEGER);
            } else {
                Bike bike = (Bike) vehicle;
                ps.setNull(5, java.sql.Types.INTEGER);
                ps.setInt(6, bike.getEngineCC());
            }

            ps.setInt(7, vehicle.getId());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Vehicle updated successfully.");
            } else {
                System.out.println("Vehicle ID not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE VEHICLE
    @Override
    public void deleteVehicle(int id) {

        String query = "DELETE FROM vehicle WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Vehicle deleted successfully.");
            } else {
                System.out.println("Vehicle ID not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CREATE CAR OR BIKE OBJECT FROM RESULTSET
    private Vehicle createVehicleObject(ResultSet rs) throws SQLException {

        String type = rs.getString("vehicle_type");

        if ("Car".equalsIgnoreCase(type)) {

            Car car = new Car();
            car.setId(rs.getInt("id"));
            car.setBrand(rs.getString("brand"));
            car.setModel(rs.getString("model"));
            car.setPrice(rs.getDouble("price"));
            car.setFuelType(rs.getString("fuel_type"));
            car.setSeatingCapacity(rs.getInt("seating_capacity"));

            return car;

        } else {

            Bike bike = new Bike();
            bike.setId(rs.getInt("id"));
            bike.setBrand(rs.getString("brand"));
            bike.setModel(rs.getString("model"));
            bike.setPrice(rs.getDouble("price"));
            bike.setFuelType(rs.getString("fuel_type"));
            bike.setEngineCC(rs.getInt("engine_cc"));

            return bike;
        }
    }

    // DISPLAY VEHICLE LIST
    public void showVehicle(List<Vehicle> vehicleList) {

        if (vehicleList.isEmpty()) {
            System.out.println("No vehicle records found.");
            return;
        }

        for (Vehicle vehicle : vehicleList) {
            vehicle.vehicleDetails();
            System.out.println("-----------------------------");
        }
    }

    // MENU-DRIVEN APPLICATION
    public void startMenu() {

        while (true) {

            System.out.println("\n===== VEHICLE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Car");
            System.out.println("2. Add Bike");
            System.out.println("3. Show All Vehicles");
            System.out.println("4. Search Vehicle By ID");
            System.out.println("5. Search Vehicle By Type");
            System.out.println("6. Update Vehicle");
            System.out.println("7. Delete Vehicle");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:
                addCar();
                break;

            case 2:
                addBike();
                break;

            case 3:
                showVehicle(getAllVehicleData());
                break;

            case 4:
                System.out.print("Enter Vehicle ID: ");
                int searchId = sc.nextInt();
                showVehicle(searchVehicleById(searchId));
                break;

            case 5:
                System.out.print("Enter Vehicle Type (Car/Bike): ");
                String type = sc.next();
                showVehicle(searchVehicleByType(type));
                break;

            case 6:
                updateVehicleDetails();
                break;

            case 7:
                System.out.print("Enter Vehicle ID: ");
                int deleteId = sc.nextInt();
                deleteVehicle(deleteId);
                break;

            case 8:
                System.out.println("Thank you!");
                return;

            default:
                System.out.println("Invalid choice.");
            }
        }
    }

    // ADD CAR
    private void addCar() {

        String brand = getStringInput("Enter Brand: ");

        String model = getStringInput("Enter Model: ");

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        String fuel = getStringInput("Enter Fuel Type: ");

        System.out.print("Enter Seating Capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();

        Car car = new Car(0, brand, model, price, fuel, capacity);

        addVehicle(car);
    }

    // ADD BIKE
    private void addBike() {

        String brand = getStringInput("Enter Brand: ");

        String model = getStringInput("Enter Model: ");

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        String fuel = getStringInput("Enter Fuel Type: ");

        System.out.print("Enter Engine CC: ");
        int cc = sc.nextInt();
        sc.nextLine();

        Bike bike = new Bike(0, brand, model, price, fuel, cc);

        addVehicle(bike);
    }

    // UPDATE VEHICLE DETAILS
    private void updateVehicleDetails() {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        List<Vehicle> list = searchVehicleById(id);

        if (list.isEmpty()) {
            System.out.println("Vehicle ID not found.");
            return;
        }

        Vehicle oldVehicle = list.get(0);

        String brand = getStringInput("Enter New Brand: ");

        String model = getStringInput("Enter New Model: ");

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        String fuel = getStringInput("Enter New Fuel Type: ");

        if (oldVehicle instanceof Car) {

            System.out.print("Enter New Seating Capacity: ");
            int capacity = sc.nextInt();
            sc.nextLine();

            Car car = new Car(id, brand, model, price, fuel, capacity);

            updateVehicle(car);

        } else {

            System.out.print("Enter New Engine CC: ");
            int cc = sc.nextInt();
            sc.nextLine();

            Bike bike = new Bike(id, brand, model, price, fuel, cc);

            updateVehicle(bike);
        }
    }
}