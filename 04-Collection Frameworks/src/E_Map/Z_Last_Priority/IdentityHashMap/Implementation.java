package E_Map.Z_Last_Priority.IdentityHashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {
        compareKeys();
        constructorsAndCopy();
        employeesAndBoxing();
    }

    // ==========================================================
    // 1. Equal text stored in two different String objects
    // ==========================================================

    private static void compareKeys() {
        // Explicit construction is deliberate here. Literals might share an object.
        String a = new String("Java");
        String b = new String("Java");
        System.out.println("a.equals(b): " + a.equals(b)); // true
        System.out.println("a == b: " + (a == b));         // false

        Map<String, Integer> normal = new HashMap<>();
        Map<String, Integer> identity = new IdentityHashMap<>();
        normal.put(a, 1);
        normal.put(b, 2);
        identity.put(a, 1);
        identity.put(b, 2);
        System.out.println("HashMap size: " + normal.size());          // 1
        System.out.println("IdentityHashMap size: " + identity.size()); // 2
        System.out.println("Normal lookup: " + normal.get(a));         // 2
        System.out.println("Identity lookup: " + identity.get(a));     // 1
        System.out.println("New equal key: " + identity.get(new String("Java"))); // null
        identity.put(a, 3); // Same reference replaces its own value
        System.out.println("Updated a: " + identity.get(a) + ", b: " + identity.get(b));

        System.out.println("String hashes: " + a.hashCode() + ", " + b.hashCode());
        System.out.println("Identity hashes: " + System.identityHashCode(a)
                + ", " + System.identityHashCode(b)); // These numbers can vary or collide.
    }

    // ==========================================================
    // 2. Expected size, shallow copy, null and value comparison
    // ==========================================================

    private static void constructorsAndCopy() {
        IdentityHashMap<Object, String> original = new IdentityHashMap<>(50);
        Object first = new Object();
        Object second = new Object();
        String value = new String("Active");
        original.put(first, value);
        original.put(second, value);
        original.put(null, null);
        System.out.println("\nNull key exists: " + original.containsKey(null));
        System.out.println("Same value reference: " + original.containsValue(value)); // true
        System.out.println("Equal text only: " + original.containsValue(new String("Active"))); // false

        IdentityHashMap<Object, String> copy = new IdentityHashMap<>(original);
        @SuppressWarnings("unchecked")
        IdentityHashMap<Object, String> clone = (IdentityHashMap<Object, String>) original.clone();
        clone.remove(first);
        System.out.println("Copy still finds first: " + copy.get(first)); // Active
        System.out.println("Original size: " + original.size()); // 3
        System.out.println("Clone size: " + clone.size());       // 2
        Iterator<String> values = clone.values().iterator();
        while (values.hasNext()) System.out.println("Value: " + values.next());
    }

    // ==========================================================
    // 3. Object graphs and the boxed-integer trap
    // ==========================================================

    private record EmployeeKey(int id) {}

    private static void employeesAndBoxing() {
        EmployeeKey first = new EmployeeKey(101);
        EmployeeKey second = new EmployeeKey(101);
        System.out.println("\nEqual employees: " + first.equals(second)); // true

        IdentityHashMap<EmployeeKey, String> visited = new IdentityHashMap<>();
        visited.put(first, "First node");
        visited.put(second, "Second node");
        System.out.println("Visited objects: " + visited.size()); // 2
        for (Map.Entry<EmployeeKey, String> entry : visited.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        Integer smallA = 100, smallB = 100;
        Integer largeA = 200, largeB = 200;
        System.out.println("Same reference for 100: " + (smallA == smallB)); // true
        System.out.println("Same reference for 200: " + (largeA == largeB)); // JVM-dependent
        System.out.println("Same numeric value: " + largeA.equals(largeB)); // true
        // Use HashMap for numeric IDs. Boxed identity can depend on caching.
    }
}
