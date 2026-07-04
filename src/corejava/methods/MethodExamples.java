package corejava.methods;

/**
 * Demonstrates different types of methods in Java.
 */
public class MethodExamples {

    // Method Without Return Type
	
    public static void methodWithoutReturn() {

        System.out.println("=== Method Without Return Type ===");
        System.out.println("Welcome to Core Java");
    }

    // Method With Return Type
    
    public static int methodWithReturn(int firstNumber, int secondNumber) {

        return firstNumber + secondNumber;
    }

    // Method With Parameters
    
    public static void methodWithParameters(String name, int age) {

        System.out.println("\n=== Method With Parameters ===");
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }

    // Method Overloading
    
    public static int methodOverloading(int a, int b) {

        return a * b;
    }

    public static int methodOverloading(int a, int b, int c) {

        return a * b * c;
    }

    // Recursive Method
    
    public static int recursiveMethod(int number) {

        if (number == 1) {
            return 1;
        }

        return number * recursiveMethod(number - 1);
    }

    public static void main(String[] args) {

        methodWithoutReturn();

        System.out.println("\n=== Method With Return Type ===");
        System.out.println("Sum : " + methodWithReturn(10, 20));

        methodWithParameters("Alex", 22);

        System.out.println("\n=== Method Overloading ===");
        System.out.println("Multiply (2 Numbers) : " + methodOverloading(5, 10));
        System.out.println("Multiply (3 Numbers) : " + methodOverloading(2, 3, 4));

        System.out.println("\n=== Recursive Method ===");
        System.out.println("Factorial of 5 : " + recursiveMethod(5));
    }
}
