import java.util.Scanner;

public class AcademyMonthlyTrainerSalaryProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalPayout = 0;
        int count = 0;

        while (count < 3) {
            System.out.println("\n=== Trainer " + (count + 1) + " ===");
            System.out.print("Enter trainer name: ");
            String name = sc.nextLine();

            if (name.trim().equals("")) {
                System.out.println("Error: Name cannot be blank.");
                continue;
            }

            System.out.print("Enter base salary: ");
            double baseSalary = sc.nextDouble();

            if (baseSalary <= 0) {
                System.out.println("Error: Salary must be greater than zero.");
                sc.nextLine();
                continue;
            }

            System.out.print("Enter working days (1-31): ");
            int workingDays = sc.nextInt();

            if (workingDays < 1 || workingDays > 31) {
                System.out.println("Error: Working days must be between 1 and 31.");
                sc.nextLine();
                continue;
            }

            System.out.print("Enter days present: ");
            int presentDays = sc.nextInt();

            System.out.print("Enter approved paid-leave days: ");
            int paidLeaveDays = sc.nextInt();
            sc.nextLine();

            if (presentDays < 0 || paidLeaveDays < 0) {
                System.out.println("Error: Days cannot be negative.");
                continue;
            }

            if (presentDays + paidLeaveDays > workingDays) {
                System.out.println("Error: Total days cannot exceed working days.");
                continue;
            }

            int payableDays = presentDays + paidLeaveDays;
            double dailyRate = baseSalary / workingDays;
            double attendancePercentage = ((double) payableDays / workingDays) * 100;

            double penalty = 0;
            if (attendancePercentage < 75) {
                penalty = baseSalary * 0.02;
            }

            double grossPayable = dailyRate * payableDays;
            double finalPayable = grossPayable - penalty;

            if (finalPayable < 0) {
                finalPayable = 0;
            }

            totalPayout = totalPayout + finalPayable;
            count++;

            System.out.println("\n--- SALARY SLIP ---");
            System.out.println("Trainer Name: " + name);
            System.out.println("Daily Rate: Rs. " + dailyRate);
            System.out.println("Payable Days: " + payableDays);
            System.out.println("Attendance Percentage: " + attendancePercentage + "%");
            System.out.println("Gross Payable: Rs. " + grossPayable);
            System.out.println("Penalty: Rs. " + penalty);
            System.out.println("Final Payable: Rs. " + finalPayable);
            System.out.println("-------------------");
        }

        System.out.println("\nTotal Payout for 3 Trainers: Rs. " + totalPayout);
        sc.close();
    }
}
