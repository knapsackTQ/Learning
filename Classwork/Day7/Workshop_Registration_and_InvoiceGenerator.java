import java.util.Scanner;

public class Workshop_Registration_and_InvoiceGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Workshop Registration ===");
            System.out.print("Enter participant name (or Exit to quit): ");
            String name = sc.nextLine().trim();

            if (name.equalsIgnoreCase("Exit")) {
                System.out.println("Exiting...");
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be blank.");
                continue;
            }

            System.out.print("Enter seat count (1-20): ");
            int seats;
            try {
                seats = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Seats must be between 1 and 20.");
                continue;
            }

            if (seats < 1 || seats > 20) {
                System.out.println("Error: Seats must be between 1 and 20.");
                continue;
            }

            System.out.print("Enter category (1 for Student, 2 for Professional): ");
            int category;
            try {
                category = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid category.");
                continue;
            }

            double rate;
            String categoryName;

            if (category == 1) {
                rate = 1200;
                categoryName = "Student";
            } else if (category == 2) {
                rate = 2000;
                categoryName = "Professional";
            } else {
                System.out.println("Error: Invalid category.");
                continue;
            }

            System.out.print("Early-bird status (Y/N): ");
            String earlyBird = sc.nextLine().trim();

            if (!earlyBird.equalsIgnoreCase("Y") && !earlyBird.equalsIgnoreCase("N")) {
                System.out.println("Error: Enter Y or N only.");
                continue;
            }

            double subtotal = seats * rate;

            double earlyBirdDiscount = 0;
            if (earlyBird.equalsIgnoreCase("Y")) {
                earlyBirdDiscount = subtotal * 0.10;
            }

            double afterEarlyBird = subtotal - earlyBirdDiscount;

            double groupDiscount = 0;
            if (seats >= 5) {
                groupDiscount = afterEarlyBird * 0.05;
            }

            double taxableAmount = afterEarlyBird - groupDiscount;
            double gst = taxableAmount * 0.18;
            double finalAmount = taxableAmount + gst;

            System.out.println("\n--- WORKSHOP INVOICE ---");
            System.out.println("Participant: " + name);
            System.out.println("Category: " + categoryName);
            System.out.println("Seats: " + seats);
            System.out.println("Subtotal: Rs. " + subtotal);
            System.out.println("Early-Bird Discount: Rs. " + earlyBirdDiscount);
            System.out.println("Group Discount: Rs. " + groupDiscount);
            System.out.println("Taxable Amount: Rs. " + taxableAmount);
            System.out.println("GST (18%): Rs. " + gst);
            System.out.println("Final Payable Amount: Rs. " + finalAmount);
            System.out.println("------------------------");
        }

        sc.close();
    }
}
        
    

