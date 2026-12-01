// Create a Person class with name and age. Extend it with Student and add rollNumber and branch. Use a constructor and display methods
package Classwork.Day4;

public class PersonAndStudentInheritance {
    public static void main(String[] args) {
        CollegeStudent student = new CollegeStudent("Tanishq", 20, 45, "IT");
        student.display();
    }
}

class CollegePerson {
    String name;
    int age;

    CollegePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class CollegeStudent extends CollegePerson {
    int rollNumber;
    String branch;

    CollegeStudent(String name, int age, int rollNumber, String branch) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
    }
}
    
