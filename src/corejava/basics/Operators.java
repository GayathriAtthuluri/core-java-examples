package corejava.basics;

/**
 * Demonstrates different types of operators in Java.
 */
public class Operators {

    // Arithmetic Operators
    public static void arithmeticOperators() {
        int a = 10;
        int b = 5;

        System.out.println("=== Arithmetic Operators ===");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));
    }

    // Relational Operators
    public static void relationalOperators() {
        int a = 10;
        int b = 5;

        System.out.println("\n=== Relational Operators ===");
        System.out.println("a > b : " + (a > b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
    }

    // Logical Operators
    public static void logicalOperators() {
        boolean x = true;
        boolean y = false;

        System.out.println("\n=== Logical Operators ===");
        System.out.println("x && y : " + (x && y));
        System.out.println("x || y : " + (x || y));
        System.out.println("!x : " + (!x));
    }

    // Assignment Operators
    public static void assignmentOperators() {
        int num = 10;

        num += 5;
        System.out.println("\n=== Assignment Operators ===");
        System.out.println("num += 5 : " + num);

        num -= 3;
        System.out.println("num -= 3 : " + num);
    }

    // Unary Operators
    public static void unaryOperators() {
        int num = 5;

        System.out.println("\n=== Unary Operators ===");
        System.out.println("Original Value : " + num);
        System.out.println("Post Increment : " + (num++));
        System.out.println("After Post Increment : " + num);
        System.out.println("Pre Increment : " + (++num));
    }

    // Ternary Operator
    public static void ternaryOperator() {
        int age = 20;

        String result = (age >= 18) ? "Eligible to Vote" : "Not Eligible";

        System.out.println("\n=== Ternary Operator ===");
        System.out.println(result);
    }

    public static void main(String[] args) {

        arithmeticOperators();
        relationalOperators();
        logicalOperators();
        assignmentOperators();
        unaryOperators();
        ternaryOperator();
    }
}
