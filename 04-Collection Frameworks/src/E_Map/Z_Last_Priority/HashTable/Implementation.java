package E_Map.Z_Last_Priority.HashTable;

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
         *               Basic Hashtable Implementation
         * ==========================================================
         */

        // The folder is HashTable. The Java class is Hashtable (lowercase t).
        // Hashtable extends Dictionary and implements Map.

        Hashtable<Integer, String> courses = new Hashtable<>();

        courses.put(101, "Java");
        courses.put(102, "Python");
        courses.put(103, "Java"); // Duplicate value allowed.

        System.out.println("Before put() : " + courses);

        courses.put(103, "Spring"); // Updates the existing key.

        // courses.put(null, "SQL"); // NullPointerException
        // courses.put(104, null);   // NullPointerException

        System.out.println("After put()  : " + courses);
        System.out.println("Size         : " + courses.size()); // 3

        // Order can vary. Hashtable synchronizes individual operations.
        // Two threads could still run containsKey() before either calls put().
        // Use putIfAbsent() to do the check and insertion together.

        courses.putIfAbsent(101, "SQL");

        System.out.println("Course 101   : " + courses.get(101)); // Java


        /*
         * ==========================================================
         *                      Constructors (4)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Hashtable()
        // ---------------------------------------------------------

        Hashtable<Integer, String> map1 = new Hashtable<>();

        map1.put(10, "A");
        map1.put(20, "B");

        System.out.println("\nHashtable()");
        System.out.println(map1);

        // Default initial capacity = 11, load factor = 0.75.


        // ---------------------------------------------------------
        // Hashtable(int initialCapacity)
        // ---------------------------------------------------------

        Hashtable<Integer, String> map2 = new Hashtable<>(20);

        System.out.println("\nHashtable(int initialCapacity)");
        System.out.println("Initial Size : " + map2.size()); // 0

        map2.put(10, "A");

        System.out.println("After put()  : " + map2);


        // ---------------------------------------------------------
        // Hashtable(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        Hashtable<Integer, String> map3 = new Hashtable<>(20, 0.75f);

        map3.putAll(map1);

        System.out.println("\nHashtable(int, float)");
        System.out.println(map3);

        // Entries that land in the same bucket can form a linked chain.
        // rehash() grows the table and redistributes its entries as needed.
        // map3.rehash(); // Protected method. Hashtable calls it internally.


        // ---------------------------------------------------------
        // Hashtable(Map)
        // ---------------------------------------------------------

        Hashtable<Integer, String> map4 = new Hashtable<>(map1);

        map4.put(30, "C");

        System.out.println("\nHashtable(Map)");
        System.out.println("Original : " + map1); // 2 pairs
        System.out.println("Copy     : " + map4); // 3 pairs


        /*
         * ==========================================================
         *                 Hashtable Specific Methods
         * ==========================================================
         */

        // ---------------------------------------------------------
        // contains(value) vs containsKey(key)
        // ---------------------------------------------------------

        System.out.println("\nCourses : " + courses);

        // 101 is a key. Java is a value.

        System.out.println("contains(101)       : " + courses.contains(101));        // false
        System.out.println("containsKey(101)    : " + courses.containsKey(101));     // true
        System.out.println("contains(Java)      : " + courses.contains("Java"));     // true
        System.out.println("containsValue(Java) : " + courses.containsValue("Java")); // true

        // contains() is the older name for containsValue().


        // ---------------------------------------------------------
        // keys() - Enumeration of Keys
        // ---------------------------------------------------------

        // hasMoreElements() checks whether another item is available.
        // nextElement() reads that item and advances.

        Enumeration<Integer> keys = courses.keys();

        System.out.println("\nUsing keys()");

        while (keys.hasMoreElements()) {

            Integer id = keys.nextElement();

            System.out.println(id + " -> " + courses.get(id));
        }

        System.out.println("More Keys? " + keys.hasMoreElements()); // false

        // keys.nextElement(); // NoSuchElementException after the last item.


        // ---------------------------------------------------------
        // elements() - Enumeration of Values
        // ---------------------------------------------------------

        Enumeration<String> values = courses.elements();

        System.out.println("\nUsing elements()");

        while (values.hasMoreElements()) {
            System.out.println(values.nextElement());
        }

        // Finish reading before adding or removing entries.
        // Changing the structure during an Enumeration gives undefined results.


        // ---------------------------------------------------------
        // asIterator() - Java 9+
        // ---------------------------------------------------------

        // Start a fresh Enumeration. Read one value, then continue with an Iterator.

        Enumeration<String> subjects = courses.elements();

        System.out.println("\nFirst Value : " + subjects.nextElement());

        Iterator<String> rest = subjects.asIterator();

        System.out.println("Remaining Values");

        while (rest.hasNext()) {
            System.out.println(rest.next());
        }

        // asIterator() continues at the current position.
        // rest.remove(); // UnsupportedOperationException


        // ---------------------------------------------------------
        // Iterator from keySet()
        // ---------------------------------------------------------

        // This iterator supports removal. It can detect external structural
        // changes on a best-effort basis and throw ConcurrentModificationException.

        Iterator<Integer> iterator = map4.keySet().iterator();

        System.out.println("\nBefore Iterator Removal : " + map4);

        while (iterator.hasNext()) {

            int key = iterator.next();

            if (key == 30) {
                iterator.remove();
            }
        }

        System.out.println("After Iterator Removal  : " + map4);


        // ---------------------------------------------------------
        // clone()
        // ---------------------------------------------------------

        // clone() returns Object, so we cast it back to Hashtable.
        // The original and its shallow copy share the key and value objects.

        @SuppressWarnings("unchecked")
        Hashtable<Integer, String> copy = (Hashtable<Integer, String>) courses.clone();

        copy.remove(101);

        System.out.println("\nAfter Modifying the Clone");
        System.out.println("Original has 101? " + courses.containsKey(101)); // true
        System.out.println("Clone has 101?    " + copy.containsKey(101));    // false

        System.out.println("\nHashtable Implementation Completed.");

    }
}
