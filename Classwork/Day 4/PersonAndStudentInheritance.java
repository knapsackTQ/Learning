//Create a Person class with name and age.Extend it with Student and add rollNumber and branch.Use a constructor and display methods
public class PersonAndStudentInheritance {
    public static void main(String[] args) {
        Student student = new Student();
        System.out.println("Name: " + student.name);
        System.out.println("Age: " + student.age);
        System.out.println("Roll Number: " + student.rollNumber);
        System.out.println("Branch: " + student.branch);
    }
}

class Person {
    String name = "Tanishq";
    int age = 20;
}

class Student extends Person {
    int rollNumber = 45;
    String branch = "IT";
}
    
    
