package E_Map.Z_Last_Priority.HashTable;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {
        constructorsAndBasics();
        legacyMethods();
        iteratorVsEnumeration();
    }

    // ==========================================================
    // 1. The Java class name is Hashtable (lowercase t).
    // ==========================================================

    private record Employee(String name, int salary) {}

    private static void constructorsAndBasics() {
        Hashtable<Integer, String> courses = new Hashtable<>();
        Hashtable<Integer, String> sized = new Hashtable<>(20);
        Hashtable<Integer, String> custom = new Hashtable<>(20, 0.75f);
        courses.put(101, "Java");
        courses.put(102, "Java");
        System.out.println("Previous value: " + courses.put(101, "Spring"));
        sized.putAll(courses);
        custom.putAll(sized);
        Hashtable<Integer, String> copy = new Hashtable<>(custom);
        System.out.println("Copy: " + copy);
        @SuppressWarnings("unchecked")
        Hashtable<Integer, String> cloned = (Hashtable<Integer, String>) courses.clone();
        cloned.put(103, "Docker");
        System.out.println("Original size: " + courses.size()); // 2
        System.out.println("Clone size: " + cloned.size());     // 3

        try {
            courses.put(null, "Invalid");
        } catch (NullPointerException expected) {
            System.out.println("Null key rejected.");
        }
        try {
            courses.put(103, null);
        } catch (NullPointerException expected) {
            System.out.println("Null value rejected.");
        }

        Hashtable<Integer, Employee> staff = new Hashtable<>();
        staff.put(101, new Employee("Rudra", 90000));
        staff.put(102, new Employee("Haya", 85000));
        for (Map.Entry<Integer, Employee> entry : staff.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().name());
        }
    }

    // ==========================================================
    // 2. keys(), elements() and contains(value)
    // ==========================================================

    private static void legacyMethods() {
        Hashtable<Integer, String> table = new Hashtable<>();
        table.put(101, "Java");
        table.put(102, "Python");
        System.out.println("\ncontains(101): " + table.contains(101)); // false
        System.out.println("containsKey(101): " + table.containsKey(101)); // true
        System.out.println("contains(Java): " + table.contains("Java"));   // true

        Enumeration<Integer> keys = table.keys();
        while (keys.hasMoreElements()) {
            Integer key = keys.nextElement();
            System.out.println(key + " -> " + table.get(key));
        }

        Enumeration<String> values = table.elements();
        while (values.hasMoreElements()) {
            System.out.println("Value: " + values.nextElement());
        }
        // A fresh enumeration can also be adapted to an iterator (Java 9+).
        table.keys().asIterator().forEachRemaining(System.out::println);
    }

    // ==========================================================
    // 3. Fail-fast iterator vs legacy Enumeration
    // ==========================================================

    private static void iteratorVsEnumeration() {
        Hashtable<Integer, String> courses = new Hashtable<>(Map.of(1, "Java", 2, "SQL"));
        Iterator<Integer> it = courses.keySet().iterator();
        it.next();
        courses.put(3, "Spring"); // Intentional external modification
        try {
            it.next();
        } catch (ConcurrentModificationException expected) {
            System.out.println("Iterator detected a structural change.");
        }

        // Enumeration does not promise fail-fast checks. Modifying the table
        // while enumerating gives undefined results, so finish traversal first.
        Enumeration<Integer> keys = courses.keys();
        while (keys.hasMoreElements()) System.out.println("Key: " + keys.nextElement());
        courses.putIfAbsent(4, "Docker");
        System.out.println("Final size: " + courses.size()); // 4
    }
}
