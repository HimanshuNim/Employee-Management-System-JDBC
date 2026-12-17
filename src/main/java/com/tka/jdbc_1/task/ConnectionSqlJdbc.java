
package com.tka.jdbc_1.task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConnectionSqlJdbc {

    private static String driverClass = "com.mysql.cj.jdbc.Driver";
    private static String databaseUrl = "jdbc:mysql://localhost:3306/";
    private static String databaseName = "class_1345";
    private static String databaseUsername = "root";
    private static String databasePassword = "password";

    private Connection openConnection() throws SQLException {

        try {
            Class.forName(driverClass);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found", e);
        }

        return DriverManager.getConnection(
                databaseUrl + databaseName,
                databaseUsername,
                databasePassword
        );
    }

    // CREATE - Add Employee

    public void addEmployee(Employees employee) {

        String query = "INSERT INTO employees "
                + "(name, age, gender, salary, department, designation) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = openConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setString(1, employee.getName());
            preparedStatement.setInt(2, employee.getAge());
            preparedStatement.setString(3, employee.getGender());
            preparedStatement.setDouble(4, employee.getSalary());
            preparedStatement.setString(5, employee.getDepartment());
            preparedStatement.setString(6, employee.getDesignation());

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Employees added successfully.");
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // READ - Show All Employees

    public void getAllEmployeeData() {

        String query = "SELECT * FROM employees";

        try (Connection connection = openConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                Employees employee = new Employees(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("age"),
                        resultSet.getString("gender"),
                        resultSet.getDouble("salary"),
                        resultSet.getString("department"),
                        resultSet.getString("designation")
                );

                employee.displayDetails();
            }

            if (!found) {
                System.out.println("No employee records found.");
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // READ - Search Employee By ID

    public void showEmployeeById(int employeeId) {

        String query = "SELECT * FROM employees WHERE id = ?";

        try (Connection connection = openConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setInt(1, employeeId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                if (resultSet.next()) {

                    Employees employee = new Employees(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getInt("age"),
                            resultSet.getString("gender"),
                            resultSet.getDouble("salary"),
                            resultSet.getString("department"),
                            resultSet.getString("designation")
                    );

                    employee.displayDetails();

                } else {
                    System.out.println("Employee not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // UPDATE - Update Employee

    public void updateEmployee(Employees employee) {

        String query = "UPDATE employees SET name = ?, age = ?, "
                + "gender = ?, salary = ?, department = ?, "
                + "designation = ? WHERE id = ?";

        try (Connection connection = openConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setString(1, employee.getName());
            preparedStatement.setInt(2, employee.getAge());
            preparedStatement.setString(3, employee.getGender());
            preparedStatement.setDouble(4, employee.getSalary());
            preparedStatement.setString(5, employee.getDepartment());
            preparedStatement.setString(6, employee.getDesignation());
            preparedStatement.setInt(7, employee.getId());

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee updated successfully.");
            } else {
                System.out.println("Employee not found.");
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    // DELETE - Delete Employee

    public void deleteEmployee(int employeeId) {

        String query = "DELETE FROM employees WHERE id = ?";

        try (Connection connection = openConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(query)) {

            preparedStatement.setInt(1, employeeId);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Employee not found.");
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
