
package com.company;

public class employee_salary_management_system {

    abstract static class Employee {
        String name;
        int employeeId;

        Employee(String name, int employeeId) {
            this.name = name;
            this.employeeId = employeeId;
        }

        abstract double calculateSalary();

        void displayDetails() {
            System.out.println("Name: " + name);
            System.out.println("Employee ID: " + employeeId);
            System.out.println("Salary: " + calculateSalary());
        }
    }

    static class PermanentEmployee extends Employee {
        double basicSalary;
        double hra;
        double da;

        PermanentEmployee(String name, int id,
                          double basicSalary, double hra, double da) {
            super(name, id);

            this.basicSalary = basicSalary;
            this.hra = hra;
            this.da = da;
        }

        @Override
        double calculateSalary() {
            return basicSalary + hra + da;
        }
    }

    static class ContractEmployee extends Employee {
        int hoursWorked;
        double hourlyRate;

        ContractEmployee(String name, int id,
                         int hoursWorked, double hourlyRate) {
            super(name, id);

            this.hoursWorked = hoursWorked;
            this.hourlyRate = hourlyRate;
        }

        @Override
        double calculateSalary() {
            return hoursWorked * hourlyRate;
        }
    }

    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee(
                "Rahul", 101, 30000, 5000, 3000
        );

        Employee e2 = new ContractEmployee(
                "Aman", 102, 100, 200
        );

        System.out.println("--- Permanent Employee ---");
        e1.displayDetails();

        System.out.println("\n--- Contract Employee ---");
        e2.displayDetails();
    }
}


