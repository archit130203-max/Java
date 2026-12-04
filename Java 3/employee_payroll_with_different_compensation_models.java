package com.company;


abstract class PayrollEmployee {
    String name;
    int id;

    PayrollEmployee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + calculateSalary());
    }
}

class PermanentPayrollEmployee extends PayrollEmployee {

    PermanentPayrollEmployee(String name, int id) {
        super(name, id);
    }

    @Override
    double calculateSalary() {
        return 40000;
    }

    double calculateSalary(double bonus) {
        return 40000 + bonus;
    }
}

class ContractPayrollEmployee extends PayrollEmployee {

    ContractPayrollEmployee(String name, int id) {
        super(name, id);
    }

    @Override
    double calculateSalary() {
        return 20000;
    }
}

class CommissionPayrollEmployee extends PayrollEmployee {

    CommissionPayrollEmployee(String name, int id) {
        super(name, id);
    }

    @Override
    double calculateSalary() {
        return 15000 + 5000;
    }
}

public class employee_payroll_with_different_compensation_models {
    public static void main(String[] args) {

        PayrollEmployee[] employees = {
                new PermanentPayrollEmployee("Rahul", 101),
                new ContractPayrollEmployee("Aman", 102),
                new CommissionPayrollEmployee("Rohit", 103)
        };

        for (PayrollEmployee e : employees) {
            e.display();
            System.out.println();
        }

        PermanentPayrollEmployee p =
                new PermanentPayrollEmployee("Archit", 104);

        System.out.println("Salary with bonus: "
                + p.calculateSalary(5000));
    }
}
