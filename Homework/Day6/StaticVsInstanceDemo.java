package Homework.Day6;

// Create a static collegeName and an instance studentName; create three objects and demonstrate shared vs individual values.
class CollegeStudent {
    static String collegeName = "Saraswati College of Engineering"; // Shared by all objects
    String studentName; // Individual to each object

    CollegeStudent(String studentName) {
        this.studentName = studentName;
    }

    void display() {
        System.out.println("Student: " + studentName + " | College: " + collegeName);
    }
}

public class StaticVsInstanceDemo {
    public static void main(String[] args) {
        CollegeStudent s1 = new CollegeStudent("Tanishq");
        CollegeStudent s2 = new CollegeStudent("Shashank");
        CollegeStudent s3 = new CollegeStudent("Asha");

        s1.display();
        s2.display();
        s3.display();

        // Changing static variable once updates it for all objects
        CollegeStudent.collegeName = "Mumbai University";
        System.out.println("\nAfter updating static collegeName:");
        s1.display();
        s2.display();
        s3.display();
    }
}
