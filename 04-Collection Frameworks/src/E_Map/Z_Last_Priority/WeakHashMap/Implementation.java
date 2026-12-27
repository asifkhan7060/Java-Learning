package E_Map.Z_Last_Priority.WeakHashMap;

import java.util.*;
import java.lang.ref.WeakReference;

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
         *              Basic WeakHashMap Implementation
         * ==========================================================
         */

        // WeakHashMap compares ordinary keys using equality, just like HashMap.
        // What changes is how long the map can keep a key alive.

        WeakHashMap<Integer, String> students = new WeakHashMap<>();

        students.put(101, "Rudra");
        students.put(102, "Rudra"); // Duplicate value allowed.

        System.out.println("Before put() : " + students);

        students.put(101, "Arman"); // Same key, updated value.
        students.put(null, "Unknown");
        students.put(103, null);
        students.put(104, null);

        System.out.println("After put()     : " + students);
        System.out.println("Has Null Key?   " + students.containsKey(null));   // true
        System.out.println("Has Null Value? " + students.containsValue(null)); // true

        // The order can vary. Coordinate shared writes between threads.
        // These small Integer keys are cached. For the garbage collection
        // example below we will create a fresh object instead.


        // ---------------------------------------------------------
        // Using For Each
        // ---------------------------------------------------------

        System.out.println("\nRoll Number and Name");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        /*
         * ==========================================================
         *                      Constructors (4)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // WeakHashMap()
        // ---------------------------------------------------------

        WeakHashMap<Integer, String> map1 = new WeakHashMap<>();

        map1.put(10, "A");
        map1.put(20, "B");
        map1.put(30, "C");

        System.out.println("\nWeakHashMap()");
        System.out.println(map1);


        // ---------------------------------------------------------
        // WeakHashMap(int initialCapacity)
        // ---------------------------------------------------------

        WeakHashMap<Integer, String> map2 = new WeakHashMap<>(32);

        System.out.println("\nWeakHashMap(int initialCapacity)");
        System.out.println("Initial Size : " + map2.size()); // 0

        map2.put(10, "A");

        System.out.println("After put()  : " + map2);


        // ---------------------------------------------------------
        // WeakHashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        WeakHashMap<Integer, String> map3 = new WeakHashMap<>(32, 0.75f);

        map3.putAll(map1);

        System.out.println("\nWeakHashMap(int, float)");
        System.out.println("Size : " + map3.size()); // 3

        // Capacity and load factor control the table's growth.
        // They cannot tell us when a key might be collected.


        // ---------------------------------------------------------
        // WeakHashMap(Map)
        // ---------------------------------------------------------

        WeakHashMap<Integer, String> map4 = new WeakHashMap<>(map1);

        System.out.println("\nWeakHashMap(Map)");
        System.out.println("Original : " + map1);
        System.out.println("Copy     : " + map4);

        map4.remove(20);

        System.out.println("\nAfter Removing 20 from the Copy");
        System.out.println("Original : " + map1); // Still contains 20.
        System.out.println("Copy     : " + map4); // Only 10 and 30.

        // WeakHashMap has no public clone() method. Use the copy constructor.
        // The new map also holds weak references to the keys.


        /*
         * ==========================================================
         *           Shallow Copy with a List as the Value
         * ==========================================================
         */

        WeakHashMap<Integer, List<String>> original = new WeakHashMap<>();

        original.put(101, new ArrayList<>());
        original.get(101).add("Java");

        WeakHashMap<Integer, List<String>> copy = new WeakHashMap<>(original);

        System.out.println("\nBefore Changing the List : " + original.get(101)); // [Java]

        copy.get(101).add("SQL");

        System.out.println("Original List : " + original.get(101)); // [Java, SQL]
        System.out.println("Copied List   : " + copy.get(101));     // [Java, SQL]

        // The two maps share the same list. Values are held strongly.


        /*
         * ==========================================================
         *         HashMap vs WeakHashMap - Lifetime of a Key
         * ==========================================================
         */

        // Suppose we attach a temporary label to a document.
        // A fresh object avoids cached numbers and shared String literals.

        Object document = new Object();

        HashMap<Object, String> strong = new HashMap<>();
        WeakHashMap<Object, String> weak = new WeakHashMap<>();

        strong.put(document, "Draft");
        weak.put(document, "Draft");

        // A WeakReference lets us check the object without keeping it alive.

        WeakReference<Object> check = new WeakReference<>(document);

        System.out.println("\nBefore Dropping the Local Reference");
        System.out.println("HashMap     : " + strong.get(document)); // Draft
        System.out.println("WeakHashMap : " + weak.get(document));   // Draft


        // ---------------------------------------------------------
        // Step 1 - Drop the local reference
        // ---------------------------------------------------------

        document = null;

        // The HashMap still holds the key strongly, so check.get() can find it.

        System.out.println("\nAfter document = null");
        System.out.println("HashMap Size     : " + strong.size());     // 1
        System.out.println("WeakHashMap Size : " + weak.size());       // 1
        System.out.println("Document Label   : " + weak.get(check.get())); // Draft


        // ---------------------------------------------------------
        // Step 2 - Remove the last strong reference to the key
        // ---------------------------------------------------------

        strong.clear();

        System.out.println("\nAfter strong.clear()");
        System.out.println("HashMap Size : " + strong.size()); // 0, we cleared it ourselves.

        // Clearing strong leaves the key eligible for collection in the weak map.


        // ---------------------------------------------------------
        // Step 3 - Request garbage collection
        // ---------------------------------------------------------

        System.gc(); // A request only. Java decides when collection happens.

        System.out.println("\nHas the weak reference cleared? " + (check.get() == null));
        System.out.println("WeakHashMap Size Now : " + weak.size()); // May be 0 or 1.

        // Why might I still see 1?
        // Collection and the map's cleanup can happen at different times.
        // A later map operation may clean up an entry whose key was collected.
        // WeakHashMap cannot promise a time limit for removing entries.


        /*
         * ==========================================================
         *    Common Mistake - When the Value Keeps Its Key Alive
         * ==========================================================
         */

        WeakHashMap<Object, Object> metadata = new WeakHashMap<>();

        Object file = new Object();

        metadata.put(file, file); // The same object is both the key and the value.

        file = null;

        System.out.println("\nSize while the Value Holds the Key : " + metadata.size()); // 1

        // The map holds its value strongly. That value is the key itself.
        // Store a separate value such as "Draft" to let the key become collectible.

        metadata.clear();

        System.out.println("After clear() : " + metadata.size()); // 0

        System.out.println("\nWeakHashMap Implementation Completed.");

    }
}
