package corejava.oops;

/**
 * Demonstrates Compile-Time and Runtime Polymorphism
 * using a Banking Payment System.
 */

// Parent Class
class Payment {

    public void processPayment(double amount) {

        System.out.println("Payment Amount : ₹" + amount);

    }

}

// Child Class
public class PolymorphismDemo extends Payment {

    // ==========================
    // Compile-Time Polymorphism
    // Method Overloading
    // ==========================

    public double calculateTransactionFee(double amount) {

        return amount * 2 / 100;

    }

    public double calculateTransactionFee(double amount, double gst) {

        return (amount * 2 / 100) + gst;

    }

    // ==========================
    // Runtime Polymorphism
    // Method Overriding
    // ==========================

    @Override
    public void processPayment(double amount) {

        double transactionFee = calculateTransactionFee(amount);

        double totalAmount = amount + transactionFee;

        System.out.println("Payment Amount    : ₹" + amount);
        System.out.println("Transaction Fee   : ₹" + transactionFee);
        System.out.println("Total Amount Paid : ₹" + totalAmount);

    }

    public static void main(String[] args) {

        PolymorphismDemo payment = new PolymorphismDemo();

        System.out.println("=== Method Overloading ===");

        System.out.println("Transaction Fee : ₹"
                + payment.calculateTransactionFee(10000));

        System.out.println("Transaction Fee with GST : ₹"
                + payment.calculateTransactionFee(10000, 18));

        System.out.println();

        System.out.println("=== Method Overriding ===");

        Payment transaction = new PolymorphismDemo();

        transaction.processPayment(10000);

    }

}