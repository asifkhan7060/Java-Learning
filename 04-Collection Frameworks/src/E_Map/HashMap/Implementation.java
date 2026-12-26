package E_Map.HashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {
        constructorsAndBasics();
        customKeysAndCollisions();
        copyingAndIteration();
        frequencyAndGrouping();
        System.out.println("\nTwo Sum indices: " + Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));
        System.out.println("Repeated number: " + Arrays.toString(twoSum(new int[]{3, 3}, 6)));
    }

    // ==========================================================
    // 1. Constructors, generic types, repeated keys and nulls
    // ==========================================================

    private static void constructorsAndBasics() {
        HashMap<Integer, String> students = new HashMap<>();
        HashMap<Integer, String> capacity = new HashMap<>(32);
        HashMap<Integer, String> factor = new HashMap<>(32, 0.75f);
        students.put(101, "Rudra");
        students.put(102, "Haya");
        students.put(103, "Rudra"); // Duplicate values are fine
        HashMap<Integer, String> copy = new HashMap<>(students);
        System.out.println("Copy: " + copy); // No promised iteration order
        System.out.println("Initial sizes: " + capacity.size() + ", " + factor.size()); // 0, 0

        HashMap<Integer, String> planned = HashMap.newHashMap(100); // Expected mappings
        planned.putAll(students);
        System.out.println("Stored mappings: " + planned.size()); // 3
        System.out.println("Old name: " + students.put(101, "Arman")); // Rudra
        students.put(null, "Java");
        students.put(null, "Spring");  // Replaces the only null key
        students.put(104, null);
        students.put(105, null);
        System.out.println("Null key now holds: " + students.get(null)); // Spring
        System.out.println("Size: " + students.size()); // 6

        // A raw HashMap loses generic checks. Use Object explicitly for mixed data.
        Map<Object, Object> mixed = new HashMap<>();
        mixed.put(101, "Java");
        mixed.put("Score", 99);
        System.out.println("Mixed types: " + mixed);
    }

    // ==========================================================
    // 2. Run alongside Buckets-Class.md
    // ==========================================================

    private static void customKeysAndCollisions() {
        System.out.println("\nEmployee keys");
        Map<PlainKey, String> plain = new HashMap<>();
        PlainKey a = new PlainKey(101, "Rudra");
        PlainKey b = new PlainKey(101, "Rudra");
        plain.put(a, "Developer");
        System.out.println("Without overrides: " + plain.get(b)); // null

        Map<EmployeeKey, String> roles = new HashMap<>();
        EmployeeKey employee1 = new EmployeeKey(101, "Rudra");
        EmployeeKey employee2 = new EmployeeKey(101, "Rudra");
        roles.put(employee1, "Developer");
        System.out.println("Same object? " + (employee1 == employee2)); // false
        System.out.println("Equal keys? " + employee1.equals(employee2)); // true
        System.out.println("With overrides: " + roles.get(employee2)); // Developer
        roles.put(employee2, "Lead");
        System.out.println("Updated role: " + roles.get(employee1) + ", size=" + roles.size());

        Map<CollisionKey, String> collisions = new HashMap<>();
        collisions.put(new CollisionKey(1), "Java");
        collisions.put(new CollisionKey(2), "Python");
        collisions.put(new CollisionKey(3), "Spring");
        System.out.println("Before replacing ID 2: " + collisions);
        collisions.put(new CollisionKey(2), "Go");
        System.out.println("ID 2: " + collisions.get(new CollisionKey(2))); // Go
        System.out.println("ID 4: " + collisions.get(new CollisionKey(4))); // null
        System.out.println("Distinct IDs: " + collisions.size()); // 3
    }

    // ==========================================================
    // 3. Shallow copy and fail-fast traversal
    // ==========================================================

    private static void copyingAndIteration() {
        HashMap<Integer, Employee> employees = new HashMap<>();
        employees.put(101, new Employee("Rudra", 90000));
        employees.put(102, new Employee("Haya", 85000));

        @SuppressWarnings("unchecked") // HashMap.clone() returns Object.
        HashMap<Integer, Employee> cloned = (HashMap<Integer, Employee>) employees.clone();
        cloned.remove(102);            // Separate table
        cloned.get(101).name = "Aman"; // Shared value
        System.out.println("\nOriginal name: " + employees.get(101).name); // Aman
        System.out.println("Original still has 102: " + employees.containsKey(102));
        employees.forEach((id, person) -> System.out.println(id + " -> " + person));

        Iterator<Integer> iterator = employees.keySet().iterator();
        iterator.next();
        employees.put(103, new Employee("Arman", 92000)); // Deliberate structural change
        try {
            iterator.next(); // Best-effort detection in a fail-fast iterator
        } catch (ConcurrentModificationException expected) {
            System.out.println("Iterator detected an external structural change.");
        }
        employees.entrySet().removeIf(e -> e.getValue().salary < 90000);
        System.out.println("After removeIf: " + employees);
    }

    // ==========================================================
    // 4. DSA patterns — count, scan, group
    // ==========================================================

    private static void frequencyAndGrouping() {
        String word = "level";
        Map<Character, Integer> count = new HashMap<>();
        for (char ch : word.toCharArray()) {
            count.put(ch, count.getOrDefault(ch, 0) + 1);
            // Equivalent update: count.merge(ch, 1, Integer::sum);
        }
        System.out.println("\nFrequency of e: " + count.get('e')); // 2
        // Scan the input again to preserve its original order.
        for (char ch : word.toCharArray()) {
            if (count.get(ch) == 1) {
                System.out.println("First unique: " + ch); // v
                break;
            }
        }

        Map<Integer, List<String>> groups = new HashMap<>();
        for (String item : List.of("Java", "Go", "Rust", "SQL")) {
            groups.computeIfAbsent(item.length(), length -> new ArrayList<>()).add(item);
        }
        System.out.println("Length 4: " + groups.get(4)); // [Java, Rust]
    }

    // 5. Two Sum — return two different indices or an empty array.
    // Expected O(n) time and O(n) extra space.
    public static int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            long needed = (long) target - numbers[i]; // Avoid int overflow
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                Integer earlier = seen.get((int) needed);
                if (earlier != null) return new int[]{earlier, i};
            }
            seen.putIfAbsent(numbers[i], i); // Look first, then remember the index
        }
        return new int[0];
    }

    // ----------------------------------------------------------
    // Helper classes used above
    // ----------------------------------------------------------

    private static final class PlainKey {
        final int id;
        final String name;

        PlainKey(int id, String name) {
            this.id = id;
            this.name = name;
        }
        // Inherits Object.equals() and Object.hashCode().
    }

    private static final class EmployeeKey {
        final int id;
        final String name;

        EmployeeKey(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof EmployeeKey other)) return false;
            return id == other.id && Objects.equals(name, other.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name);
        }
    }

    private record CollisionKey(int id) {
        @Override
        public int hashCode() {
            return 1; // Force collisions for this demonstration only.
        }
        // The record's generated equals() compares id.
    }

    private static final class Employee {
        String name;
        final int salary;

        Employee(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return name + " (" + salary + ")";
        }
    }
}
