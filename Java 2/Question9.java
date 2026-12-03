
package com.company;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class DirectoryEmployee {
    int id;
    String name;
    String department;
    double salary;

    DirectoryEmployee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public void display() {
        System.out.println(id + " | " + name + " | "
                + department + " | " + salary);
    }
}

public class Question9 {

    public static void main(String[] args) {

        ArrayList<DirectoryEmployee> employees = new ArrayList<>();

        employees.add(new DirectoryEmployee(101, "Aamir", "CSE", 40000));
        employees.add(new DirectoryEmployee(102, "Sara", "IT", 60000));
        employees.add(new DirectoryEmployee(103, "Rahul", "CSE", 50000));
        employees.add(new DirectoryEmployee(104, "Zoya", "ECE", 70000));
        employees.add(new DirectoryEmployee(105, "Aman", "IT", 80000));

        // Sort by salary in ascending order
        Collections.sort(employees,
                Comparator.comparingDouble(e -> e.salary));

        System.out.println("Employees Sorted by Salary:");

        for (DirectoryEmployee e : employees) {
            e.display();
        }

        // Sort by name alphabetically
        Collections.sort(employees,
                Comparator.comparing(e -> e.name));

        System.out.println("\nEmployees Sorted by Name:");

        for (DirectoryEmployee e : employees) {
            e.display();
        }

        // Search employees by department
        System.out.println("\nEmployees in CSE Department:");

        for (DirectoryEmployee e : employees) {
            if (e.department.equals("CSE")) {
                e.display();
            }
        }

        // Sort salary in descending order
        Collections.sort(employees,
                Comparator.comparingDouble(
                        (DirectoryEmployee e) -> e.salary
                ).reversed());

        System.out.println("\nTop Three Highest Paid Employees:");

        for (int i = 0; i < 3 && i < employees.size(); i++) {
            employees.get(i).display();
        }
    }
}
