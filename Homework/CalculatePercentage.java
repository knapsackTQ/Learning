
public class CalculatePercentage {
    public static void main(String[] args) {
        //Write a program to calculate percentage of marks obtained in 6 subjects
        float subject1 = 85;
        float subject2 = 90;
        float subject3 = 78;
        float subject4 = 92;
        float subject5 = 88;
        float subject6 = 95;
        
        float totalMarks = subject1 + subject2 + subject3 + subject4 + subject5+ subject6;
        float percentage = (totalMarks / 600) * 100; // Assuming each subject is out of 100
        
        System.out.println("Percentage of marks obtained: " + percentage + "%");
    }

    
}