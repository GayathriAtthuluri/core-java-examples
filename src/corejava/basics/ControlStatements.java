package corejava.basics;

/**
 * Demonstrates different control statements in Java.
 */

public class ControlStatements {

    // if statement   
	
    public static void ifStatement() {
        int age = 20;

        System.out.println("=== If Statement ===");
        if (age >= 18) {
            System.out.println("Eligible to Vote");
        }
    }

    
    
    public static void ifElseStatement() {
        int age = 16;

        System.out.println("\n=== If-Else Statement ===");
        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else {
            System.out.println("Not Eligible to Vote");
        }
    }

    // else-if statement   
    
    public static void elseIfStatement() {
        int marks = 82;

        System.out.println("\n=== Else-If Statement ===");

        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade D");
        }
    }

    // Nested if statement
    
    public static void nestedIfStatement() {
        int age = 22;
        boolean hasLicense = true;

        System.out.println("\n=== Nested If Statement ===");

        if (age >= 18) {
            if (hasLicense) {
                System.out.println("Eligible to Drive");
            } else {
                System.out.println("Apply for Driving License");
            }
        } else {
            System.out.println("Not Eligible to Drive");
        }
    }

    // Switch statement
    public static void switchStatement() {
        int day = 3;

        System.out.println("\n=== Switch Statement ===");

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid Day");
        }
    }

    public static void main(String[] args) {

        ifStatement();
        ifElseStatement();
        elseIfStatement();
        nestedIfStatement();
        switchStatement();
    }
}
