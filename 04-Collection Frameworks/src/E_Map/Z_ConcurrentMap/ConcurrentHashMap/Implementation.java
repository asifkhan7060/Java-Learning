package E_Map.Z_ConcurrentMap.ConcurrentHashMap;

import java.util.*;
import java.util.concurrent.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *                 Methods Inherited from Map
         * ==========================================================
         */

        // Already implemented in E_Map/Implementation.java (PGUR5C).
        //
        // Put     -> put(), putAll(), putIfAbsent()
        // Get     -> get(), getOrDefault()
        // Update  -> replace(), replaceAll(), compute(), computeIfAbsent(),
        //            computeIfPresent(), merge()
        // Remove  -> remove(key), remove(key, value)
        // Check   -> containsKey(), containsValue()
        // Count   -> size(), isEmpty()
        // Clear   -> clear()
        // Convert -> keySet(), values(), entrySet() return views
        // Compare -> equals(), hashCode()
        //
        // Traversal -> forEach()


        /*
         * ==========================================================
         *            Methods Inherited from ConcurrentMap
         * ==========================================================
         */

        // See Z_ConcurrentMap/Implementation.java for the two-worker example.
        // putIfAbsent(), replace() and remove(key, value) combine checking and updating.
        // In ConcurrentHashMap, compute() and merge() are also atomic for a single key.


        /*
         * ==========================================================
         *           Basic ConcurrentHashMap Implementation
         * ==========================================================
         */

        ConcurrentHashMap<Integer, String> students = new ConcurrentHashMap<>();

        students.put(101, "Rudra");
        students.put(102, "Haya");
        students.put(103, "Rudra"); // Duplicate values allowed.

        System.out.println("Before put() : " + students);

        students.put(101, "Arman"); // Replaces the value at key 101.

        System.out.println("After put()  : " + students);
        System.out.println("Size         : " + students.size());   // 3
        System.out.println("Missing Key  : " + students.get(104)); // null

        // students.put(null, "Aman"); // NullPointerException
        // students.put(104, null);    // NullPointerException

        // The order can vary. Reads usually proceed without locking the whole table.
        // An empty bucket can be filled using compare-and-set (CAS).
        // Updates in an occupied bucket may use synchronization.
        // The map protects its operations. Mutable values may need their own protection.


        /*
         * ==========================================================
         *                      Constructors (5)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // ConcurrentHashMap()
        // ---------------------------------------------------------

        ConcurrentHashMap<Integer, String> map1 = new ConcurrentHashMap<>();

        map1.put(10, "A");
        map1.put(20, "B");
        map1.put(30, "C");

        System.out.println("\nConcurrentHashMap()");
        System.out.println(map1);


        // ---------------------------------------------------------
        // ConcurrentHashMap(int initialCapacity)
        // ---------------------------------------------------------

        ConcurrentHashMap<Integer, String> map2 = new ConcurrentHashMap<>(2);

        System.out.println("\nConcurrentHashMap(int initialCapacity)");
        System.out.println("Before putAll() : " + map2);

        map2.putAll(map1);

        System.out.println("After putAll()  : " + map2);
        System.out.println("Size            : " + map2.size()); // 3, it can grow beyond 2.


        // ---------------------------------------------------------
        // ConcurrentHashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        ConcurrentHashMap<Integer, String> map3 = new ConcurrentHashMap<>(64, 0.75f);

        map3.put(10, "A");

        System.out.println("\nConcurrentHashMap(int, float)");
        System.out.println(map3); // {10=A}

        // The load factor helps Java choose the initial table size.


        // ---------------------------------------------------------
        // ConcurrentHashMap(int initialCapacity, float loadFactor, int concurrencyLevel)
        // ---------------------------------------------------------

        ConcurrentHashMap<Integer, String> map4 = new ConcurrentHashMap<>(64, 0.75f, 4);

        map4.put(20, "B");

        System.out.println("\nConcurrentHashMap(int, float, int)");
        System.out.println(map4); // {20=B}

        // In modern Java, 4 is a sizing hint. No worker threads are created here.


        // ---------------------------------------------------------
        // ConcurrentHashMap(Map)
        // ---------------------------------------------------------

        ConcurrentHashMap<Integer, String> map5 = new ConcurrentHashMap<>(map1);

        map5.remove(10);

        System.out.println("\nConcurrentHashMap(Map)");
        System.out.println("Original : " + map1); // Still has 10.
        System.out.println("Copy     : " + map5); // Keys 20 and 30.


        /*
         * ==========================================================
         *             ConcurrentHashMap Specific Methods
         * ==========================================================
         */

        // ---------------------------------------------------------
        // mappingCount()
        // ---------------------------------------------------------

        // The same object can be accessed through different reference types.

        Map<Integer, String> general = map1;
        ConcurrentMap<Integer, String> shared = map1;

        general.put(40, "D");
        shared.putIfAbsent(50, "E");

        // general.mappingCount(); // Compile-time error. Map does not declare this method.
        // shared.mappingCount();  // ConcurrentMap does not declare it either.

        long count = map1.mappingCount();

        System.out.println("\nsize()         : " + map1.size()); // int  -> 5
        System.out.println("mappingCount() : " + count);       // long -> 5

        // While other threads are writing, the count is an estimate.


        // ---------------------------------------------------------
        // newKeySet()
        // ---------------------------------------------------------

        // Creates a separate thread-safe Set. Use it when you only need unique keys.

        Set<String> languages = ConcurrentHashMap.newKeySet();

        languages.add("Java");
        languages.add("SQL");

        System.out.println("\nAdded Java again? " + languages.add("Java")); // false
        System.out.println("Languages : " + languages);


        // ---------------------------------------------------------
        // newKeySet(int initialCapacity)
        // ---------------------------------------------------------

        Set<Integer> numbers = ConcurrentHashMap.newKeySet(100);

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("\nNumbers : " + numbers);
        System.out.println("Size    : " + numbers.size()); // 3


        // ---------------------------------------------------------
        // keySet(defaultValue)
        // ---------------------------------------------------------

        // Unlike newKeySet(), this Set belongs to an existing map.

        ConcurrentHashMap<String, Integer> scores = new ConcurrentHashMap<>();

        Set<String> players = scores.keySet(100);

        System.out.println("\nBefore players.add() : " + scores); // {}

        players.add("Haya");
        players.add("Rudra");

        System.out.println("After players.add()  : " + scores);
        System.out.println("Haya's Score         : " + scores.get("Haya")); // 100
        System.out.println("Team Total           : " + scores.reduceValues(1L, Integer::sum)); // 200

        // keySet() without a default value can remove a key.
        // scores.keySet().add("Ali"); // UnsupportedOperationException

        scores.keySet().remove("Haya");

        System.out.println("After Removing Haya  : " + scores); // {Rudra=100}


        /*
         * ==========================================================
         *                 Weakly Consistent Iterator
         * ==========================================================
         */

        // While reading, insert a new entry into this map.

        Iterator<Map.Entry<Integer, String>> iterator = students.entrySet().iterator();

        System.out.println("\nBefore Traversal : " + students);

        while (iterator.hasNext()) {

            Map.Entry<Integer, String> entry = iterator.next();

            System.out.println("Iterator Saw : " + entry);

            if (entry.getKey() == 102) {
                students.put(104, "Ali");
            }
        }

        System.out.println("After Traversal  : " + students);
        System.out.println("Student 104      : " + students.get(104)); // Ali

        // The iterator may or may not show Ali. This change alone will not cause
        // ConcurrentModificationException. The iterator has no frozen snapshot.


        /*
         * ==========================================================
         *               Learn Later - Bulk Operations
         * ==========================================================
         */

        // Use the same three entries for each example below.
        // Key -> roll number, value -> marks.

        ConcurrentHashMap<Integer, Integer> marks = new ConcurrentHashMap<>();

        marks.put(10, 80);
        marks.put(20, 60);
        marks.put(30, 90);

        System.out.println("\nOriginal Marks : " + marks);

        // Long.MAX_VALUE requests sequential work.
        // 1L allows Java to split the work for parallel processing.
        // A tiny example like this one might run on a single thread.

        long threshold = 1L;


        // ---------------------------------------------------------
        // forEach(threshold, action)
        // ---------------------------------------------------------

        // Notice what each version gives the function.

        System.out.println("\nUsing forEach()");
        marks.forEach(threshold, (roll, score) -> System.out.println(roll + " -> " + score));

        System.out.println("\nUsing forEachKey()");
        marks.forEachKey(threshold, roll -> System.out.println("Roll No. : " + roll));

        System.out.println("\nUsing forEachValue()");
        marks.forEachValue(threshold, score -> System.out.println("Marks : " + score));

        System.out.println("\nUsing forEachEntry()");
        marks.forEachEntry(threshold, entry -> System.out.println("Pair : " + entry));


        // ---------------------------------------------------------
        // search(threshold, function)
        // ---------------------------------------------------------

        // Find a student who scored 90. Return null to skip an entry.
        // If several answers match, a parallel search can return any of them.

        Integer topper = marks.search(threshold, (roll, score) -> {
            if (score == 90) {
                return roll;
            }
            return null;
        });

        System.out.println("\nWho scored 90? " + topper); // 30

        // Read "condition ? answer : null" as "if it matches, return the answer, else skip".

        Integer key = marks.searchKeys(threshold, roll -> roll == 20 ? roll : null);
        Integer value = marks.searchValues(threshold, score -> score > 95 ? score : null);

        Map.Entry<Integer, Integer> pair = marks.searchEntries(threshold,
                entry -> entry.getValue() == 80 ? entry : null);

        System.out.println("searchKeys()    : " + key);   // 20
        System.out.println("searchValues()  : " + value); // null, nobody scored above 95.
        System.out.println("searchEntries() : " + pair);  // 10=80


        // ---------------------------------------------------------
        // reduce(threshold, transform, combine)
        // ---------------------------------------------------------

        // Step 1 -> Take the score from each pair.
        // Step 2 -> Add the scores. 80 + 60 + 90 = 230.
        // Addition works in any grouping and in any order.

        Integer total = marks.reduce(threshold, (roll, score) -> score, Integer::sum);

        System.out.println("\nTotal Marks : " + total); // 230

        Integer rollSum = marks.reduceKeys(threshold, Integer::sum);
        Integer bestScore = marks.reduceValues(threshold, Integer::max);
        Integer lowestScore = marks.reduceEntries(threshold, entry -> entry.getValue(), Integer::min);

        System.out.println("Sum of Keys   : " + rollSum);     // 10 + 20 + 30 = 60
        System.out.println("Highest Marks : " + bestScore);   // 90
        System.out.println("Lowest Marks  : " + lowestScore); // 60


        /*
         * ==========================================================
         *             Learn Later - Primitive Reductions
         * ==========================================================
         */

        // The ending tells you which primitive type you receive.
        // Start at zero for a sum. Adding zero keeps the answer unchanged.
        // Each version below uses the same data so you can compare the results.


        // ---------------------------------------------------------
        // Using the key and value
        // ---------------------------------------------------------

        int totalInt = marks.reduceToInt(threshold, (roll, score) -> score, 0, Integer::sum);
        long totalLong = marks.reduceToLong(threshold, (roll, score) -> score, 0L, Long::sum);
        double totalDouble = marks.reduceToDouble(threshold, (roll, score) -> score, 0.0, Double::sum);

        System.out.println("\nreduceToInt()    : " + totalInt);    // 230
        System.out.println("reduceToLong()   : " + totalLong);   // 230
        System.out.println("reduceToDouble() : " + totalDouble); // 230.0


        // ---------------------------------------------------------
        // Using only keys
        // ---------------------------------------------------------

        int keysInt = marks.reduceKeysToInt(threshold, roll -> roll, 0, Integer::sum);
        long keysLong = marks.reduceKeysToLong(threshold, roll -> roll, 0L, Long::sum);
        double keysDouble = marks.reduceKeysToDouble(threshold, roll -> roll, 0.0, Double::sum);

        System.out.println("\nreduceKeysToInt()    : " + keysInt);    // 60
        System.out.println("reduceKeysToLong()   : " + keysLong);   // 60
        System.out.println("reduceKeysToDouble() : " + keysDouble); // 60.0


        // ---------------------------------------------------------
        // Using only values
        // ---------------------------------------------------------

        int valuesInt = marks.reduceValuesToInt(threshold, score -> score, 0, Integer::sum);
        long valuesLong = marks.reduceValuesToLong(threshold, score -> score, 0L, Long::sum);
        double valuesDouble = marks.reduceValuesToDouble(threshold, score -> score, 0.0, Double::sum);

        System.out.println("\nreduceValuesToInt()    : " + valuesInt);    // 230
        System.out.println("reduceValuesToLong()   : " + valuesLong);   // 230
        System.out.println("reduceValuesToDouble() : " + valuesDouble); // 230.0


        // ---------------------------------------------------------
        // Using entries
        // ---------------------------------------------------------

        int entriesInt = marks.reduceEntriesToInt(threshold, entry -> entry.getValue(), 0, Integer::sum);
        long entriesLong = marks.reduceEntriesToLong(threshold, entry -> entry.getValue(), 0L, Long::sum);
        double entriesDouble = marks.reduceEntriesToDouble(threshold, entry -> entry.getValue(), 0.0, Double::sum);

        System.out.println("\nreduceEntriesToInt()    : " + entriesInt);    // 230
        System.out.println("reduceEntriesToLong()   : " + entriesLong);   // 230
        System.out.println("reduceEntriesToDouble() : " + entriesDouble); // 230.0

        System.out.println("\nConcurrentHashMap Implementation Completed.");

    }
}
