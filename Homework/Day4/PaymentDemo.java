//Create abstract Payment with amount and abstract makePayment(). 
// Implement CreditCardPayment, UPIPayment and CashPayment, each with its own payment behavior.
// Abstract base class (cannot be instantiated directly)
package Homework.Day4;
public class PaymentDemo {
    public static void main(String[] args) {
        // Runtime polymorphism: superclass references pointing to subclass objects
        Payment p1 = new CreditCardPayment(2500.00, "4532015112830366", "Tanishq");
        Payment p2 = new UPIPayment(499.50, "tanishq@okaxis");
        Payment p3 = new CashPayment(750.00, 1000.00);

        Payment[] payments = {p1, p2, p3};
        for (Payment p : payments) {
            p.makePayment(); // Dynamic method dispatch calls the overridden version
        }
    }
}

abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive.");
        }
        this.amount = amount;
    }

    // Abstract method: forces every subclass to provide its own implementation
    public abstract void makePayment();

    // Concrete shared helper method
    public void printReceipt(String method) {
        System.out.printf("Receipt [%s] -> Amount Paid: ₹%.2f%n", method, amount);
        System.out.println("--------------------------------------------------");
    }
}

class CreditCardPayment extends Payment {
    private String cardNumber;
    private String cardHolder;

    public CreditCardPayment(double amount, String cardNumber, String cardHolder) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void makePayment() {
        String maskedCard = "XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Authorizing Credit Card (" + maskedCard + ") for " + cardHolder + "...");
        System.out.println("OTP verified. Charging ₹" + amount + " via payment gateway.");
        printReceipt("Credit Card");
    }
}

class UPIPayment extends Payment {
    private String upiId;

    public UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    public void makePayment() {
        System.out.println("Sending collect request to UPI ID: " + upiId + "...");
        System.out.println("UPI PIN authenticated. Instant transfer of ₹" + amount + " completed.");
        printReceipt("UPI");
    }
}

class CashPayment extends Payment {
    private double cashTendered;

    public CashPayment(double amount, double cashTendered) {
        super(amount);
        this.cashTendered = cashTendered;
    }

    @Override
    public void makePayment() {
        if (cashTendered < amount) {
            System.out.printf("Cash Payment Failed: Tendered ₹%.2f is less than ₹%.2f%n", cashTendered, amount);
            System.out.println("--------------------------------------------------");
            return;
        }
        double change = cashTendered - amount;
        System.out.printf("Cash received: ₹%.2f | Change returned: ₹%.2f%n", cashTendered, change);
        printReceipt("Cash");
    }
}


