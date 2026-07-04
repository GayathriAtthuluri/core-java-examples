package corejava.exceptionhandling;

/**
 * Demonstrates exception handling concepts in Java.
 */
public class ExceptionExamples {

    // Try-Catch Example
    public static void tryCatchExample() {

        System.out.println("=== Try-Catch Example ===");

        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException exception) {
            System.out.println("Arithmetic Exception: " + exception.getMessage());
        }
    }

    // Multiple Catch Example
    public static void multipleCatchExample() {

        System.out.println("\n=== Multiple Catch Example ===");

        try {

            String text = null;
            System.out.println(text.length());

        } catch (NullPointerException exception) {

            System.out.println("NullPointerException: " + exception.getMessage());

        } catch (Exception exception) {

            System.out.println("Exception: " + exception.getMessage());
        }
    }

    // Throw Example
    public static void throwExample() {

        System.out.println("\n=== Throw Example ===");

        int age = 16;

        try {

            if (age < 18) {
                throw new ArithmeticException("Age must be 18 or above.");
            }

            System.out.println("Eligible");

        } catch (ArithmeticException exception) {

            System.out.println(exception.getMessage());

        }
    }

    // Throws Example
    public static void throwsExample() throws InterruptedException {

        System.out.println("\n=== Throws Example ===");

        Thread.sleep(1000);

        System.out.println("Method executed successfully.");
    }

    // Finally Block Example
    public static void finallyExample() {

        System.out.println("\n=== Finally Block Example ===");

        try {

            int number = 20 / 2;
            System.out.println(number);

        } catch (Exception exception) {

            System.out.println(exception.getMessage());

        } finally {

            System.out.println("Finally block executed.");

        }
    }

    public static void main(String[] args) {

        tryCatchExample();

        multipleCatchExample();

        throwExample();

        try {
            throwsExample();
        } catch (InterruptedException exception) {
            System.out.println(exception.getMessage());
        }

        finallyExample();
    }
}