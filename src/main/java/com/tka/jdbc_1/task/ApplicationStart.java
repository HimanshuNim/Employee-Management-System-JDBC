
package com.tka.jdbc_1.task;

import java.util.Scanner;

public class ApplicationStart {

		public  ApplicationStart() {

        Scanner scanner = new Scanner(System.in);

        ConnectionSqlJdbc jdbc = new ConnectionSqlJdbc();

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Show All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    Employees employee = new Employees();

                    System.out.print("Enter Name: ");
                    employee.setName(scanner.next());

                    System.out.print("Enter Age: ");
                    employee.setAge(scanner.nextInt());

                    System.out.print("Enter Gender: ");
                    employee.setGender(scanner.next());

                    System.out.print("Enter Salary: ");
                    employee.setSalary(scanner.nextDouble());

                    System.out.print("Enter Department: ");
                    employee.setDepartment(scanner.next());

                    System.out.print("Enter Designation: ");
                    employee.setDesignation(scanner.next());

                    jdbc.addEmployee(employee);

                    break;

                case 2:

                    jdbc.getAllEmployeeData();

                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int searchId = scanner.nextInt();

                    jdbc.showEmployeeById(searchId);

                    break;

                case 4:

                    Employees updateEmployee = new Employees();

                    System.out.print("Enter Employee ID: ");
                    updateEmployee.setId(scanner.nextInt());

                    System.out.print("Enter New Name: ");
                    updateEmployee.setName(scanner.next());

                    System.out.print("Enter New Age: ");
                    updateEmployee.setAge(scanner.nextInt());

                    System.out.print("Enter New Gender: ");
                    updateEmployee.setGender(scanner.next());

                    System.out.print("Enter New Salary: ");
                    updateEmployee.setSalary(scanner.nextDouble());

                    System.out.print("Enter New Department: ");
                    updateEmployee.setDepartment(scanner.next());

                    System.out.print("Enter New Designation: ");
                    updateEmployee.setDesignation(scanner.next());

                    jdbc.updateEmployee(updateEmployee);

                    break;

                case 5:

                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = scanner.nextInt();

                    jdbc.deleteEmployee(deleteId);

                    break;

                case 6:

                    System.out.println("Thank you for using Employee Management System.");

                    break;

                default:

                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
