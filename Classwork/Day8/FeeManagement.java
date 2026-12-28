import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

public class FeeManagement {

    static Scanner sc = new Scanner(System.in);

    // Method 1: Input Validation
    static double getValidPayment(double outstanding)
            throws InvalidPaymentException {

        System.out.print("Enter amount to pay: ");
        String input = sc.nextLine();

        double amount;

        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new InvalidPaymentException(
                "Invalid input! Please enter a numeric value."
            );
        }

        if (amount < 0) {
            throw new InvalidPaymentException(
                "Negative payment is not allowed."
            );
        }

        if (amount == 0) {
            throw new InvalidPaymentException(
                "Payment must be greater than zero."
            );
        }

        if (amount > outstanding) {
            throw new InvalidPaymentException(
                "Payment cannot exceed the outstanding fee."
            );
        }

        return amount;
    }

    // Method 2: Payment Calculation
    static double calculateBalance(double totalFee,
                                   double totalPaid) {
        return totalFee - totalPaid;
    }

    // Method 3: Receipt Display
    static void displayReceipt(String id, String name,
                               double totalFee, double totalPaid) {

        double balance = calculateBalance(totalFee, totalPaid);

        String status;

        if (balance == 0) {
            status = "Paid";
        } else if (totalPaid > 0) {
            status = "Partially Paid";
        } else {
            status = "Pending";
        }

        System.out.println("\n========== PAYMENT RECEIPT ==========");
        System.out.println("Student ID       : " + id);
        System.out.println("Student Name     : " + name);
        System.out.println("Course Fee       : Rs. " + totalFee);
        System.out.println("Total Paid       : Rs. " + totalPaid);
        System.out.println("Remaining Balance: Rs. " + balance);
        System.out.println("Payment Status   : " + status);
        System.out.println("=====================================");
    }

    // Main Method
    public static void main(String[] args) {

        try {
            System.out.println("===== FEE PAYMENT DESK =====");

            System.out.print("Enter Student ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course Fee: ");

            double totalFee;

            try {
                totalFee = Double.parseDouble(sc.nextLine());

                if (!Double.isFinite(totalFee) || totalFee <= 0) {
                    throw new InvalidPaymentException(
                        "Course fee must be a positive number."
                    );
                }

            } catch (NumberFormatException e) {
                throw new InvalidPaymentException(
                    "Course fee must be numeric."
                );
            }

            double totalPaid = 0;
            String choice = "yes";

            // Multiple Installments
            do {
                double outstanding =
                    calculateBalance(totalFee, totalPaid);

                System.out.println("\nOutstanding Fee: Rs. " + outstanding);

                try {
                    double payment = getValidPayment(outstanding);
                    totalPaid += payment;

                    System.out.println("Payment successful!");

                } catch (InvalidPaymentException e) {
                    System.out.println("Error: " + e.getMessage());
                    System.out.println("Please try again.");
                    continue;
                }

                if (totalPaid == totalFee) {
                    System.out.println("Course fee fully paid!");
                    break;
                }

                System.out.print(
                    "Do you want to pay another installment? (yes/no): "
                );

                choice = sc.nextLine();

            } while (choice.equalsIgnoreCase("yes"));

            displayReceipt(id, name, totalFee, totalPaid);

        } catch (InvalidPaymentException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Program terminated safely.");
        }

        sc.close();
    }
}

