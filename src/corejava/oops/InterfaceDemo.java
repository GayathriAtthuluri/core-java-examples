package corejava.oops;

/**
 * Demonstrates Interface using a Banking Payment Gateway example.
 */

// Interface
interface PaymentGateway {

    void makePayment(double amount);

    void checkBalance();
}

// Implementation Class
public class InterfaceDemo implements PaymentGateway {

    private double accountBalance = 50000;

    @Override
    public void makePayment(double amount) {

        if (amount <= accountBalance) {

            accountBalance -= amount;

            System.out.println("Payment Successful.");
            System.out.println("Amount Paid : ₹" + amount);

        } else {

            System.out.println("Insufficient Balance.");

        }
    }

    @Override
    public void checkBalance() {

        System.out.println("Available Balance : ₹" + accountBalance);

    }

    public static void main(String[] args) {

        InterfaceDemo payment = new InterfaceDemo();

        System.out.println("=== Banking Payment Gateway ===");

        payment.checkBalance();

        payment.makePayment(12000);

        payment.checkBalance();

    }

}