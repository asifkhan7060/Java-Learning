package E_Map.HashMap;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *             Methods Inherited from Map
         * ==========================================================
         */

        /*  PGUR5C -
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
            Traversal methods & .....

            Basic common implementation-
            Duplicates, Nulls, Traversal, Map.Entry and Map Static Factory Methods.

            Above All Already covered in E_Map/Implementation.java:


            HashMap Characteristics:

            - Uses a Hash Table internally.
            - Unique keys and duplicate values.
            - One null key and multiple null values.
            - No guaranteed insertion order.
            - put(), get(), remove() -> O(1) on average.
            - Automatically resizes when required.
            - Not synchronized (not thread-safe).

            Internal Working -> Refer to C_Set/Hash-Table.md (same)
        */

        /*
         * ==========================================================
         *                   HashMap Constructors (4)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // 1. HashMap() - normal
        // ---------------------------------------------------------

        // Creates an empty HashMap with default settings.

        // Default Initial Capacity = 16
        // Default Load Factor      = 0.75
        // Default Threshold        = 16 x 0.75 = 12

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Rudra");
        students.put(102, "Haya");

        System.out.println("HashMap()");
        System.out.println("Students : " + students);
        System.out.println("Size     : " + students.size()); // 2


        // ---------------------------------------------------------
        // 2. HashMap(int initialCapacity)
        // ---------------------------------------------------------

        // Creates a HashMap with the specified initial capacity and default load factor (0.75).

        HashMap<Integer, String> batch = new HashMap<>(32);

        System.out.println("\nHashMap(int initialCapacity)");

        System.out.println("Initial Size : " + batch.size()); // 0

        batch.put(101, "Rudra");

        System.out.println("Current Size : " + batch.size()); // 1

        // Capacity -> Number of bucket slots (cant be shown here as output)
        // Size     -> Number of stored key-value pairs.

        // Capacity = 32
        // Size     = 1


        // ---------------------------------------------------------
        // 3. HashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        // Creates a HashMap with custom initial capacity and custom load factor.

        HashMap<Integer, String> grades = new HashMap<>(4, 0.75f);

        // Initial Capacity = 4
        // Load Factor      = 0.75
        // Threshold        = 4 x 0.75 = 3

        grades.put(10, "A");
        grades.put(20, "B");
        grades.put(30, "C");

        System.out.println("\nHashMap(int initialCapacity, float loadFactor)");

        System.out.println("Before Resize : " + grades);
        System.out.println("Size          : " + grades.size()); // 3

        // What happens if we insert a fourth distinct key?

        grades.put(40, "D");

        System.out.println("\nAfter Adding Key 40 : " + grades);
        System.out.println("Size                : " + grades.size()); // 4

        // The fourth entry exceeds the threshold. Therefore, resizing occurs.

        // Old Capacity  = 4
        // New Capacity  = 4 x 2 = 8
        // New Threshold = 8 x 0.75 = 6

        // Existing entries are redistributed into the new bucket array.

        // Note: size() returns the number of entries.
        // HashMap does not provide a public capacity() method.


        // ---------------------------------------------------------
        // 4. HashMap(Map m)
        // ---------------------------------------------------------

        // Creates a new HashMap by copying entries from another Map.

        HashMap<Integer, String> batchCopy = new HashMap<>(students);

        System.out.println("\nHashMap(Map m)");

        System.out.println("Original : " + students);
        System.out.println("Copy     : " + batchCopy);

        batchCopy.remove(102);

        System.out.println("\nAfter Removing 102 from Copy");

        System.out.println("Original : " + students);
        System.out.println("Copy     : " + batchCopy);

        System.out.println("Original has 102? " + students.containsKey(102)); // true

        System.out.println("Copy has 102?     " + batchCopy.containsKey(102)); // false

        // Removing an entry from the copied Map does not remove it from the original Map.
        // This constructor creates a shallow copy.


        /*
         * ==========================================================
         *                  HashMap-Specific Methods
         * ==========================================================
         */

        // 1. newHashMap()
        // 2. clone()


        // ---------------------------------------------------------
        // 1. HashMap.newHashMap(int numMappings) - Java 19+
        // ---------------------------------------------------------

        // Static method that creates a HashMap based on
        // the expected number of key-value pairs.

        HashMap<Integer, String> planned = HashMap.newHashMap(100);

        System.out.println("\nHashMap.newHashMap()");

        System.out.println("Actual Size : " + planned.size()); // 0

        // new HashMap<>(100)
        // -> Requests an initial capacity of 100 buckets.

        // HashMap.newHashMap(100)
        // -> Calculates a suitable initial capacity for 100 entries.

        // Both start empty and can grow beyond 100 entries.


        // ---------------------------------------------------------------
        // 2. clone() - Shallow Copy - for clarity see img in this folder
        // ----------------------------------------------------------------

        HashMap<Integer, Car> cars = new HashMap<>();

        cars.put(101, new Car("BMW", 900));
        cars.put(102, new Car("Toyota", 500));

        System.out.println("\nAll Cars : " + cars);
        System.out.println("Car 101  : " + cars.get(101)); // BMW (900)

        // clone() returns Object, so typecasting is required.

        @SuppressWarnings("unchecked")
        HashMap<Integer, Car> copy = (HashMap<Integer, Car>) cars.clone();

        System.out.println("\nSame Map? " + (cars == copy)); // false
        System.out.println("Same Car? " + (cars.get(101) == copy.get(101))); // true

        copy.remove(102);
        copy.get(101).brand = "Audi";

        System.out.println("Original : " + cars);
        System.out.println("Clone    : " + copy);

        /*
            Removing 102 affects only the cloned Map.
            Changing BMW to Audi affects both Maps.

            Shallow Copy -> Different Maps, shared objects.

            Both clone() and HashMap(Map m) create shallow copies.
        */


        // ---------------------------------------------------------
        // Working with a Custom Class as Key
        // ---------------------------------------------------------

        Car first = new Car("BMW", 900);
        Car second = new Car("BMW", 900);

        HashMap<Car, String> owners = new HashMap<>();

        owners.put(first, "Rudra");

        System.out.println("\nEqual Keys? " + first.equals(second)); // false
        System.out.println(owners.get(first));  // Rudra
        System.out.println(owners.get(second)); // null

        // Same data but different objects, so treated as different keys.

    }
}


// ---------------------------------------------------------
// Custom Class - Car
// ---------------------------------------------------------

class Car {

    String brand;
    int speed;

    Car(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    @Override
    public String toString() {
        return brand + " (" + speed + ")";
    }
}