package corejava.oops;

/**
 * Demonstrates Inheritance using a Banking System example.
 */

// Parent Class

class Account {

    protected double balance = 50000.0;

    // Deposit Amount
    
    public void deposit(double amount) {

        balance += amount;

        System.out.println("Amount Deposited : " + amount);
    }

    // Withdraw Amount
    
    public void withdraw(double amount) {

        balance -= amount;

        System.out.println("Amount Withdrawn : " + amount);
    }
}

// Child Class

public class InheritanceDemo extends Account {

    private static final double INTEREST_RATE = 6.5;

    // Calculate Interest
    
    public void calculateInterest() {

        double interest = balance * INTEREST_RATE / 100;

        System.out.println("Current Balance : " + balance);
        System.out.println("Interest Rate   : " + INTEREST_RATE + "%");
        System.out.println("Interest Amount : " + interest);
    }

    public static void main(String[] args) {

        InheritanceDemo account = new InheritanceDemo();

        System.out.println("=== Banking System ===");

        account.deposit(10000);

        account.withdraw(5000);

        account.calculateInterest();
    }
}