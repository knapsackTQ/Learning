//Create a Student class with roll number, name and marks in three subjects.
//Add methods to set details, calculate total, calculate percentage and display the student's information. 
// Create two Student objects.
package Homework.Day4;
class Student {
    private int rollNo;
    private String name;
    private int subject1;
    private int subject2;
    private int subject3;

    
    public void setDetails(int rollNo, String name, int subject1, int subject2, int subject3) {
        this.rollNo = rollNo;
        this.name = name;
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;
    }


    public int calculateTotal() {
        return subject1 + subject2 + subject3;
    }

    public double calculatePercentage() {
        
        return (calculateTotal() / 300.0) * 100;
    }

    
    public void display() {
        System.out.println("Roll No     : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Subject 1   : " + subject1);
        System.out.println("Subject 2   : " + subject2);
        System.out.println("Subject 3   : " + subject3);
        System.out.println("Total Marks : " + calculateTotal());
        System.out.printf("Percentage  : %.2f%%\n", calculatePercentage());
        System.out.println("-----------------------------");
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.setDetails(45, "Tanishq", 45, 53, 38);
        s2.setDetails(43, "Shashank", 50, 40, 45);

        s1.display();
        s2.display();
    }
}
