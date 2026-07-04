package corejava.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Demonstrates Java 8 features.
 */
public class Java8Examples {

    // Lambda Expression
    public static void lambdaExample() {

        System.out.println("=== Lambda Expression ===");

        Runnable runnable = () -> System.out.println("Hello from Lambda Expression");

        runnable.run();
    }

    // Stream Example
    public static void streamExample() {

        List<String> technologies = Arrays.asList(
                "Java",
                "Selenium",
                "TestNG",
                "Maven"
        );

        System.out.println("\n=== Stream Example ===");

        technologies.stream().forEach(System.out::println);
    }

    // Filter Example
    public static void filterExample() {

        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);

        System.out.println("\n=== Filter Example ===");

        numbers.stream()
               .filter(number -> number % 2 == 0)
               .forEach(System.out::println);
    }

    // Map Example
    public static void mapExample() {

        List<String> names = Arrays.asList("john", "david", "sara");

        System.out.println("\n=== Map Example ===");

        names.stream()
             .map(String::toUpperCase)
             .forEach(System.out::println);
    }

    // Optional Example
    public static void optionalExample() {

        System.out.println("\n=== Optional Example ===");

        String name = null;

        Optional<String> optional = Optional.ofNullable(name);

        System.out.println(optional.orElse("Default Value"));
    }

    public static void main(String[] args) {

        lambdaExample();
        streamExample();
        filterExample();
        mapExample();
        optionalExample();
    }
}
