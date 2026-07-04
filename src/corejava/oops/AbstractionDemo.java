package corejava.oops;

/**
 * Demonstrates Abstraction using a Loan Management System.
 */

// Abstract Class
abstract class Loan {

    protected double loanAmount = 500000;
    protected double interestRate = 8.5;

    // Abstract Method
    abstract void calculateInterest();

    // Concrete Method
    public void displayLoanDetails() {

        System.out.println("Loan Amount  : ₹" + loanAmount);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

// Child Class
public class AbstractionDemo extends Loan {

    @Override
    void calculateInterest() {

        double interest = (loanAmount * interestRate) / 100;

        System.out.println("Interest Amount : ₹" + interest);
    }

    public static void main(String[] args) {

        AbstractionDemo loan = new AbstractionDemo();

        System.out.println("=== Loan Details ===");

        loan.displayLoanDetails();

        loan.calculateInterest();
    }
}
