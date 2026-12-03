package com.company;

    class Employee {
        private int employeeId;
        private String name;
        private double basicSalary;

        public Employee(int employeeId, String name, double basicSalary) {
            this.employeeId = employeeId;
            this.name = name;
            this.basicSalary = basicSalary;
        }

        public double getBasicSalary() { return basicSalary; }
        public String getName() { return name; }

        public double calculateHRA() {
            return 0.20 * basicSalary;
        }

        public double calculateDA() {
            return 0.10 * basicSalary;
        }

        public double calculateBonus() {
            if (basicSalary > 50000) return 0.05 * basicSalary;
            return 0;
        }

        public double calculateGrossSalary() {
            return basicSalary + calculateHRA() + calculateDA() + calculateBonus();
        }

        public void display() {
            System.out.println("Employee ID: " + employeeId);
            System.out.println("Name: " + name);
            System.out.println("Basic Salary: " + basicSalary);
            System.out.println("HRA: " + calculateHRA());
            System.out.println("DA: " + calculateDA());
            System.out.println("Bonus: " + calculateBonus());
            System.out.println("Gross Salary: " + calculateGrossSalary());
        }

        public static Employee compareSalary(Employee e1, Employee e2) {
            if (e1.calculateGrossSalary() >= e2.calculateGrossSalary()) return e1;
            return e2;
        }
    }

    public class Question3 {
        public static void main(String[] args) {
            Employee e1 = new Employee(1, "Aamir", 60000);
            Employee e2 = new Employee(2, "Sara", 45000);
            Employee e3 = new Employee(3, "Rahul", 80000);
            e1.display();
            e2.display();
            e3.display();
            Employee higher = Employee.compareSalary(e1, e2);
            System.out.println("Higher salary employee: " + higher.getName());
        }
    }

