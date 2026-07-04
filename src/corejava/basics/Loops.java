package corejava.basics;

/**
 * Demonstrates different types of loops in Java.
 */
public class Loops {

    // For Loop
    public static void forLoop() {

        System.out.println("=== For Loop ===");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }

    // While Loop
    public static void whileLoop() {

        System.out.println("\n=== While Loop ===");

        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }
    }

    // Do-While Loop
    public static void doWhileLoop() {

        System.out.println("\n=== Do-While Loop ===");

        int i = 1;

        do {
            System.out.println(i);
            i++;
        } while (i <= 5);
    }

    // Break Statement
    public static void breakStatement() {

        System.out.println("\n=== Break Statement ===");

        for (int i = 1; i <= 10; i++) {

            if (i == 6) {
                break;
            }

            System.out.println(i);
        }
    }

    // Continue Statement
    public static void continueStatement() {

        System.out.println("\n=== Continue Statement ===");

        for (int i = 1; i <= 5; i++) {

            if (i == 3) {
                continue;
            }

            System.out.println(i);
        }
    }

    // Nested Loop
    public static void nestedLoop() {

        System.out.println("\n=== Nested Loop ===");

        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {

                System.out.print("* ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        forLoop();
        whileLoop();
        doWhileLoop();
        breakStatement();
        continueStatement();
        nestedLoop();
    }
}
