//Create a BankAccount class with a balance and withdraw method. 
// Throw a custom InsufficientBalanceException if withdrawal exceeds available balance.
package Homework.Day5;
public class BankWithdrawalDemo {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount(5000.00);

        try {
            account.withdraw(2000.00); // Succeeds
            account.withdraw(4000.00); // Throws InsufficientBalanceException
        } catch (InsufficientBalanceException | IllegalArgumentException e) {
            System.out.println("Transaction Error: " + e.getMessage());
        }
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class SavingsAccount {
    private double balance;

    public SavingsAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(
                String.format("Withdrawal failed: Requested %.2f, but available balance is %.2f", amount, balance)
            );
        }
        balance -= amount;
        System.out.printf("Withdrew %.2f | Remaining Balance: %.2f%n", amount, balance);
    }
}

