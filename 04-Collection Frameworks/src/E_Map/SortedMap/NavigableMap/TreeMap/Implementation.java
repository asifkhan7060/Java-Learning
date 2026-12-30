package E_Map.SortedMap.NavigableMap.TreeMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *                  Methods Inherited from Map
         * ==========================================================
         */

        /*
            PGUR5C -

            Put     -> put(), putAll(), putIfAbsent()
            Get     -> get(), getOrDefault()
            Update  -> replace(), replaceAll(), compute(), computeIfAbsent(),
                       computeIfPresent(), merge()
            Remove  -> remove(key), remove(key, value)
            Check   -> containsKey(), containsValue()
            Count   -> size(), isEmpty()
            Clear   -> clear()
            Convert -> keySet(), values(), entrySet()
            Compare -> equals(), hashCode()

            E_Map/Implementation.java
            -> Duplicates, Nulls, Traversal, Map.Entry and Static Factory Methods.

            E_Map/LinkedHashMap/Implementation.java
            -> SequencedMap Methods (Java 21+).


            TreeMap Characteristics:

            - Extends AbstractMap and implements NavigableMap.
            - Uses a Red-Black Tree internally.
            - Maintains sorted order of keys.
            - Supports natural and custom ordering.
            - Unique keys and duplicate values.
            - Does not allow null keys by default.
            - Allows multiple null values.
            - put(), get(), remove() -> O(log n).
            - Automatically balances the tree when required.
            - Not synchronized (not thread-safe).

            Internal Working -> Refer to C_Set/Red-Black-Tree.md
        */


        /*
         * ==========================================================
         *                    TreeMap Constructors (4)
         * ==========================================================
         */


        // ---------------------------------------------------------
        // 1. TreeMap()
        // ---------------------------------------------------------

        // Creates an empty TreeMap with natural ordering of keys.

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(103, "Rudra");
        students.put(101, "Haya");
        students.put(102, "Arman");

        System.out.println("TreeMap()");

        System.out.println("Students : " + students); // {101=Haya, 102=Arman, 103=Rudra}
        System.out.println("Keys     : " + students.keySet()); // [101, 102, 103]

        // Insertion Order -> 103, 101, 102
        // Sorted Order    -> 101, 102, 103

        // TreeSet -> Sorts elements.
        // TreeMap -> Sorts keys.


        // ---------------------------------------------------------
        // 2. TreeMap(Comparator c)
        // ---------------------------------------------------------

        // Creates a TreeMap with custom ordering.

        TreeMap<Integer, String> reverse = new TreeMap<>(Comparator.reverseOrder());

        reverse.putAll(students);

        System.out.println("\nTreeMap(Comparator)");

        System.out.println("Ascending  : " + students.keySet()); // [101, 102, 103]
        System.out.println("Descending : " + reverse.keySet());  // [103, 102, 101]


        // ---------------------------------------------------------
        // 3. TreeMap(Map m)
        // ---------------------------------------------------------

        // Copies entries from another Map using natural key ordering.

        Map<Integer, String> general = reverse; // converting to Treemap to normal Map

        TreeMap<Integer, String> copy1 = new TreeMap<>(general);

        System.out.println("\nTreeMap(Map m)");

        System.out.println("Original : " + general.keySet()); // [103, 102, 101]
        System.out.println("Copy     : " + copy1.keySet());   // [101, 102, 103]


        // ---------------------------------------------------------
        // 4. TreeMap(SortedMap m)
        // ---------------------------------------------------------

        // Copies entries and preserves the original sorting order.

        SortedMap<Integer, String> sorted = reverse;

        TreeMap<Integer, String> copy2 = new TreeMap<>(sorted);

        System.out.println("\nTreeMap(SortedMap m)");

        System.out.println("Original : " + sorted.keySet()); // [103, 102, 101]
        System.out.println("Copy     : " + copy2.keySet());  // [103, 102, 101]

        /*
            Remember:

            TreeMap(Map m)       -> Uses natural ordering.
            TreeMap(SortedMap m) -> Preserves original ordering.

            Both examples use the same source object.
            The reference type determines which constructor is called.
        */


        /*
         * ==========================================================
         *                    Null Key and Values
         * ==========================================================
         */


        // ---------------------------------------------------------
        // Case 1 - Natural Ordering
        // ---------------------------------------------------------

        TreeMap<Integer, String> normal = new TreeMap<>();

        normal.put(101, null);
        normal.put(102, null);

        System.out.println("\nNull Values : " + normal); // {101=null, 102=null}

        // normal.put(null, "Aman"); // NullPointerException

        // Natural ordering does not support null keys.


        // ---------------------------------------------------------
        // Case 2 - Custom Ordering using Comparator
        // ---------------------------------------------------------

        Comparator<Integer> nullFirst = Comparator.nullsFirst(Comparator.naturalOrder());

        TreeMap<Integer, String> withNull = new TreeMap<>(nullFirst);

        withNull.put(20, "B");
        withNull.put(10, "A");
        withNull.put(null, "Unknown");

        System.out.println("\nUsing nullsFirst() : " + withNull); // {null=Unknown, 10=A, 20=B}

        // Comparator.nullsFirst() -> Places null before other keys.
        // Comparator.nullsLast()  -> Places null after other keys.


        /*
         * ==========================================================
         *                    SortedMap Methods
         * ==========================================================
         */

        TreeMap<Integer, String> tree = new TreeMap<>();

        tree.put(30, "C");
        tree.put(10, "A");
        tree.put(20, "B");
        tree.put(50, "E");
        tree.put(40, "D");
        tree.put(70, "G");
        tree.put(60, "F");

        SortedMap<Integer, String> ordered = tree;

        System.out.println("\nTreeMap Reference : " + tree); // {10=A, 20=B, 30=C, 40=D, 50=E, 60=F, 70=G}
        System.out.println("SortedMap Reference : " + ordered); // {10=A, 20=B, 30=C, 40=D, 50=E, 60=F, 70=G}

        // The same TreeMap will be used for SortedMap, NavigableMap and SequencedMap examples.


        // ---------------------------------------------------------
        // 1. firstKey() and lastKey()
        // ---------------------------------------------------------

        // Returns the first and last keys.
        // Return Type -> K

        System.out.println("\nFirst Key : " + ordered.firstKey()); // 10
        System.out.println("Last Key  : " + ordered.lastKey());    // 70

        // In natural ascending order:
        // firstKey() -> Smallest key.
        // lastKey()  -> Largest key.


        // ---------------------------------------------------------
        // 2. headMap(toKey)
        // ---------------------------------------------------------

        // Returns entries before the specified key.
        // Excludes the given key.
        // Return Type -> SortedMap<K, V>

        SortedMap<Integer, String> head = ordered.headMap(40);

        System.out.println("\nheadMap(40) : " + head); // {10=A, 20=B, 30=C}

        // key < 40


        // ---------------------------------------------------------
        // 3. tailMap(fromKey)
        // ---------------------------------------------------------

        // Returns entries from the specified key onwards.
        // Includes the given key.
        // Return Type -> SortedMap<K, V>

        SortedMap<Integer, String> tail = ordered.tailMap(40);

        System.out.println("tailMap(40) : " + tail); // {40=D, 50=E, 60=F, 70=G}

        // key >= 40


        // ---------------------------------------------------------
        // 4. subMap(fromKey, toKey)
        // ---------------------------------------------------------

        // Returns entries within the specified range.
        // Includes starting key and excludes ending key.
        // Return Type -> SortedMap<K, V>

        SortedMap<Integer, String> sub = ordered.subMap(20, 60);

        System.out.println("subMap(20, 60) : " + sub); // {20=B, 30=C, 40=D, 50=E}

        // 20 <= key < 60


        // ---------------------------------------------------------
        // 5. comparator()
        // ---------------------------------------------------------

        // Returns the Comparator used for sorting.
        // Returns null if natural ordering is used.

        System.out.println("\nNatural Ordering : " + ordered.comparator());          // null
        System.out.println("Custom Comparator Present? " + (reverse.comparator() != null)); // true


        /*
         * ==========================================================
         *                    NavigableMap Methods
         * ==========================================================
         */

        NavigableMap<Integer, String> nav = tree;

        System.out.println("\nOriginal Map : " + nav); // {10=A, 20=B, 30=C, 40=D, 50=E, 60=F, 70=G}

        // ---------------------------------------------------------
        // 1. lowerKey() and lowerEntry()
        // ---------------------------------------------------------

        // Greatest key strictly smaller than the given key (<).

        System.out.println("\nlowerKey(40)   : " + nav.lowerKey(40));   // 30
        System.out.println("lowerEntry(40) : " + nav.lowerEntry(40)); // 30=C
        System.out.println("lowerKey(35)   : " + nav.lowerKey(35));   // 30


        // ---------------------------------------------------------
        // 2. floorKey() and floorEntry()
        // ---------------------------------------------------------

        // Greatest key smaller than or equal to the given key (<=).

        System.out.println("\nfloorKey(40)   : " + nav.floorKey(40));   // 40
        System.out.println("floorEntry(40) : " + nav.floorEntry(40)); // 40=D
        System.out.println("floorKey(35)   : " + nav.floorKey(35));   // 30


        // ---------------------------------------------------------
        // 3. ceilingKey() and ceilingEntry()
        // ---------------------------------------------------------

        // Smallest key greater than or equal to the given key (>=).

        System.out.println("\nceilingKey(40)   : " + nav.ceilingKey(40));   // 40
        System.out.println("ceilingEntry(40) : " + nav.ceilingEntry(40)); // 40=D
        System.out.println("ceilingKey(35)   : " + nav.ceilingKey(35));   // 40


        // ---------------------------------------------------------
        // 4. higherKey() and higherEntry()
        // ---------------------------------------------------------

        // Smallest key strictly greater than the given key (>).

        System.out.println("\nhigherKey(40)   : " + nav.higherKey(40));   // 50
        System.out.println("higherEntry(40) : " + nav.higherEntry(40)); // 50=E
        System.out.println("higherKey(35)   : " + nav.higherKey(35));   // 40


        // What happens if no matching key exists?

        System.out.println("\nBelow 10 : " + nav.lowerKey(10));    // null
        System.out.println("Above 70 : " + nav.higherEntry(70)); // null


        // ---------------------------------------------------------
        // 5. headMap(toKey, inclusive)
        // ---------------------------------------------------------

        // Same as SortedMap, with additional boundary control.

        // true  -> Include the given key.
        // false -> Exclude the given key.

        // Return Type -> NavigableMap<K, V>

        System.out.println("\nheadMap(40, true)  : " + nav.headMap(40, true));  // {10=A, 20=B, 30=C, 40=D}
        System.out.println("headMap(40, false) : " + nav.headMap(40, false)); // {10=A, 20=B, 30=C}


        // ---------------------------------------------------------
        // 6. tailMap(fromKey, inclusive)
        // ---------------------------------------------------------

        System.out.println("\ntailMap(40, true)  : " + nav.tailMap(40, true));  // {40=D, 50=E, 60=F, 70=G}
        System.out.println("tailMap(40, false) : " + nav.tailMap(40, false)); // {50=E, 60=F, 70=G}


        // ---------------------------------------------------------
        // 7. subMap(fromKey, fromInclusive, toKey, toInclusive)
        // ---------------------------------------------------------

        NavigableMap<Integer, String> range = nav.subMap(20, true, 60, false);

        System.out.println("\nsubMap(20, true, 60, false) : " + range); // {20=B, 30=C, 40=D, 50=E}

        // 20 -> Included
        // 60 -> Excluded


        // ---------------------------------------------------------
        // Range Methods Return Backed Views
        // ---------------------------------------------------------

        // Changes made through the range also affect the original Map.

        System.out.println("\nBefore Change : " + tree.get(30)); // C

        range.put(30, "Updated");

        System.out.println("After Change  : " + tree.get(30)); // Updated

        // range.put(60, "F");
        // IllegalArgumentException because 60 is outside the allowed range.

        range.put(30, "C"); // Restore the original value.


        // ---------------------------------------------------------
        // 8. descendingMap()
        // ---------------------------------------------------------

        // Returns a reverse-order view of the Map.
        // Return Type -> NavigableMap<K, V>

        NavigableMap<Integer, String> descending = nav.descendingMap();

        System.out.println("\nOriginal Map   : " + nav);        // {10=A, 20=B, 30=C, 40=D, 50=E, 60=F, 70=G}
        System.out.println("Descending Map : " + descending); // {70=G, 60=F, 50=E, 40=D, 30=C, 20=B, 10=A}


        // ---------------------------------------------------------
        // 9. navigableKeySet() and descendingKeySet()
        // ---------------------------------------------------------

        // Returns keys as a NavigableSet.
        // Return Type -> NavigableSet<K>

        NavigableSet<Integer> keys = nav.navigableKeySet();

        NavigableSet<Integer> reverseKeys = nav.descendingKeySet();

        System.out.println("\nAscending Keys  : " + keys);        // [10, 20, 30, 40, 50, 60, 70]
        System.out.println("Descending Keys : " + reverseKeys); // [70, 60, 50, 40, 30, 20, 10]


        // Since the return type is NavigableSet,
        // we can directly use NavigableSet methods.

        System.out.println("lower(40)   : " + keys.lower(40));   // 30
        System.out.println("floor(40)   : " + keys.floor(40));   // 40
        System.out.println("ceiling(40) : " + keys.ceiling(40)); // 40
        System.out.println("higher(40)  : " + keys.higher(40));  // 50


        /*
         * ==========================================================
         *              SequencedMap Methods - Java 21+
         * ==========================================================
         */

        // Already covered in LinkedHashMap/Implementation.java.
        // Here, the position of entries depends on sorted key order.

        SequencedMap<Integer, String> sequence = tree;

        System.out.println("\nFirst Entry : " + sequence.firstEntry()); // 10=A
        System.out.println("Last Entry  : " + sequence.lastEntry());  // 70=G

        System.out.println("Reversed : " + sequence.reversed());           // {70=G, 60=F, 50=E, 40=D, 30=C, 20=B, 10=A}
        System.out.println("Keys     : " + sequence.sequencedKeySet());    // [10, 20, 30, 40, 50, 60, 70]
        System.out.println("Values   : " + sequence.sequencedValues());    // [A, B, C, D, E, F, G]
        System.out.println("Entries  : " + sequence.sequencedEntrySet()); // [10=A, 20=B, 30=C, 40=D, 50=E, 60=F, 70=G]


        // ---------------------------------------------------------
        // Are putFirst() and putLast() supported in TreeMap?
        // ---------------------------------------------------------

        // sequence.putFirst(80, "H"); // UnsupportedOperationException
        // sequence.putLast(5, "Z");   // UnsupportedOperationException

        // TreeMap automatically determines the position of entries
        // based on natural ordering or a Comparator.

        // We cannot manually decide their positions.


        // ---------------------------------------------------------
        // Can we modify entries returned by firstEntry()?
        // ---------------------------------------------------------

        Map.Entry<Integer, String> first = tree.firstEntry();

        System.out.println("\nFirst Entry : " + first); // 10=A

        // first.setValue("Updated"); // UnsupportedOperationException

        // Navigation methods return unmodifiable entry snapshots.
        // Use tree.put() or tree.replace() to update the original Map.


        /*
         * ==========================================================
         *                   TreeMap-Specific Method
         * ==========================================================
         */


        // ---------------------------------------------------------
        // 1. clone() - Shallow Copy
        // ---------------------------------------------------------

        // Same concept as HashMap and LinkedHashMap.
        // clone() returns Object, so typecasting is required here.

        @SuppressWarnings("unchecked")
        TreeMap<Integer, String> copy = (TreeMap<Integer, String>) tree.clone();

        System.out.println("\nOriginal : " + tree); // {10=A, 20=B, 30=C, 40=D, 50=E, 60=F, 70=G}
        System.out.println("Clone    : " + copy); // {10=A, 20=B, 30=C, 40=D, 50=E, 60=F, 70=G}


        // ---------------------------------------------------------
        // pollFirstEntry() and pollLastEntry()
        // ---------------------------------------------------------

        // Removes and returns the first and last entries.

        System.out.println("\nRemoved First : " + copy.pollFirstEntry()); // 10=A
        System.out.println("Removed Last  : " + copy.pollLastEntry());  // 70=G

        System.out.println("After Removal : " + copy); // {20=B, 30=C, 40=D, 50=E, 60=F}
        System.out.println("Original Map  : " + tree); // {10=A, 20=B, 30=C, 40=D, 50=E, 60=F, 70=G}

        // Removing entries from the clone does not affect the original Map.


        /*
         * ==========================================================
         *                Behaviour of an Empty TreeMap
         * ==========================================================
         */

        TreeMap<Integer, String> empty = new TreeMap<>();

        // empty.firstKey(); // NoSuchElementException
        // empty.lastKey();  // NoSuchElementException

        System.out.println("\nfirstEntry()     : " + empty.firstEntry());     // null
        System.out.println("lastEntry()      : " + empty.lastEntry());      // null
        System.out.println("pollFirstEntry() : " + empty.pollFirstEntry()); // null
        System.out.println("pollLastEntry()  : " + empty.pollLastEntry());  // null


        System.out.println("\nTreeMap Implementation Completed.");

    }
}