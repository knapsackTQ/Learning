public class GradeCalculator {
    public static void main(String[] args) {
        //Given marks from 0 to 100 print a grade using an else-if ladder Define and document your grades
        int marks = 85;
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 80) {
            System.out.println("Grade: B");
        } else if (marks >= 70) {
            System.out.println("Grade: C");
        } else if (marks >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        
        
    }
}
