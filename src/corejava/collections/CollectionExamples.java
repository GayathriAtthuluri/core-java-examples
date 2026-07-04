package corejava.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Demonstrates Java Collection Framework examples.
 */
public class CollectionExamples {

    // ArrayList Example
    public static void arrayListExample() {

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");

        System.out.println("=== ArrayList Example ===");
        System.out.println(fruits);
    }

    // LinkedList Example
    public static void linkedListExample() {

        LinkedList<String> cities = new LinkedList<>();

        cities.add("Hyderabad");
        cities.add("Chennai");
        cities.add("Bangalore");

        System.out.println("\n=== LinkedList Example ===");
        System.out.println(cities);
    }

    // HashSet Example
    public static void hashSetExample() {

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);

        System.out.println("\n=== HashSet Example ===");
        System.out.println(numbers);
    }

    // TreeSet Example
    public static void treeSetExample() {

        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);

        System.out.println("\n=== TreeSet Example ===");
        System.out.println(numbers);
    }

    // HashMap Example
    public static void hashMapExample() {

        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "John");
        employees.put(102, "David");
        employees.put(103, "Sara");

        System.out.println("\n=== HashMap Example ===");
        System.out.println(employees);
    }

    // TreeMap Example
    public static void treeMapExample() {

        TreeMap<Integer, String> employees = new TreeMap<>();

        employees.put(103, "Sara");
        employees.put(101, "John");
        employees.put(102, "David");

        System.out.println("\n=== TreeMap Example ===");
        System.out.println(employees);
    }

    // Iterator Example
    public static void iteratorExample() {

        ArrayList<String> technologies = new ArrayList<>();

        technologies.add("Java");
        technologies.add("Selenium");
        technologies.add("TestNG");

        Iterator<String> iterator = technologies.iterator();

        System.out.println("\n=== Iterator Example ===");

        while (iterator.hasNext()) {

            System.out.println(iterator.next());

        }
    }

    public static void main(String[] args) {

        arrayListExample();
        linkedListExample();
        hashSetExample();
        treeSetExample();
        hashMapExample();
        treeMapExample();
        iteratorExample();

    }
}
