package Classwork.Day3;
public class BankDemo {
    public static void main(String[] args) {
        BankAccount amount = new BankAccount("Rohan", 1000);
        amount.deposit(500);
        amount.displayBalance();
    }
}

class BankAccount {
    String accountHolder;
    double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    } 

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    void displayBalance() {
        System.out.println(accountHolder + ": " + balance);
    }
}
 

    

