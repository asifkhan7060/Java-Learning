package E_Map.SortedMap.NavigableMap.TreeMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {
        constructorsAndComparators();
        rangesAndNavigation();
        sequencedOperations();
        gradeLookup();
    }

    // ==========================================================
    // 1. TreeMap constructors, duplicates and comparison
    // ==========================================================

    private static void constructorsAndComparators() {
        TreeMap<Integer, String> natural = new TreeMap<>();
        natural.put(30, "C");
        natural.put(10, "A");
        natural.put(20, "B");
        System.out.println("Natural: " + natural);
        System.out.println("Natural comparator: " + natural.comparator()); // null

        TreeMap<Integer, String> reverse = new TreeMap<>(Comparator.reverseOrder());
        reverse.putAll(natural);
        System.out.println("Reverse: " + reverse.keySet()); // [30, 20, 10]

        // The declared type selects the constructor overload.
        Map<Integer, String> general = reverse;
        SortedMap<Integer, String> sorted = reverse;
        TreeMap<Integer, String> fromMap = new TreeMap<>(general);
        TreeMap<Integer, String> fromSorted = new TreeMap<>(sorted);
        System.out.println("Map copy: " + fromMap.keySet());       // [10, 20, 30]
        System.out.println("SortedMap copy: " + fromSorted.keySet()); // [30, 20, 10]

        natural.put(10, "B"); // Replace the value, retaining key 10
        natural.put(40, null);
        System.out.println("Duplicates and null value: " + natural);
        try {
            natural.put(null, "Unknown");
        } catch (NullPointerException expected) {
            System.out.println("Natural ordering rejects null keys.");
        }
        TreeMap<Integer, String> nullable = new TreeMap<>(Comparator.nullsFirst(Integer::compare));
        nullable.put(null, "Unknown");
        nullable.put(10, "A");
        System.out.println("Null-friendly comparator: " + nullable);

        // Compare by length only. Distinct strings of equal length compare as zero.
        TreeMap<String, Integer> lengthOnly = new TreeMap<>(Comparator.comparingInt(String::length));
        lengthOnly.put("Java", 1);
        lengthOnly.put("Rust", 2);
        System.out.println("Length only, size: " + lengthOnly.size()); // 1
        TreeMap<String, Integer> precise = new TreeMap<>(
                Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        precise.put("Java", 1);
        precise.put("Rust", 2);
        System.out.println("With a tie-breaker: " + precise); // {Java=1, Rust=2}
    }

    // ==========================================================
    // 2. SortedMap ranges and NavigableMap neighbors
    // ==========================================================

    private static void rangesAndNavigation() {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");
        map.put(50, "E");
        System.out.println("\nOriginal: " + map);
        SortedMap<Integer, String> ordered = map;
        System.out.println("First and last: " + ordered.firstKey() + ", " + ordered.lastKey());
        System.out.println("headMap(30): " + ordered.headMap(30));
        System.out.println("tailMap(30): " + ordered.tailMap(30));
        System.out.println("subMap(20, 40): " + ordered.subMap(20, 40));

        NavigableMap<Integer, String> nav = map;
        System.out.println("Include 30: " + nav.headMap(30, true));
        System.out.println("Exclude 30: " + nav.tailMap(30, false));
        NavigableMap<Integer, String> range = nav.subMap(20, true, 40, true);
        System.out.println("Inclusive range: " + range);
        range.put(30, "Updated");
        System.out.println("Backing value: " + map.get(30)); // Updated
        try {
            range.put(50, "Outside");
        } catch (IllegalArgumentException expected) {
            System.out.println("50 falls outside the view.");
        }

        for (int k : new int[]{30, 25}) {
            System.out.printf("Around %d: lower=%d floor=%d ceiling=%d higher=%d%n",
                    k, nav.lowerKey(k), nav.floorKey(k), nav.ceilingKey(k), nav.higherKey(k));
            System.out.println("Entries: " + nav.lowerEntry(k) + ", " + nav.floorEntry(k)
                    + ", " + nav.ceilingEntry(k) + ", " + nav.higherEntry(k));
        }
        System.out.println("Lower than 10: " + nav.lowerKey(10)); // null
        System.out.println("Descending map: " + nav.descendingMap());
        System.out.println("Keys: " + nav.navigableKeySet());
        System.out.println("Reverse keys: " + nav.descendingKeySet());

        @SuppressWarnings("unchecked")
        TreeMap<Integer, String> clone = (TreeMap<Integer, String>) map.clone();
        System.out.println("Removed first: " + clone.pollFirstEntry());
        System.out.println("Removed last: " + clone.pollLastEntry());
        System.out.println("Clone: " + clone);
        System.out.println("Original size: " + map.size()); // 5
        map.forEach((k, v) -> System.out.println(k + " -> " + v));
        map.entrySet().stream().filter(e -> e.getKey() > 30).forEach(System.out::println);
    }

    // ==========================================================
    // 3. Java 21 — sorted order determines the positions
    // ==========================================================

    private static void sequencedOperations() {
        SequencedMap<Integer, String> map = new TreeMap<>();
        System.out.println("\nEmpty firstEntry: " + map.firstEntry()); // null
        map.put(2, "B");
        map.put(1, "A");
        System.out.println("End entries: " + map.firstEntry() + ", " + map.lastEntry());
        System.out.println("Reversed: " + map.reversed());
        try {
            map.putFirst(3, "C");
        } catch (UnsupportedOperationException expected) {
            // TreeMap also rejects putLast().
            System.out.println("TreeMap places keys by comparison.");
        }
    }

    // 4. floorEntry() finds the highest cutoff at or below the score.
    private static void gradeLookup() {
        NavigableMap<Integer, String> grades = new TreeMap<>();
        grades.put(0, "F");
        grades.put(40, "Pass");
        grades.put(60, "First");
        grades.put(75, "Distinction");
        System.out.println("Grade for 72: " + grades.floorEntry(72)); // 60=First
        System.out.println("Grade for 75: " + grades.floorEntry(75)); // 75=Distinction
    }
}
