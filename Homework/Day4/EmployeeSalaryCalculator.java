//Create Employee with ID, name and basic salary. 
// Provide a default and parameterized constructor. 
// Overload calculateSalary() to return basic salary and basic salary plus a supplied bonus.
package Homework.Day4;
public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        // Create an Employee with default constructor
        Employee defaultEmployee = new Employee();
        System.out.println("Default Employee:");
        System.out.println("ID: " + defaultEmployee.getId() + ", Name: " + defaultEmployee.getName() + ", Basic Salary: " + defaultEmployee.getBasicSalary());

        // Create an Employee with parameterized constructor
        Employee paramEmployee = new Employee(1, "Alice", 50000.0);
        System.out.println("Parameterized Employee:");
        System.out.println("ID: " + paramEmployee.getId() + ", Name: " + paramEmployee.getName() + ", Basic Salary: " + paramEmployee.getBasicSalary());

        // Calculate salary for the default employee
        System.out.println("Default Employee's Salary: " + defaultEmployee.calculateSalary());

        // Calculate salary for the parameterized employee with a bonus
        System.out.println("Parameterized Employee's Salary with Bonus: " + paramEmployee.calculateSalary(5000.0));
    }
}

class Employee {
    private int id;
    private String name;
    private double basicSalary;

    // Default constructor
    public Employee() {
        this.id = 0;
        this.name = "Unknown";
        this.basicSalary = 0.0;
    }

    // Parameterized constructor
    public Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Method to calculate salary (basic salary)
    public double calculateSalary() {
        return basicSalary;
    }

    // Overloaded method to calculate salary with bonus
    public double calculateSalary(double bonus) {
        return basicSalary + bonus;
    }

    // Getters for the fields (optional)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
}




