package E_Map;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {
        // Run one group at a time while revising. Each starts with fresh data.
        basicOperations();
        missingKeyOrNull();
        updateMethods();
        viewsAndTraversal();
        unmodifiableMaps();
    }

    // ==========================================================
    // 1. Core Map methods
    // ==========================================================

    private static void basicOperations() {
        // A LinkedHashMap makes the printed order easy to follow.
        // All methods in this section belong to the Map interface.
        Map<Integer, String> map = new LinkedHashMap<>();
        System.out.println("1. Insert and replace");
        System.out.println("Old value: " + map.put(1, "Java"));   // null
        map.put(2, "Python");
        map.put(3, "C++");
        System.out.println("Old value: " + map.put(2, "Spring")); // Python

        Map<Integer, String> more = new LinkedHashMap<>();
        more.put(4, "Go");
        more.put(5, "Kotlin");
        map.putAll(more);
        map.putIfAbsent(2, "PHP"); // No change to Spring
        map.putIfAbsent(6, "PHP"); // New mapping
        System.out.println(map);

        System.out.println("Key 1: " + map.get(1));       // Java
        System.out.println("Key 100: " + map.get(100));   // null
        System.out.println(map.getOrDefault(100, "Not found"));
        System.out.println("Has 3: " + map.containsKey(3));        // true
        System.out.println("Has Go: " + map.containsValue("Go")); // true

        System.out.println("Removed: " + map.remove(6));           // PHP
        System.out.println("Match: " + map.remove(5, "Go"));       // false
        System.out.println("Match: " + map.remove(5, "Kotlin"));   // true
        System.out.println("Old value: " + map.replace(1, "Core Java"));
        System.out.println("Replaced: " + map.replace(2, "Spring", "Spring Boot"));

        map.replaceAll((key, value) -> value.toUpperCase(Locale.ROOT));
        System.out.println("After replaceAll: " + map);
        System.out.println("Size: " + map.size()); // 4
        map.clear();
        System.out.println("Empty after clear: " + map.isEmpty()); // true
    }

    // ==========================================================
    // 2. Missing key vs a key mapped to null
    // ==========================================================

    private static void missingKeyOrNull() {
        System.out.println("\n2. Missing key or null value?");
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Spring");
        map.put(2, null);
        for (int key = 1; key <= 3; key++) {
            System.out.printf("key=%d, present=%b, value=%s, default lookup=%s%n",
                    key, map.containsKey(key), map.get(key), map.getOrDefault(key, "NA"));
        }
        // Only key 3 returned the fallback. It still has no mapping.
        map.putIfAbsent(2, "Java");
        System.out.println("After putIfAbsent: " + map.get(2)); // Java
    }

    // ==========================================================
    // 3. compute(), computeIfAbsent(), computeIfPresent() and merge()
    // ==========================================================

    private static void updateMethods() {
        System.out.println("\n3. Updating counts");
        Map<String, Integer> count = new LinkedHashMap<>();
        count.compute("Java", (key, old) -> old == null ? 1 : old + 1);
        count.computeIfAbsent("Java", key -> 99); // Skip existing non-null value
        count.computeIfAbsent("SQL", key -> 1);
        count.computeIfPresent("SQL", (key, old) -> old + 2);
        count.computeIfPresent("Go", (key, old) -> 100); // Missing, so skipped
        System.out.println("After compute methods: " + count); // {Java=1, SQL=3}

        count.merge("Java", 1, Integer::sum); // Existing -> combine
        count.merge("Go", 1, Integer::sum);   // Missing -> insert 1
        System.out.println("After merge: " + count); // {Java=2, SQL=3, Go=1}
        count.compute("Go", (key, old) -> null); // Remove Go
        count.computeIfAbsent("Rust", key -> null); // Leave Rust absent
        System.out.println("After null results: " + count);
    }

    // ==========================================================
    // 4. Backed views and traversal
    // ==========================================================

    private static void viewsAndTraversal() {
        System.out.println("\n4. Traversal");
        Map<Integer, String> courses = new LinkedHashMap<>();
        courses.put(101, "Java");
        courses.put(102, "Python");
        courses.put(103, "Java");

        Set<Integer> keys = courses.keySet();
        Collection<String> values = courses.values();
        Set<Map.Entry<Integer, String>> entries = courses.entrySet();
        System.out.println("Keys: " + keys);
        System.out.println("Values: " + values); // Duplicates are kept
        for (Map.Entry<Integer, String> entry : entries) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        for (Integer id : keys) System.out.println("ID: " + id);
        for (String course : values) System.out.println("Course: " + course);
        courses.forEach((id, name) -> System.out.println(id + " = " + name));
        entries.stream().filter(e -> e.getValue().equals("Java")).forEach(System.out::println);

        // Views reflect later edits and can remove entries from the backing map.
        courses.put(104, "Go");
        System.out.println("Keys after put: " + keys);
        keys.remove(104);
        Iterator<Map.Entry<Integer, String>> it = entries.iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, String> entry = it.next();
            if (entry.getKey() == 101) entry.setValue("Core Java");
            if (entry.getKey() == 102) it.remove();
        }
        System.out.println("After view edits: " + courses); // {101=Core Java, 103=Java}
    }

    // ==========================================================
    // 5. Map.of(), Map.entry(), Map.ofEntries() and Map.copyOf()
    // ==========================================================

    private static void unmodifiableMaps() {
        System.out.println("\n5. Unmodifiable maps");
        Map<Integer, String> fixed = Map.of(1, "Java", 2, "Python");
        Map<Integer, String> entries = Map.ofEntries(Map.entry(1, "Java"), Map.entry(2, "Go"));
        System.out.println("Map.of: " + fixed);
        System.out.println("Map.ofEntries: " + entries);
        // The order of these factory-created maps can vary.

        Map<Integer, String> original = new HashMap<>(fixed);
        Map<Integer, String> snapshot = Map.copyOf(original);
        Map<Integer, String> view = Collections.unmodifiableMap(original);
        original.put(1, "Spring");
        System.out.println("Snapshot: " + snapshot.get(1)); // Java
        System.out.println("Live read-only view: " + view.get(1)); // Spring

        try {
            fixed.put(3, "SQL");
        } catch (UnsupportedOperationException expected) {
            System.out.println("Adding to Map.of() is unsupported.");
        }
        try {
            Map.of(1, "Java", 1, "Go");
        } catch (IllegalArgumentException expected) {
            System.out.println("Map.of() rejects duplicate keys.");
        }
    }
}
