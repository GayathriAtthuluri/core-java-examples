package corejava.arrays;

/**
 * Demonstrates various array operations in Java.
 */

public class ArrayExamples {

    // One-Dimensional Array
	
    public static void oneDimensionalArray() {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("=== One-Dimensional Array ===");

        for (int number : numbers) {
            System.out.print(number + " ");
        }

        System.out.println();
    }

    // Two-Dimensional Array
    
    
    public static void twoDimensionalArray() {

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("\n=== Two-Dimensional Array ===");

        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }

    // Traverse Array
    
    
    public static void traverseArray() {

        int[] numbers = {5, 10, 15, 20, 25};

        System.out.println("\n=== Traverse Array ===");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + " : " + numbers[i]);
        }
    }

    // Sum of Elements
    
    
    public static void sumOfElements() {

        int[] numbers = {10, 20, 30, 40, 50};

        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        System.out.println("\n=== Sum of Elements ===");
        System.out.println("Sum = " + sum);
    }

    // Largest Element
    
    public static void largestElement() {

        int[] numbers = {45, 12, 89, 33, 67};

        int largest = numbers[0];

        for (int number : numbers) {

            if (number > largest) {
                largest = number;
            }
        }

        System.out.println("\n=== Largest Element ===");
        System.out.println("Largest = " + largest);
    }

    // Smallest Element
    
    public static void smallestElement() {

        int[] numbers = {45, 12, 89, 33, 67};

        int smallest = numbers[0];

        for (int number : numbers) {

            if (number < smallest) {
                smallest = number;
            }
        }

        System.out.println("\n=== Smallest Element ===");
        System.out.println("Smallest = " + smallest);
    }

    // Reverse Array
    
    public static void reverseArray() {

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("\n=== Reverse Array ===");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();
    }

    // Copy Array
    
    public static void copyArray() {

        int[] original = {10, 20, 30, 40, 50};
        int[] copy = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }

        System.out.println("\n=== Copy Array ===");

        for (int number : copy) {
            System.out.print(number + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        oneDimensionalArray();
        twoDimensionalArray();
        traverseArray();
        sumOfElements();
        largestElement();
        smallestElement();
        reverseArray();
        copyArray();
    }
}
