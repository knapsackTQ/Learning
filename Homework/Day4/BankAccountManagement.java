//Create a BankAccount class with account number, holder name and private balance. Initialize it using a constructor.
//Implement deposit, withdrawal and balance display. 
// Reject non-positive transactions and prevent withdrawal when funds are insufficient.
package Homework.Day4;
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        // Prevent creating an account with a negative balance
        this.balance = (initialBalance > 0) ? initialBalance : 0.0;
    }

    
    public void deposit(double depositAmount) {
        if (depositAmount <= 0) {
            System.out.println("Transaction rejected: Deposit amount must be positive.");
            return;
        }
        balance += depositAmount;
        System.out.printf("Deposited: %.2f | Updated Balance: %.2f%n", depositAmount, balance);
    }

    
    public void withdraw(double withdrawAmount) {
        if (withdrawAmount <= 0) {
            System.out.println("Transaction rejected: Withdrawal amount must be positive.");
            return;
        }
        if (withdrawAmount > balance) {
            System.out.println("Transaction rejected: Insufficient balance.");
            return;
        }
        balance -= withdrawAmount;
        System.out.printf("Withdrew: %.2f | Updated Balance: %.2f%n", withdrawAmount, balance);
    }

    
    public void displayBalance() {
        System.out.println("Account No : " + accountNumber);
        System.out.println("Holder     : " + accountHolder);
        System.out.printf("Balance    : %.2f%n", balance);
        System.out.println("----------------------------------");
    }
}

public class BankAccountManagement {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("004512987654", "Tanishq", 1500.0);
        acc.displayBalance();

        acc.deposit(-100);                      // Rejected (non-positive)
        acc.deposit(0);          // Rejected (non-positive)
        acc.deposit(500);        // Succeeds -> 2000.00

        acc.withdraw(-50);                      // Rejected (non-positive)
        acc.withdraw(2500);     // Rejected (insufficient funds)
        acc.withdraw(2000);     // Succeeds (exact balance withdrawal) -> 0.00

        acc.displayBalance();
    }
}

