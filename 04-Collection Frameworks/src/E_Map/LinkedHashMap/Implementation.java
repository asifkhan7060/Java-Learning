package E_Map.LinkedHashMap;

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
         *               Methods Inherited from HashMap
         * ==========================================================
         */

        // LinkedHashMap extends HashMap and implements SequencedMap.
        // Hash table        -> Fast lookup by key, O(1) on average.
        // Doubly linked list -> Remembers the order of the entries.
        // The links require extra memory. Shared writes need coordination.
        // clone() is inherited from HashMap.


        /*
         * ==========================================================
         *             Basic LinkedHashMap Implementation
         * ==========================================================
         */

        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

        students.put(103, "Rudra");
        students.put(101, "Haya");
        students.put(102, "Rudra"); // Duplicate value allowed.

        System.out.println("Insertion Order : " + students); // {103=Rudra, 101=Haya, 102=Rudra}

        students.put(101, "Arman"); // Changes the name. Key 101 stays in the middle.

        System.out.println("After put()     : " + students); // {103=Rudra, 101=Arman, 102=Rudra}

        students.put(null, "Aman");
        students.put(null, "Priya"); // One null key.
        students.put(104, null);
        students.put(105, null);     // Multiple null values.

        System.out.println("After Nulls     : " + students);


        /*
         * ==========================================================
         *                      Constructors (5)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // LinkedHashMap()
        // ---------------------------------------------------------

        LinkedHashMap<Integer, String> map1 = new LinkedHashMap<>();

        map1.put(10, "A");
        map1.put(20, "B");
        map1.put(30, "C");

        System.out.println("\nLinkedHashMap()");
        System.out.println(map1); // {10=A, 20=B, 30=C}


        // ---------------------------------------------------------
        // LinkedHashMap(int initialCapacity)
        // ---------------------------------------------------------

        LinkedHashMap<Integer, String> map2 = new LinkedHashMap<>(32);

        System.out.println("\nLinkedHashMap(int initialCapacity)");
        System.out.println("Initial Size : " + map2.size()); // 0

        map2.put(30, "C");
        map2.put(10, "A");

        System.out.println("After put()  : " + map2); // {30=C, 10=A}


        // ---------------------------------------------------------
        // LinkedHashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        // As in HashMap, the table grows automatically when needed.

        LinkedHashMap<Integer, String> map3 = new LinkedHashMap<>(32, 0.75f);

        map3.putAll(map2);

        System.out.println("\nLinkedHashMap(int initialCapacity, float loadFactor)");
        System.out.println(map3); // {30=C, 10=A}


        // ---------------------------------------------------------
        // LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)
        // ---------------------------------------------------------

        // false -> Insertion order (default).
        // true  -> Access order. A successful get() moves that entry to the end.

        LinkedHashMap<Integer, String> access = new LinkedHashMap<>(16, 0.75f, true);

        access.putAll(map1);

        System.out.println("\nLinkedHashMap(int, float, boolean)");
        System.out.println("Initial Order : " + access.keySet()); // [10, 20, 30]


        // ---------------------------------------------------------
        // LinkedHashMap(Map)
        // ---------------------------------------------------------

        // A new insertion-order map starts with the source's traversal order.

        LinkedHashMap<Integer, String> map5 = new LinkedHashMap<>(map2);

        System.out.println("\nLinkedHashMap(Map)");
        System.out.println("Original : " + map2);

        map5.put(20, "B");

        System.out.println("Copy after put() : " + map5); // {30=C, 10=A, 20=B}
        System.out.println("Original         : " + map2); // {30=C, 10=A}


        // ---------------------------------------------------------
        // LinkedHashMap.newLinkedHashMap(expectedSize) - Java 19+
        // ---------------------------------------------------------

        LinkedHashMap<Integer, String> planned = LinkedHashMap.newLinkedHashMap(100);

        System.out.println("\nExpected Pairs : 100");
        System.out.println("Actual Size    : " + planned.size()); // 0


        /*
         * ==========================================================
         *              Insertion Order vs Access Order
         * ==========================================================
         */

        // Both maps start with the same three pairs. Watch the keys after each read.

        LinkedHashMap<Integer, String> insertion = new LinkedHashMap<>(map1);

        System.out.println("\nBefore get()");
        System.out.println("Insertion Order : " + insertion.keySet()); // [10, 20, 30]
        System.out.println("Access Order    : " + access.keySet());    // [10, 20, 30]

        insertion.get(10);
        access.get(10);

        System.out.println("\nAfter get(10)");
        System.out.println("Insertion Order : " + insertion.keySet()); // [10, 20, 30]
        System.out.println("Access Order    : " + access.keySet());    // [20, 30, 10]

        insertion.get(20);
        access.get(20);

        System.out.println("\nAfter get(20)");
        System.out.println("Insertion Order : " + insertion.keySet()); // [10, 20, 30]
        System.out.println("Access Order    : " + access.keySet());    // [30, 10, 20]

        // Updating an existing key with put() also counts as an access.

        insertion.put(10, "Updated");
        access.put(10, "Updated");

        System.out.println("\nAfter put(10, Updated)");
        System.out.println("Insertion Order : " + insertion.keySet()); // [10, 20, 30]
        System.out.println("Access Order    : " + access.keySet());    // [30, 20, 10]


        // ---------------------------------------------------------
        // Traversing an Access-Order Map
        // ---------------------------------------------------------

        // Use entry.getValue() inside the loop.
        // Calling access.get(key) could move an entry while you are iterating.

        System.out.println("\nUsing entrySet()");

        for (Map.Entry<Integer, String> entry : access.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        /*
         * ==========================================================
         *              SequencedMap Methods - Java 21+
         * ==========================================================
         */

        // Map exposes the common methods. Use SequencedMap for operations at either end.

        SequencedMap<Integer, String> map = new LinkedHashMap<>();

        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");


        // ---------------------------------------------------------
        // putFirst(key, value)
        // ---------------------------------------------------------

        System.out.println("\nBefore putFirst() : " + map);

        map.putFirst(10, "A"); // Adds 10 at the beginning.

        System.out.println("After putFirst()  : " + map); // {10=A, 20=B, 30=C, 40=D}


        // ---------------------------------------------------------
        // putLast(key, value)
        // ---------------------------------------------------------

        System.out.println("\nBefore putLast() : " + map);

        map.putLast(50, "E"); // Adds 50 at the end.

        System.out.println("After putLast()  : " + map); // {10=A, 20=B, 30=C, 40=D, 50=E}


        // ---------------------------------------------------------
        // firstEntry() and lastEntry()
        // ---------------------------------------------------------

        // Read a whole pair without removing it.

        System.out.println("\nFirst Entry : " + map.firstEntry()); // 10=A
        System.out.println("Last Entry  : " + map.lastEntry());  // 50=E
        System.out.println("Map         : " + map);


        // ---------------------------------------------------------
        // sequencedKeySet(), sequencedValues() and sequencedEntrySet()
        // ---------------------------------------------------------

        // These ordered views also let us read from either end.

        SequencedSet<Integer> keys = map.sequencedKeySet();
        SequencedCollection<String> values = map.sequencedValues();
        SequencedSet<Map.Entry<Integer, String>> entries = map.sequencedEntrySet();

        System.out.println("\nKeys        : " + keys);    // [10, 20, 30, 40, 50]
        System.out.println("Values      : " + values);  // [A, B, C, D, E]
        System.out.println("Entries     : " + entries);
        System.out.println("First Key   : " + keys.getFirst()); // 10
        System.out.println("Last Value  : " + values.getLast()); // E


        // ---------------------------------------------------------
        // reversed()
        // ---------------------------------------------------------

        SequencedMap<Integer, String> reverse = map.reversed();

        System.out.println("\nOriginal     : " + map.keySet());     // [10, 20, 30, 40, 50]
        System.out.println("Reverse View : " + reverse.keySet()); // [50, 40, 30, 20, 10]

        // Move an existing key. The size stays the same.

        map.putFirst(30, "C");

        System.out.println("\nAfter moving 30 to the front");
        System.out.println("Original     : " + keys);             // [30, 10, 20, 40, 50]
        System.out.println("Reverse View : " + reverse.keySet()); // [50, 40, 20, 10, 30]

        // The same reverse view shows our change.

        map.putLast(30, "C");

        System.out.println("After moving 30 to the end : " + keys); // [10, 20, 40, 50, 30]


        // ---------------------------------------------------------
        // pollFirstEntry()
        // ---------------------------------------------------------

        System.out.println("\nBefore pollFirstEntry() : " + map);
        System.out.println("Removed Entry           : " + map.pollFirstEntry()); // 10=A
        System.out.println("After pollFirstEntry()  : " + map);


        // ---------------------------------------------------------
        // pollLastEntry()
        // ---------------------------------------------------------

        System.out.println("\nBefore pollLastEntry() : " + map);
        System.out.println("Removed Entry          : " + map.pollLastEntry()); // 30=C
        System.out.println("After pollLastEntry()  : " + map); // {20=B, 40=D, 50=E}

        // On an empty map, both read methods and both poll methods return null.


        /*
         * ==========================================================
         *                   Shallow Copy - clone()
         * ==========================================================
         */

        @SuppressWarnings("unchecked")
        LinkedHashMap<Integer, String> copy = (LinkedHashMap<Integer, String>) map2.clone();

        copy.remove(30);

        System.out.println("\nAfter Modifying the Clone");
        System.out.println("Original : " + map2); // {30=C, 10=A}
        System.out.println("Clone    : " + copy); // {10=A}


        /*
         * ==========================================================
         *              LRU Cache - Least Recently Used
         * ==========================================================
         */

        // Keep only 3 entries. Which entry should leave when we add the fourth?
        // Access order keeps the least recently used entry at the front.

        Map<Integer, String> cache = new LinkedHashMap<>(16, 0.75f, true) {

            // After adding a new entry, Java calls this method.
            // Returning true removes the eldest entry.
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };

        cache.put(10, "A");
        cache.put(20, "B");
        cache.put(30, "C");

        System.out.println("\nOriginal Cache : " + cache); // {10=A, 20=B, 30=C}

        cache.get(10); // We just used 10. Now 20 is at the front.

        System.out.println("After get(10)  : " + cache); // {20=B, 30=C, 10=A}

        cache.put(40, "D"); // Size reaches 4, so removeEldestEntry() removes 20.

        System.out.println("After put(40)  : " + cache); // {30=C, 10=A, 40=D}
        System.out.println("Is 20 present? " + cache.containsKey(20)); // false

        System.out.println("\nLinkedHashMap Implementation Completed.");

    }
}
