//Create Person - Employee - Manager classes.Store common and specialized information and display all details
package Classwork.Day4;
public class MultilevelInheritance {
    public static void main(String[] args) {
        Manager manager = new Manager("Tanishq", 20, 101, 75000, "Engineering", 8);
        manager.displayDetails();
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee extends Person {
    private int employeeId;
    private int salary;

    public Employee(String name, int age, int employeeId, int salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    private String department;
    private int teamSize;

    public Manager(String name, int age, int employeeId, int salary, String department, int teamSize) {
        super(name, age, employeeId, salary);
        this.department = department;
        this.teamSize = teamSize;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Department: " + department);
        System.out.println("Team Size: " + teamSize);
    }
}
