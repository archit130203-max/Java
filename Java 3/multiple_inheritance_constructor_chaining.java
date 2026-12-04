package com.company;


class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;

        System.out.println("Person Constructor Called");
    }
}

class Employee extends Person {
    int employeeId;
    double salary;

    Employee(String name, int age, int employeeId, double salary) {
        super(name, age);

        this.employeeId = employeeId;
        this.salary = salary;

        System.out.println("Employee Constructor Called");
    }
}

class Developer extends Employee {
    String language;
    String project;

    Developer(String name, int age, int employeeId,
              double salary, String language, String project) {

        super(name, age, employeeId, salary);

        this.language = language;
        this.project = project;

        System.out.println("Developer Constructor Called");
    }

    void display() {
        System.out.println("\n--- Developer Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Language: " + language);
        System.out.println("Project: " + project);
    }
}

public class multiple_inheritance_constructor_chaining {
    public static void main(String[] args) {

        Developer d = new Developer(
                "Archit", 20, 101, 30000,
                "Java", "Student Management System"
        );

        d.display();
    }
}

