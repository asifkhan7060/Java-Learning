package E_Map.ConcurrentMap.ConcurrentHashMap;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BinaryOperator;

public class Implementation {

    public static void main(String[] args) {
        constructorsAndTypes();
        basicOperations();
        keySets();
        weaklyConsistentTraversal();

        // Optional second pass. These are useful for larger shared maps.
        ConcurrentHashMap<Integer, String> courses = new ConcurrentHashMap<>();
        courses.put(1, "Java");
        courses.put(2, "Python");
        courses.put(3, "Spring");
        searchAndReduce(courses);
        primitiveReductions(courses);
    }

    // ==========================================================
    // 1. Constructors, capacity and reference types
    // ==========================================================

    private static void constructorsAndTypes() {
        ConcurrentHashMap<Integer, String> empty = new ConcurrentHashMap<>();
        ConcurrentHashMap<Integer, String> sized = new ConcurrentHashMap<>(100);
        ConcurrentHashMap<Integer, String> ratio = new ConcurrentHashMap<>(64, 0.75f);
        ConcurrentHashMap<Integer, String> hint = new ConcurrentHashMap<>(64, 0.75f, 4);
        ConcurrentHashMap<Integer, String> copy = new ConcurrentHashMap<>(Map.of(1, "Java"));

        System.out.println("Initial entries: " + List.of(empty.size(), sized.size(),
                ratio.size(), hint.size(), copy.size())); // [0, 0, 0, 0, 1]
        // The concurrency level is a sizing hint. It does not start four threads.
        ConcurrentHashMap<Integer, Integer> growing = new ConcurrentHashMap<>(2);
        for (int i = 1; i <= 20; i++) growing.put(i, i * 10);
        System.out.println("Beyond initial size: " + growing.size()); // 20

        Map<Integer, String> general = copy;
        ConcurrentMap<Integer, String> shared = copy;
        general.put(2, "Python");
        shared.putIfAbsent(3, "Go");
        // The class exposes mappingCount() as a long. During writes it is an estimate.
        System.out.println("Mappings: " + copy.mappingCount()); // 3
    }

    // ==========================================================
    // 2. Duplicate keys, null restrictions and per-key updates
    // ==========================================================

    private record Employee(String name, int salary) {}

    private static void basicOperations() {
        ConcurrentHashMap<Integer, Employee> staff = new ConcurrentHashMap<>();
        staff.put(101, new Employee("Rudra", 90000));
        staff.put(102, new Employee("Haya", 85000));
        staff.put(103, staff.get(101)); // Duplicate values are valid
        staff.put(101, new Employee("Rudra", 92000));
        staff.forEach((id, person) -> System.out.println(id + " -> " + person));
        try {
            staff.put(null, staff.get(101));
        } catch (NullPointerException expected) {
            System.out.println("Null keys are rejected.");
        }
        try {
            staff.put(104, null);
        } catch (NullPointerException expected) {
            System.out.println("Null values are rejected.");
        }

        ConcurrentHashMap<Integer, Integer> scores = new ConcurrentHashMap<>();
        scores.computeIfAbsent(1, k -> 100);
        scores.compute(1, (k, v) -> v + 50);
        scores.computeIfPresent(1, (k, v) -> v * 2);
        scores.merge(1, 5, Integer::sum);
        System.out.println("Score: " + scores.get(1)); // 305
        scores.replaceAll((key, score) -> score + 1);
        System.out.println("After replaceAll: " + scores.get(1)); // 306
    }

    // ==========================================================
    // 3. Concurrent sets vs backed key views
    // ==========================================================

    private static void keySets() {
        Set<String> languages = ConcurrentHashMap.newKeySet();
        languages.add("Java");
        System.out.println("\nNew key? " + languages.add("Java")); // false
        Set<Integer> numbers = ConcurrentHashMap.newKeySet(100);
        numbers.addAll(List.of(10, 20, 30));
        System.out.println("Unique numbers: " + numbers.size());

        ConcurrentHashMap<String, Integer> scores = new ConcurrentHashMap<>();
        Set<String> players = scores.keySet(100);
        players.add("Haya");
        players.add("Rudra");
        System.out.println("Default score: " + scores.get("Haya")); // 100
        System.out.println("Team total: " + scores.reduceValues(1L, Integer::sum)); // 200
        scores.keySet().remove("Haya");
        System.out.println("Haya present? " + scores.containsKey("Haya")); // false
        // keySet() without a default supports removal but cannot add a new key.
    }

