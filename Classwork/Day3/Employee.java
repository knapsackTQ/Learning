package Classwork.Day3;
public class Employee {
    //Create an Employee class with employeeid,name and salary Add a Displaydetails() method and create at least two employee objects 
    private String name;
    private int EmployeeID;
    private int salary;
    public Employee(String name,int EmployeeID,int salary){
        this.name = name;
        this.EmployeeID = EmployeeID;
        this.salary = salary;
    }

    public void displayDetails(){
        System.out.println("Name:" +name);
        System.out.println("EmployeeID:"+EmployeeID);
        System.out.println("salary:" + salary);
        System.out.println("-----------------------------------");
    }

    public static void main(String[] args){
        Employee Employee1 = new Employee("Aarav Sharma",101 , 10000);
        Employee Employee2 = new Employee("Rohan Sharma", 102, 20000);

        Employee1.displayDetails();
        Employee2.displayDetails();
    }

}
