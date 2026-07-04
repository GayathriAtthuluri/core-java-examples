package corejava.oops;

/**
 * Demonstrates Encapsulation using a Banking System example.
 */
public class EncapsulationDemo {

    // Private Data Members
    private long accountNumber;
    private String accountHolderName;
    private double balance;

    // Getter for Account Number
    public long getAccountNumber() {
        return accountNumber;
    }

    // Setter for Account Number
    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    // Getter for Account Holder Name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Setter for Account Holder Name
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    // Getter for Balance
    public double getBalance() {
        return balance;
    }

    // Setter for Balance
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public static void main(String[] args) {

        EncapsulationDemo customer = new EncapsulationDemo();

        customer.setAccountNumber(1234567890L);
        customer.setAccountHolderName("John");
        customer.setBalance(50000.00);

        System.out.println("=== Customer Account Details ===");
        System.out.println("Account Number : " + customer.getAccountNumber());
        System.out.println("Account Holder : " + customer.getAccountHolderName());
        System.out.println("Available Balance : " + customer.getBalance());
    }
}