    // ==========================================================
    // 4. The iterator may see the new entry. Its order can vary.
    // ==========================================================

    private static void weaklyConsistentTraversal() {
        ConcurrentHashMap<Integer, String> languages = new ConcurrentHashMap<>();
        languages.put(1, "Java");
        languages.put(2, "Python");
        languages.put(3, "Spring");
        Iterator<Map.Entry<Integer, String>> it = languages.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, String> entry = it.next();
            if (entry.getKey() == 2) languages.put(4, "Go");
            System.out.println("Iterator saw " + entry);
        }
        System.out.println("After traversal: " + languages.get(4)); // Go
    }

    // ==========================================================
    // 5. Bulk operations on mappings, keys, values and entries
    // ==========================================================

    private static void searchAndReduce(ConcurrentHashMap<Integer, String> map) {
        long threshold = 1L; // Permit parallel work. Long.MAX_VALUE would force sequential work.
        map.forEach(threshold, (k, v) -> System.out.println(k + " -> " + v));
        map.forEachKey(threshold, key -> System.out.println("Key: " + key));
        map.forEachValue(threshold, value -> System.out.println("Value: " + value));
        map.forEachEntry(threshold, e -> System.out.println("Entry: " + e));

        // A search callback returns null to skip a candidate.
        String language = map.search(threshold, (k, v) -> v.equals("Python") ? v : null);
        Integer key = map.searchKeys(threshold, k -> k == 2 ? k : null);
        String value = map.searchValues(threshold, v -> v.startsWith("J") ? v : null);
        Map.Entry<Integer, String> entry = map.searchEntries(threshold, e -> e.getKey() == 3 ? e : null);
        System.out.println("Search: " + language + ", " + key + ", " + value + ", " + entry);

        // Combining partial answers must not depend on iteration order.
        Integer letters = map.reduce(threshold, (k, v) -> v.length(), Integer::sum);
        Integer keySum = map.reduceKeys(threshold, Integer::sum);
        String lastWord = map.reduceValues(threshold, BinaryOperator.maxBy(Comparator.naturalOrder()));
        Integer maxKey = map.reduceEntries(threshold, Map.Entry::getKey, Integer::max);
        System.out.println("Letter count: " + letters);    // 16
        System.out.println("Key sum: " + keySum);          // 6
        System.out.println("Last alphabetically: " + lastWord); // Spring
        System.out.println("Max key: " + maxKey);          // 3
    }

    // 6. Optional reference — primitive results avoid boxing the partial sums.
    private static void primitiveReductions(ConcurrentHashMap<Integer, String> map) {
        long t = 1L;
        // Zero is the identity for addition. A sum of lengths is not an average.
        System.out.println("All mappings");
        System.out.println(map.reduceToInt(t, (k, v) -> v.length(), 0, Integer::sum));
        System.out.println(map.reduceToLong(t, (k, v) -> k, 0L, Long::sum));
        System.out.println(map.reduceToDouble(t, (k, v) -> v.length(), 0.0, Double::sum));

        System.out.println("Key sums");
        System.out.println(map.reduceKeysToInt(t, Integer::intValue, 0, Integer::sum));
        System.out.println(map.reduceKeysToLong(t, Integer::longValue, 0L, Long::sum));
        System.out.println(map.reduceKeysToDouble(t, Integer::doubleValue, 0.0, Double::sum));

        System.out.println("Value lengths");
        System.out.println(map.reduceValuesToInt(t, String::length, 0, Integer::sum));
        System.out.println(map.reduceValuesToLong(t, String::length, 0L, Long::sum));
        System.out.println(map.reduceValuesToDouble(t, String::length, 0.0, Double::sum));

        System.out.println("Entry key sums");
        System.out.println(map.reduceEntriesToInt(t, Map.Entry::getKey, 0, Integer::sum));
        System.out.println(map.reduceEntriesToLong(t, e -> e.getKey(), 0L, Long::sum));
        System.out.println(map.reduceEntriesToDouble(t, e -> e.getKey(), 0.0, Double::sum));
    }
}
