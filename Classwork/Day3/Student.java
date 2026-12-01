package Classwork.Day3;

public class Student {
    //Create a Student class with name,rollNumber and branch fields.Create two objects,assign values and display each students details
    private String name;
    private int rollNumber;
    private String branch;
    public Student(String name,int rollNumber,String branch){
        this.name = name;
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    public void displayDetails(){
        System.out.println("Name:" +name);
        System.out.println("Roll Number:"+rollNumber);
        System.out.println("Branch:" + branch);
    }

    public static void main(String[] args){
        Student student1 = new Student("Aarav Sharma", 101, "Computer Science");
        Student student2 = new Student("Rohan Sharma", 102, "Information Technology");

        student1.displayDetails();
        student2.displayDetails();
    }

   
}
