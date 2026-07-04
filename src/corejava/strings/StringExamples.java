package corejava.strings;

/**
 * Demonstrates common String operations in Java.
 */
public class StringExamples {

    // String Creation
    public static void stringCreation() {

        String name = "Gayathri";

        System.out.println("=== String Creation ===");
        System.out.println("Name : " + name);
    }

    // Common String Methods
    public static void stringMethods() {

        String language = "Java Programming";

        System.out.println("\n=== String Methods ===");
        System.out.println("Length : " + language.length());
        System.out.println("Upper Case : " + language.toUpperCase());
        System.out.println("Lower Case : " + language.toLowerCase());
        System.out.println("Character at Index 5 : " + language.charAt(5));
        System.out.println("Contains 'Java' : " + language.contains("Java"));
        System.out.println("Starts With 'Java' : " + language.startsWith("Java"));
        System.out.println("Ends With 'ing' : " + language.endsWith("ing"));
    }

    // StringBuilder Example
    public static void stringBuilder() {

        StringBuilder builder = new StringBuilder("Hello");

        builder.append(" Java");

        System.out.println("\n=== StringBuilder ===");
        System.out.println(builder);
    }

    // StringBuffer Example
    public static void stringBuffer() {

        StringBuffer buffer = new StringBuffer("Automation");

        buffer.append(" Testing");

        System.out.println("\n=== StringBuffer ===");
        System.out.println(buffer);
    }

    // Reverse a String
    public static void reverseString() {

        String text = "Selenium";

        System.out.println("\n=== Reverse String ===");

        for (int i = text.length() - 1; i >= 0; i--) {
            System.out.print(text.charAt(i));
        }

        System.out.println();
    }

    // Palindrome Check
    public static void palindrome() {

        String text = "madam";
        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse += text.charAt(i);
        }

        System.out.println("\n=== Palindrome Check ===");

        if (text.equals(reverse)) {
            System.out.println(text + " is a Palindrome");
        } else {
            System.out.println(text + " is Not a Palindrome");
        }
    }

    // Count Vowels
    public static void countVowels() {

        String text = "Automation Testing";
        int count = 0;

        text = text.toLowerCase();

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println("\n=== Count Vowels ===");
        System.out.println("Number of Vowels : " + count);
    }

    // Remove Spaces
    public static void removeSpaces() {

        String text = "Core Java Examples";

        String result = text.replace(" ", "");

        System.out.println("\n=== Remove Spaces ===");
        System.out.println(result);
    }

    public static void main(String[] args) {

        stringCreation();
        stringMethods();
        stringBuilder();
        stringBuffer();
        reverseString();
        palindrome();
        countVowels();
        removeSpaces();
    }
}