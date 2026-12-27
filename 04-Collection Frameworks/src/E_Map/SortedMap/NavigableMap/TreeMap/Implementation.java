package E_Map.SortedMap.NavigableMap.TreeMap;

import java.util.*;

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
         *       Methods Inherited from Ordered Map Interfaces
         * ==========================================================
         */

        // SequencedMap -> firstEntry(), lastEntry(), pollFirstEntry(),
        //                 pollLastEntry(), reversed() and ordered views.
        // SortedMap    -> firstKey(), lastKey(), headMap(), tailMap(),
        //                 subMap() and comparator().
        // NavigableMap -> lower, floor, ceiling and higher for keys and entries,
        //                 reverse views and ranges with boundary control.


        /*
         * ==========================================================
         *                Basic TreeMap Implementation
         * ==========================================================
         */

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(103, "Rudra");
        students.put(101, "Haya");
        students.put(102, "Rudra"); // Duplicate value allowed.

        System.out.println("TreeMap : " + students); // {101=Haya, 102=Rudra, 103=Rudra}

        // We inserted 103 first. Why did 101 appear first?
        // TreeMap sorts the keys. TreeSet sorts the elements.

        students.put(102, "Arman"); // Same key, new name.
        students.put(104, null);
        students.put(105, null);    // Multiple null values allowed.

        // students.put(null, "Aman"); // NullPointerException with natural ordering.

        System.out.println("After put() : " + students);
        System.out.println("Size        : " + students.size()); // 5

        // The keys must be mutually comparable.
        // TreeMap uses a self-balancing red-black tree. See C_Set/Red-Black-Tree.md.
        // put(), get() and remove() take O(log n) time. Shared writes need coordination.


        /*
         * ==========================================================
         *                      Constructors (4)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // TreeMap()
        // ---------------------------------------------------------

        // Integer implements Comparable, so natural order is ascending.

        TreeMap<Integer, String> map1 = new TreeMap<>();

        map1.put(30, "C");
        map1.put(10, "A");
        map1.put(20, "B");

        System.out.println("\nTreeMap()");
        System.out.println(map1); // {10=A, 20=B, 30=C}


        // ---------------------------------------------------------
        // TreeMap(Comparator)
        // ---------------------------------------------------------

        // Choose a different order when creating the map.

        TreeMap<Integer, String> map2 = new TreeMap<>(Comparator.reverseOrder());

        map2.putAll(map1);

        System.out.println("\nTreeMap(Comparator)");
        System.out.println(map2); // {30=C, 20=B, 10=A}


        // ---------------------------------------------------------
        // TreeMap(Map)
        // ---------------------------------------------------------

        // The declared type of the argument decides which constructor Java calls.

        Map<Integer, String> general = map2;
        TreeMap<Integer, String> map3 = new TreeMap<>(general);

        System.out.println("\nTreeMap(Map)");
        System.out.println("Source : " + general.keySet()); // [30, 20, 10]
        System.out.println("Copy   : " + map3.keySet());    // [10, 20, 30] natural order


        // ---------------------------------------------------------
        // TreeMap(SortedMap)
        // ---------------------------------------------------------

        // Same source object. This time the constructor keeps the source's ordering.

        SortedMap<Integer, String> sorted = map2;
        TreeMap<Integer, String> map4 = new TreeMap<>(sorted);

        System.out.println("\nTreeMap(SortedMap)");
        System.out.println("Source : " + sorted.keySet()); // [30, 20, 10]
        System.out.println("Copy   : " + map4.keySet());   // [30, 20, 10]


        /*
         * ==========================================================
         *              Custom Ordering with Comparator
         * ==========================================================
         */

        // ---------------------------------------------------------
        // What if two different keys compare as equal?
        // ---------------------------------------------------------

        // Compare the lengths of the words. Both Java and Rust have 4 letters.

        Comparator<String> byLength = Comparator.comparingInt(String::length);

        TreeMap<String, Integer> words = new TreeMap<>(byLength);

        words.put("Java", 10);
        words.put("Rust", 20); // The comparison returns 0, so the value is replaced.

        System.out.println("\nBy Length Only : " + words);        // {Java=20}
        System.out.println("Size           : " + words.size()); // 1

        // If lengths match, compare the actual words alphabetically.

        Comparator<String> byLengthThenName = byLength.thenComparing(Comparator.naturalOrder());

        TreeMap<String, Integer> differentWords = new TreeMap<>(byLengthThenName);

        differentWords.put("Java", 10);
        differentWords.put("Rust", 20);

        System.out.println("By Length and Name : " + differentWords); // {Java=10, Rust=20}


        // ---------------------------------------------------------
        // Can a TreeMap accept a null key?
        // ---------------------------------------------------------

        // Only if we give it an ordering that can handle null.

        Comparator<Integer> nullFirst = Comparator.nullsFirst(Comparator.naturalOrder());

        TreeMap<Integer, String> withNull = new TreeMap<>(nullFirst);

        withNull.put(10, "A");
        withNull.put(null, "Unknown");

        System.out.println("\nUsing nullsFirst() : " + withNull); // {null=Unknown, 10=A}


        /*
         * ==========================================================
         *                     SortedMap Methods
         * ==========================================================
         */

        TreeMap<Integer, String> tree = new TreeMap<>();

        tree.put(30, "C");
        tree.put(10, "A");
        tree.put(20, "B");
        tree.put(40, "D");
        tree.put(50, "E");

        SortedMap<Integer, String> ordered = tree;

        System.out.println("\nOriginal TreeMap : " + ordered); // {10=A, 20=B, 30=C, 40=D, 50=E}


        // ---------------------------------------------------------
        // firstKey() and lastKey()
        // ---------------------------------------------------------

        // In ascending order these are the smallest and largest keys.

        System.out.println("\nFirst Key : " + ordered.firstKey()); // 10
        System.out.println("Last Key  : " + ordered.lastKey());  // 50


        // ---------------------------------------------------------
        // headMap(toKey)
        // ---------------------------------------------------------

        // Before 30. Excludes 30.

        SortedMap<Integer, String> head = ordered.headMap(30);

        System.out.println("\nheadMap(30) : " + head); // {10=A, 20=B}


        // ---------------------------------------------------------
        // tailMap(fromKey)
        // ---------------------------------------------------------

        // From 30 onwards. Includes 30.

        SortedMap<Integer, String> tail = ordered.tailMap(30);

        System.out.println("\ntailMap(30) : " + tail); // {30=C, 40=D, 50=E}


        // ---------------------------------------------------------
        // subMap(fromKey, toKey)
        // ---------------------------------------------------------

        // From 20 inclusive to 40 exclusive -> 20 <= key < 40.

        SortedMap<Integer, String> sub = ordered.subMap(20, 40);

        System.out.println("\nsubMap(20, 40) : " + sub); // {20=B, 30=C}


        // ---------------------------------------------------------
        // comparator()
        // ---------------------------------------------------------

        // Returns null for natural ordering. Otherwise it returns the comparator.

        System.out.println("\nNatural Order Comparator : " + ordered.comparator()); // null
        System.out.println("Custom Comparator Present? " + (map2.comparator() != null)); // true


        /*
         * ==========================================================
         *                    NavigableMap Methods
         * ==========================================================
         */

        // Continue with the same tree and add two more pairs.

        NavigableMap<Integer, String> nav = tree;

        nav.put(60, "F");
        nav.put(70, "G");

        System.out.println("\nKeys   : " + nav.keySet()); // [10, 20, 30, 40, 50, 60, 70]
        System.out.println("Values : " + nav.values()); // [A, B, C, D, E, F, G]

        // A Key method returns only the number. An Entry method returns the pair.
        // Compare an existing key (40) with a missing key (35).


        // ---------------------------------------------------------
        // lowerKey() and lowerEntry()
        // ---------------------------------------------------------

        // Greatest key strictly below the search key (<).

        System.out.println("\nlowerKey(40)   : " + nav.lowerKey(40));   // 30
        System.out.println("lowerEntry(40) : " + nav.lowerEntry(40)); // 30=C
        System.out.println("lowerKey(35)   : " + nav.lowerKey(35));   // 30


        // ---------------------------------------------------------
        // floorKey() and floorEntry()
        // ---------------------------------------------------------

        // Greatest key at or below the search key (<=).

        System.out.println("\nfloorKey(40)   : " + nav.floorKey(40));   // 40
        System.out.println("floorEntry(40) : " + nav.floorEntry(40)); // 40=D
        System.out.println("floorKey(35)   : " + nav.floorKey(35));   // 30


        // ---------------------------------------------------------
        // ceilingKey() and ceilingEntry()
        // ---------------------------------------------------------

        // Smallest key at or above the search key (>=).

        System.out.println("\nceilingKey(40)   : " + nav.ceilingKey(40));   // 40
        System.out.println("ceilingEntry(40) : " + nav.ceilingEntry(40)); // 40=D
        System.out.println("ceilingKey(35)   : " + nav.ceilingKey(35));   // 40


        // ---------------------------------------------------------
        // higherKey() and higherEntry()
        // ---------------------------------------------------------

        // Smallest key strictly above the search key (>).

        System.out.println("\nhigherKey(40)   : " + nav.higherKey(40));   // 50
        System.out.println("higherEntry(40) : " + nav.higherEntry(40)); // 50=E
        System.out.println("higherKey(35)   : " + nav.higherKey(35));   // 40

        // If there is no matching neighbor, Java returns null.

        System.out.println("\nBelow 10 : " + nav.lowerKey(10));    // null
        System.out.println("Above 70 : " + nav.higherEntry(70)); // null


        // ---------------------------------------------------------
        // headMap(toKey, inclusive)
        // ---------------------------------------------------------

        // true includes the boundary. false excludes it.

        System.out.println("\nheadMap(40, true)  : " + nav.headMap(40, true));  // 10, 20, 30, 40
        System.out.println("headMap(40, false) : " + nav.headMap(40, false)); // 10, 20, 30


        // ---------------------------------------------------------
        // tailMap(fromKey, inclusive)
        // ---------------------------------------------------------

        System.out.println("\ntailMap(40, true)  : " + nav.tailMap(40, true));  // 40, 50, 60, 70
        System.out.println("tailMap(40, false) : " + nav.tailMap(40, false)); // 50, 60, 70


        // ---------------------------------------------------------
        // subMap(fromKey, fromInclusive, toKey, toInclusive)
        // ---------------------------------------------------------

        NavigableMap<Integer, String> range = nav.subMap(20, true, 60, false);

        System.out.println("\nRange : " + range); // {20=B, 30=C, 40=D, 50=E}

        // The range is a live view. Change a value inside the range.

        System.out.println("Before Change in Range : " + tree.get(30)); // C

        range.put(30, "Updated");

        System.out.println("After Change in Range  : " + tree.get(30)); // Updated

        // range.put(60, "F"); // IllegalArgumentException. The upper boundary is excluded.
        range.put(30, "C");    // Restore C for the next examples.


        // ---------------------------------------------------------
        // descendingMap()
        // ---------------------------------------------------------

        NavigableMap<Integer, String> descending = nav.descendingMap();

        System.out.println("\nOriginal        : " + nav);
        System.out.println("Descending View : " + descending); // Starts at 70=G.


        // ---------------------------------------------------------
        // navigableKeySet() and descendingKeySet()
        // ---------------------------------------------------------

        NavigableSet<Integer> keys = nav.navigableKeySet();
        NavigableSet<Integer> reverseKeys = nav.descendingKeySet();

        System.out.println("\nAscending Keys  : " + keys);        // [10, 20, 30, 40, 50, 60, 70]
        System.out.println("Descending Keys : " + reverseKeys); // [70, 60, 50, 40, 30, 20, 10]

        // This is the NavigableSet you studied with TreeSet.
        System.out.println("Floor of 35     : " + keys.floor(35)); // 30


        /*
         * ==========================================================
         *              SequencedMap Methods - Java 21+
         * ==========================================================
         */

        SequencedMap<Integer, String> sequence = tree;

        System.out.println("\nReversed : " + sequence.reversed());
        System.out.println("Keys     : " + sequence.sequencedKeySet());
        System.out.println("Values   : " + sequence.sequencedValues());
        System.out.println("Entries  : " + sequence.sequencedEntrySet());

        // Key order decides the position. Both calls below throw UnsupportedOperationException.
        // sequence.putFirst(80, "H");
        // sequence.putLast(5, "Z");


        // ---------------------------------------------------------
        // firstEntry() and lastEntry()
        // ---------------------------------------------------------

        System.out.println("\nFirst Entry : " + nav.firstEntry()); // 10=A
        System.out.println("Last Entry  : " + nav.lastEntry());  // 70=G

        // These methods return read-only snapshots. Use tree.put() to update the map.


        /*
         * ==========================================================
         *             TreeMap Specific Method - clone()
         * ==========================================================
         */

        // clone() returns Object. Make a shallow copy so the polls leave tree intact.

        @SuppressWarnings("unchecked")
        TreeMap<Integer, String> copy = (TreeMap<Integer, String>) tree.clone();

        System.out.println("\nOriginal : " + tree);
        System.out.println("Clone    : " + copy);


        // ---------------------------------------------------------
        // pollFirstEntry()
        // ---------------------------------------------------------

        System.out.println("\nBefore pollFirstEntry() : " + copy);
        System.out.println("Removed Entry           : " + copy.pollFirstEntry()); // 10=A
        System.out.println("After pollFirstEntry()  : " + copy);


        // ---------------------------------------------------------
        // pollLastEntry()
        // ---------------------------------------------------------

        System.out.println("\nBefore pollLastEntry() : " + copy);
        System.out.println("Removed Entry          : " + copy.pollLastEntry()); // 70=G
        System.out.println("After pollLastEntry()  : " + copy);
        System.out.println("Original TreeMap       : " + tree); // Still contains all 7 pairs.


        /*
         * ==========================================================
         *             What Happens on an Empty TreeMap?
         * ==========================================================
         */

        TreeMap<Integer, String> empty = new TreeMap<>();

        // empty.firstKey(); // NoSuchElementException
        // empty.lastKey();  // NoSuchElementException

        System.out.println("\nfirstEntry()     : " + empty.firstEntry());     // null
        System.out.println("lastEntry()      : " + empty.lastEntry());      // null
        System.out.println("pollFirstEntry() : " + empty.pollFirstEntry()); // null
        System.out.println("pollLastEntry()  : " + empty.pollLastEntry());  // null


        /*
         * ==========================================================
         *      DSA Practice - Finding the Nearest Grade Cutoff
         * ==========================================================
         */

        // Store the minimum marks required for each grade.

        NavigableMap<Integer, String> grades = new TreeMap<>();

        grades.put(0, "F");
        grades.put(40, "Pass");
        grades.put(60, "First");
        grades.put(75, "Distinction");

        // For 72 marks, the highest cutoff we reached is 60.
        // For 75 marks, floorEntry() includes the exact match.

        System.out.println("\nCutoffs      : " + grades);
        System.out.println("For 72 Marks : " + grades.floorEntry(72)); // 60=First
        System.out.println("For 75 Marks : " + grades.floorEntry(75)); // 75=Distinction

        System.out.println("\nTreeMap Implementation Completed.");

    }
}
