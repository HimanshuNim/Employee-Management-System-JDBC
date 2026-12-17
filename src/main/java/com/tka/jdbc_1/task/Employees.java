
package com.tka.jdbc_1.task;

public class Employees extends Person {

    private double salary;
    private String department;
    private String designation;

    public Employees() {
    }

    public Employees(int id, String name, int age, String gender,
                    double salary, String department, String designation) {

        super(id, name, age, gender);

        this.salary = salary;
        this.department = department;
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    @Override
    public void displayDetails() {

        System.out.println("Employee ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
        System.out.println("--------------------------");
    }
}
