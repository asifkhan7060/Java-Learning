package E_Map.Z_Last_Priority.WeakHashMap;

import java.lang.ref.WeakReference;
import java.util.*;

public class Implementation {

    public static void main(String[] args) {
        constructorsAndMethods();
        shallowCopy();
        keyLifetime();
        valueHoldingItsKey();
    }

    // ==========================================================
    // 1. Constructors and ordinary Map operations
    // ==========================================================

    private static void constructorsAndMethods() {
        WeakHashMap<Integer, String> students = new WeakHashMap<>();
        WeakHashMap<Integer, String> sized = new WeakHashMap<>(32);
        WeakHashMap<Integer, String> custom = new WeakHashMap<>(32, 0.75f);
        // These small boxed IDs are cached. The lifecycle example below
        // uses fresh objects instead so their reachability can actually change.
        students.put(101, "Rudra");
        students.put(102, "Rudra");
        System.out.println("Previous name: " + students.put(101, "Arman"));
        students.put(null, "Unassigned");
        students.put(103, null);
        System.out.println("Has null key: " + students.containsKey(null));
        System.out.println("Has null value: " + students.containsValue(null));
        sized.putAll(students);
        custom.putAll(sized);
        WeakHashMap<Integer, String> copy = new WeakHashMap<>(custom);
        for (Map.Entry<Integer, String> entry : copy.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        Iterator<Integer> keys = copy.keySet().iterator();
        while (keys.hasNext()) System.out.println("ID: " + keys.next());

        WeakHashMap<Integer, String> subjects = new WeakHashMap<>();
        subjects.put(1, "java");
        subjects.replaceAll((k, v) -> v.toUpperCase(Locale.ROOT));
        subjects.compute(1, (k, v) -> v + " 21");
        subjects.computeIfAbsent(2, k -> "Spring");
        subjects.computeIfPresent(2, (k, v) -> v + " Framework");
        subjects.merge(1, " Notes", String::concat);
        subjects.forEach((id, value) -> System.out.println(id + " -> " + value));
    }

    // ==========================================================
    // 2. WeakHashMap has no public clone(). Use the copy constructor.
    // ==========================================================

    private static final class Employee {
        String name;
        Employee(String name) { this.name = name; }
    }

    private static void shallowCopy() {
        WeakHashMap<Integer, Employee> original = new WeakHashMap<>();
        original.put(101, new Employee("Rudra"));
        original.put(102, new Employee("Haya"));
        WeakHashMap<Integer, Employee> copy = new WeakHashMap<>(original);
        copy.remove(102);
        copy.get(101).name = "Virat";
        System.out.println("\nOriginal still has 102: " + original.containsKey(102)); // true
        System.out.println("Shared value: " + original.get(101).name); // Virat
    }

    // ==========================================================
    // 3. A HashMap retains its key. A WeakHashMap allows collection.
    // ==========================================================

    private static void keyLifetime() {
        Map<Object, String> strong = new HashMap<>();
        WeakHashMap<Object, String> weak = new WeakHashMap<>();
        Object document = new Object();
        WeakReference<Object> probe = new WeakReference<>(document);

        strong.put(document, "Draft");
        weak.put(document, "Draft");
        document = null; // The HashMap still holds the object strongly
        System.out.println("\nStrong map size: " + strong.size());
        System.out.println("Weak lookup while retained: " + weak.get(probe.get())); // Draft

        strong.clear(); // Remove the remaining strong path to the key
        System.gc();    // A request for this demo, never a guarantee
        System.out.println("Key collected yet? " + (probe.get() == null));
        System.out.println("Weak map size now: " + weak.size()); // 0 or 1
        System.out.println("Either result is valid. Cleanup timing is unspecified.");
    }

    // 4. A value that refers back to its key can defeat weak-key cleanup.
    private static void valueHoldingItsKey() {
        WeakHashMap<Object, Object> metadata = new WeakHashMap<>();
        Object document = new Object();
        metadata.put(document, document); // Map -> strong value -> same object as key
        document = null;
        System.out.println("Retained through the value: " + metadata.size()); // 1
        metadata.clear();
    }
}
