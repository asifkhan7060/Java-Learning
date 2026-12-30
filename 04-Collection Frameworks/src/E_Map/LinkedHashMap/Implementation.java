package E_Map.LinkedHashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *              Methods Inherited from Map and HashMap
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

            E_Map/HashMap/Implementation.java
            -> Capacity, Load Factor, Resizing, clone() and Custom Classes.


            LinkedHashMap Characteristics:

            - Extends HashMap and implements SequencedMap (Java 21+).
            - Uses Hash Table + Doubly Linked List internally.
            - Maintains insertion order by default.
            - Supports access order when configured.
            - Unique keys and duplicate values.
            - One null key and multiple null values.
            - put(), get(), remove() -> O(1) on average.
            - Traversal -> O(n).
            - Automatically resizes when required.
            - Requires extra memory to maintain order.
            - Not synchronized (not thread-safe).

            Internal Working:

            Hash Table         -> Fast insertion, retrieval and removal.
            Doubly Linked List -> Maintains the order of entries.
        */


        /*
         * ==========================================================
         *                LinkedHashMap Constructors (5)
         * ==========================================================
         */


        // ---------------------------------------------------------
        // 1. LinkedHashMap()
        // ---------------------------------------------------------

        // Creates an empty LinkedHashMap with default settings.

        // Default Initial Capacity = 16
        // Default Load Factor      = 0.75
        // Default Threshold        = 16 x 0.75 = 12
        // Default Access Order     = false (Insertion Order)

        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

        students.put(103, "Rudra");
        students.put(101, "Haya");
        students.put(102, "Arman");

        System.out.println("LinkedHashMap()");

        System.out.println("Students : " + students); // {103=Rudra, 101=Haya, 102=Arman}

        System.out.println("Keys : " + students.keySet()); // [103, 101, 102]

        // Keys maintain their insertion order even though they were inserted in an unsorted sequence.


        // What happens if we update an existing key?

        students.put(101, "Aman");

        System.out.println("\nAfter Updating 101 : " + students); // {103=Rudra, 101=Aman, 102=Arman}

        // Only the value changes.
        // The position of key 101 remains unchanged.


        // ---------------------------------------------------------
        // 2. LinkedHashMap(int initialCapacity)
        // ---------------------------------------------------------

        // Creates a LinkedHashMap with the specified initial capacity.

        LinkedHashMap<Integer, String> batch = new LinkedHashMap<>(32);

        System.out.println("\nLinkedHashMap(int initialCapacity)");

        System.out.println("Initial Size : " + batch.size()); // 0

        batch.put(30, "C");
        batch.put(10, "A");

        System.out.println("Current Size : " + batch.size()); // 2
        System.out.println("Batch        : " + batch);        // {30=C, 10=A}

        // Initial Capacity = 32
        // Load Factor      = 0.75
        // Threshold        = 32 x 0.75 = 24


        // ---------------------------------------------------------
        // 3. LinkedHashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        // Creates a LinkedHashMap with custom capacity and load factor.

        LinkedHashMap<Integer, String> grades = new LinkedHashMap<>(4, 0.75f);

        grades.put(30, "C");
        grades.put(10, "A");
        grades.put(20, "B");

        System.out.println("\nLinkedHashMap(int initialCapacity, float loadFactor)");

        System.out.println("Before Resize : " + grades); // {30=C, 10=A, 20=B}

        grades.put(40, "D");

        System.out.println("After Resize  : " + grades); // {30=C, 10=A, 20=B, 40=D}

        // Threshold = 4 x 0.75 = 3

        // Adding the fourth distinct key triggers resizing.
        // Insertion order is maintained even after resizing.


        // ---------------------------------------------------------
        // 4. LinkedHashMap(int initialCapacity, float loadFactor,
        //                  boolean accessOrder)
        // ---------------------------------------------------------

        // Allows us to choose between Insertion Order and Access Order.

        // false -> Insertion Order (Default)
        // true  -> Access Order

        LinkedHashMap<Integer, String> access =
                new LinkedHashMap<>(16, 0.75f, true);

        access.put(10, "A");
        access.put(20, "B");
        access.put(30, "C");

        System.out.println("\nLinkedHashMap(int, float, boolean)");

        System.out.println("Before get() : " + access.keySet()); // [10, 20, 30]

        access.get(10);

        System.out.println("After get()  : " + access.keySet()); // [20, 30, 10]

        // Since accessOrder is true, accessing key 10 moves its entry to the end.


        // ---------------------------------------------------------
        // 5. LinkedHashMap(Map m)
        // ---------------------------------------------------------

        // Creates a new LinkedHashMap by copying another Map in its current iteration order.

        LinkedHashMap<Integer, String> batchCopy = new LinkedHashMap<>(batch);

        System.out.println("\nLinkedHashMap(Map m)");

        System.out.println("Original : " + batch); // {30=C, 10=A}

        System.out.println("Copy     : " + batchCopy); // {30=C, 10=A}

        batchCopy.put(20, "B");

        System.out.println("\nAfter Adding 20 to Copy");

        System.out.println("Original : " + batch); // {30=C, 10=A}

        System.out.println("Copy     : " + batchCopy); // {30=C, 10=A, 20=B}

        // Creates a shallow copy.
        // The new Map uses insertion order by default.


        /*
         * ==========================================================
         *              Insertion Order vs Access Order
         * ==========================================================
         */

        /*
            Insertion Order (false)
            -> Maintains the order in which entries were inserted.

            Access Order (true)
            -> Moves the most recently accessed entry to the end.
        */

        LinkedHashMap<Integer, String> insertionOrder = new LinkedHashMap<>();

        LinkedHashMap<Integer, String> accessOrder = new LinkedHashMap<>(16, 0.75f, true);

        insertionOrder.put(10, "A");
        insertionOrder.put(20, "B");
        insertionOrder.put(30, "C");

        accessOrder.putAll(insertionOrder);

        System.out.println();
        System.out.println("InsertionOrder: "+insertionOrder.keySet());
        System.out.println("AccessOrder: "+accessOrder.keySet());

        // ---------------------------------------------------------
        // Updating an Existing Key
        // ---------------------------------------------------------

        insertionOrder.put(10, "Updated");
        accessOrder.put(10, "Updated");

        System.out.println("After put(10, Updated)");

        System.out.println("Insertion Order : " + insertionOrder.keySet()); // [10, 20, 30]

        System.out.println("Access Order    : " + accessOrder.keySet()); // [20, 30, 10]

        // Updating an existing key using put() also counts as an access.


        // ---------------------------------------------------------
        // Traversal of an Access-Order Map
        // ---------------------------------------------------------

        System.out.println("\nTraversal of Access-Order Map");

        for (Map.Entry<Integer, String> entry : accessOrder.entrySet()) {

            System.out.println(entry.getKey() + " = " + entry.getValue());

        }

        // Note: Use entry.getKey() & entry.getValue() during traversal.
        // Calling accessOrder.get(key) may change the order and cause ConcurrentModificationException.


        /*
         * ==========================================================
         *              SequencedMap Methods - Java 21+
         * ==========================================================
         */

        /*
            putFirst()          -> Insert or move to the beginning.
            putLast()           -> Insert or move to the end.

            firstEntry()        -> Read first entry.
            lastEntry()         -> Read last entry.

            pollFirstEntry()    -> Remove and return first entry.
            pollLastEntry()     -> Remove and return last entry.

            sequencedKeySet()   -> Ordered view of keys.
            sequencedValues()   -> Ordered view of values.
            sequencedEntrySet() -> Ordered view of entries.

            reversed()          -> Reverse-order view.
        */

        SequencedMap<Integer, String> map = new LinkedHashMap<>();

        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");

        System.out.println("\nOriginal Map : " + map); // {20=B, 30=C, 40=D}


        // ---------------------------------------------------------
        // 1. putFirst(key, value)
        // ---------------------------------------------------------

        // Inserts an entry at the beginning.
        // Returns the previous value or null.

        System.out.println("\nBefore putFirst() : " + map);

        String firstResult = map.putFirst(10, "A");

        System.out.println("Returned Value    : " + firstResult); // null

        System.out.println("After putFirst()  : " + map); // {10=A, 20=B, 30=C, 40=D}


        // ---------------------------------------------------------
        // 2. putLast(key, value)
        // ---------------------------------------------------------

        // Inserts an entry at the end.
        // Returns the previous value or null.

        System.out.println("\nBefore putLast() : " + map);

        String lastResult = map.putLast(50, "E");

        System.out.println("Returned Value   : " + lastResult); // null

        System.out.println("After putLast()  : " + map); // {10=A, 20=B, 30=C, 40=D, 50=E}


        // ---------------------------------------------------------
        // 3. firstEntry() and lastEntry()
        // ---------------------------------------------------------

        // Returns the first or last key-value pair without removing it.

        System.out.println("\nFirst Entry : " + map.firstEntry()); // 10=A

        System.out.println("Last Entry  : " + map.lastEntry()); // 50=E

        System.out.println("Map         : " + map); // {10=A, 20=B, 30=C, 40=D, 50=E}

        // Returns null if the Map is empty.


        // ---------------------------------------------------------
        // 4. sequencedKeySet(), sequencedValues(), sequencedEntrySet()
        // ---------------------------------------------------------

        // Similar to keySet(), values() and entrySet().
        // Additionally supports sequenced operations.

        SequencedSet<Integer> keys = map.sequencedKeySet();

        SequencedCollection<String> values = map.sequencedValues();

        SequencedSet<Map.Entry<Integer, String>> entries = map.sequencedEntrySet();

        System.out.println("\nKeys    : " + keys); // [10, 20, 30, 40, 50]

        System.out.println("Values  : " + values); // [A, B, C, D, E]

        System.out.println("Entries : " + entries); // [10=A, 20=B, 30=C, 40=D, 50=E]


        // Accessing first and last elements directly.

        System.out.println("\nFirst Key   : " + keys.getFirst());    // 10
        System.out.println("Last Key    : " + keys.getLast());     // 50

        System.out.println("First Value : " + values.getFirst()); // A
        System.out.println("Last Value  : " + values.getLast());  // E

        System.out.println("First Entry : " + entries.getFirst()); // 10=A
        System.out.println("Last Entry  : " + entries.getLast());  // 50=E


        // ---------------------------------------------------------
        // 5. reversed()
        // ---------------------------------------------------------

        // Returns a reverse-order view of the original Map.
        // Return Type -> SequencedMap<K, V>

        SequencedMap<Integer, String> reverse = map.reversed();

        System.out.println("\nOriginal Map : " + map); // {10=A, 20=B, 30=C, 40=D, 50=E}

        System.out.println("Reverse View : " + reverse); // {50=E, 40=D, 30=C, 20=B, 10=A}

        // reversed() returns a backed view.
        // Changes in the original Map are reflected in the reverse view.


        // ---------------------------------------------------------
        // 6. pollFirstEntry()
        // ---------------------------------------------------------

        // Removes and returns the first key-value pair.
        // Return Type -> Map.Entry<K, V>

        System.out.println("\nBefore pollFirstEntry() : " + map);

        System.out.println("Removed Entry           : " + map.pollFirstEntry()); // 10=A

        System.out.println("After pollFirstEntry()  : " + map); // {20=B, 40=D, 50=E, 30=C}


        // ---------------------------------------------------------
        // 7. pollLastEntry()
        // ---------------------------------------------------------

        // Removes and returns the last key-value pair.
        // Return Type -> Map.Entry<K, V>

        System.out.println("\nBefore pollLastEntry() : " + map);

        System.out.println("Removed Entry          : " + map.pollLastEntry()); // 30=C

        System.out.println("After pollLastEntry()  : " + map); // {20=B, 40=D, 50=E}

        // Both poll methods return null if the Map is empty.


        /*
         * ==========================================================
         *              LinkedHashMap-Specific Methods
         * ==========================================================
         */

        // 1. newLinkedHashMap()
        // 2. removeEldestEntry()


        // ---------------------------------------------------------
        // 1. LinkedHashMap.newLinkedHashMap(int numMappings) - Java 19+
        // ---------------------------------------------------------

        // Static method that creates a LinkedHashMap based on the expected number of key-value pairs.

        LinkedHashMap<Integer, String> planned = LinkedHashMap.newLinkedHashMap(100);

        System.out.println("\nLinkedHashMap.newLinkedHashMap()");

        System.out.println("Actual Size : " + planned.size()); // 0

        // Same concept as HashMap.newHashMap(100).
        // Java calculates the suitable initial capacity automatically.


        // ---------------------------------------------------------
        // 2. removeEldestEntry() - LRU(Least Recently Used) Cache
        // ---------------------------------------------------------

        /*
            removeEldestEntry() is a protected method.

            - Called automatically after inserting a new entry.
            - Returns false by default.
            - Can be overridden to limit the maximum Map size.
        */


        // Example -> Create an LRU Cache with maximum 3 entries.

        Map<Integer, String> cache = new LinkedHashMap<>(16, 0.75f, true) {

            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };

        // true       -> Enables Access Order.
        // size() > 3 -> Removes the eldest entry when size exceeds 3.


        cache.put(10, "A");
        cache.put(20, "B");
        cache.put(30, "C");

        System.out.println("\nOriginal Cache : " + cache); // {10=A, 20=B, 30=C}

        cache.get(10);

        System.out.println("After get(10)  : " + cache); // {20=B, 30=C, 10=A}

        // Key 10 moves to the end because it was recently accessed.
        // Key 20 is now the least recently used entry.

        cache.put(40, "D");

        System.out.println("After put(40)  : " + cache); // {30=C, 10=A, 40=D}

        // Adding 40 temporarily increases the size to 4.
        // removeEldestEntry() returns true.
        // Therefore, key 20 is automatically removed.

        // Remember: Access Order + Size-Based Removal = LRU Cache


        System.out.println("\nLinkedHashMap Implementation Completed.");

    }
}