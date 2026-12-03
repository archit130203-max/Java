
package com.company;

import java.util.HashSet;

class WorkshopStudent {
    int registrationNumber;
    String name;

    WorkshopStudent(int registrationNumber, String name) {
        this.registrationNumber = registrationNumber;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        WorkshopStudent s = (WorkshopStudent) obj;

        return registrationNumber == s.registrationNumber;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(registrationNumber);
    }

    public void display() {
        System.out.println(registrationNumber + " - " + name);
    }
}

public class Question6 {
    public static void main(String[] args) {

        HashSet<WorkshopStudent> students = new HashSet<>();

        WorkshopStudent s1 = new WorkshopStudent(101, "Aamir");
        WorkshopStudent s2 = new WorkshopStudent(101, "Aamir Khan");
        WorkshopStudent s3 = new WorkshopStudent(102, "Sara");
        WorkshopStudent s4 = new WorkshopStudent(103, "Rahul");

        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);

        System.out.println("Registered Students:");

        for (WorkshopStudent s : students) {
            s.display();
        }

        WorkshopStudent check =
                new WorkshopStudent(101, "Another Name");

        if (students.contains(check)) {
            System.out.println("Student is already registered");
        } else {
            System.out.println("Student is not registered");
        }
    }
}
