package E_Map.LinkedHashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {
        constructorsAndOrder();
        sequencedOperations();
        copyAndTraversal();
        leastRecentlyUsed();
    }

    // ==========================================================
    // 1. All five constructors and insertion order vs access order
    // ==========================================================

    private static void constructorsAndOrder() {
        LinkedHashMap<Integer, String> insertion = new LinkedHashMap<>();
        LinkedHashMap<Integer, String> sized = new LinkedHashMap<>(32);
        LinkedHashMap<Integer, String> factor = new LinkedHashMap<>(32, 0.75f);
        LinkedHashMap<Integer, String> access = new LinkedHashMap<>(16, 0.75f, true);

        insertion.put(3, "C");
        insertion.put(1, "A");
        insertion.put(2, "B");
        LinkedHashMap<Integer, String> copied = new LinkedHashMap<>(insertion);
        access.putAll(insertion);
        System.out.println("Initial: " + copied); // {3=C, 1=A, 2=B}

        insertion.get(1);
        access.get(1);
        System.out.println("Insertion order: " + insertion.keySet()); // [3, 1, 2]
        System.out.println("Access order: " + access.keySet());       // [3, 2, 1]

        insertion.put(3, "Updated C"); // Existing position stays the same
        access.put(3, "Updated C");    // Existing entry becomes most recent
        System.out.println("After put, insertion order: " + insertion.keySet());
        System.out.println("After put, access order: " + access.keySet());

        sized.put(null, "Java");
        sized.put(1, "Java");
        sized.put(2, null);
        factor.putAll(sized);
        System.out.println("Nulls and repeated values: " + factor);
        LinkedHashMap<Integer, String> planned = LinkedHashMap.newLinkedHashMap(100);
        System.out.println("Initial size for 100 expected entries: " + planned.size()); // 0
    }

    // ==========================================================
    // 2. Java 21 — SequencedMap operations
    // ==========================================================

    private static void sequencedOperations() {
        System.out.println("\nSequencedMap");
        SequencedMap<Integer, String> courses = new LinkedHashMap<>();
        courses.put(2, "Java");
        courses.putFirst(1, "C");
        courses.putLast(3, "SQL");
        System.out.println("First: " + courses.firstEntry()); // 1=C
        System.out.println("Last: " + courses.lastEntry());   // 3=SQL
        System.out.println("Keys: " + courses.sequencedKeySet());
        System.out.println("Values: " + courses.sequencedValues());
        System.out.println("Entries: " + courses.sequencedEntrySet());

        SequencedMap<Integer, String> reverse = courses.reversed();
        System.out.println("Reverse: " + reverse.keySet()); // [3, 2, 1]
        courses.putFirst(2, "Java"); // Move an existing key without duplicating it
        System.out.println("Moved 2: " + courses.keySet()); // [2, 1, 3]
        System.out.println("Same live view: " + reverse.keySet()); // [3, 1, 2]

        System.out.println("Removed last: " + courses.pollLastEntry()); // 3=SQL
        System.out.println("Removed first: " + courses.pollFirstEntry()); // 2=Java
        System.out.println("Remaining: " + courses); // {1=C}
    }

    // ==========================================================
    // 3. Shallow copy and safe traversal
    // ==========================================================

    private record Employee(String name, int salary) {}

    private static void copyAndTraversal() {
        LinkedHashMap<Integer, Employee> staff = new LinkedHashMap<>();
        staff.put(101, new Employee("Rudra", 90000));
        staff.put(102, new Employee("Haya", 85000));
        @SuppressWarnings("unchecked")
        LinkedHashMap<Integer, Employee> copy = (LinkedHashMap<Integer, Employee>) staff.clone();
        copy.remove(102);
        System.out.println("\nSame employee object: " + (staff.get(101) == copy.get(101)));
        for (Map.Entry<Integer, Employee> entry : staff.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().name());
        }
        // Read entry.getValue() directly. get(key) can reorder an access-order map.
        Iterator<Map.Entry<Integer, Employee>> it = copy.entrySet().iterator();
        while (it.hasNext()) System.out.println("Copied: " + it.next());
    }

    // ==========================================================
    // 4. LRU cache — the least recently used entry leaves first
    // ==========================================================

    private static void leastRecentlyUsed() {
        LRUCache<Integer, String> cache = new LRUCache<>(3);
        cache.put(1, "Java");
        cache.put(2, "Python");
        cache.put(3, "Spring");
        System.out.println("\nInitial cache: " + cache.keySet());
        cache.get(1);
        System.out.println("After reading 1: " + cache.keySet()); // [2, 3, 1]
        cache.put(4, "Docker");
        System.out.println("After adding 4: " + cache.keySet());  // [3, 1, 4]
    }

    private static final class LRUCache<K, V> extends LinkedHashMap<K, V> {
        private static final long serialVersionUID = 1L;
        private final int limit;

        LRUCache(int limit) {
            super(16, 0.75f, true); // true enables access order
            if (limit < 1) throw new IllegalArgumentException("limit must be positive");
            this.limit = limit;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > limit;
        }
    }
}
