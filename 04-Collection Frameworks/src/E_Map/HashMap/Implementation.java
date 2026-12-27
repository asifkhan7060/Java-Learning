package E_Map.HashMap;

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
         *                Basic HashMap Implementation
         * ==========================================================
         */

        // In HashSet we added a single student name.
        // Here we store a roll number along with each name.

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Rudra");
        students.put(102, "Haya");
        students.put(103, "Rudra");    // Duplicate values allowed.
        // students.put("104", "Ali"); // Compile-time error. The key must be an Integer.

        System.out.println("Original HashMap : " + students);

        students.put(101, "Arman"); // Replaces Rudra for roll number 101.

        System.out.println("After put()      : " + students);
        System.out.println("Size             : " + students.size()); // Still 3.

        students.put(null, "Aman");
        students.put(null, "Priya"); // Only one null key, so Aman is replaced.
        students.put(104, null);
        students.put(105, null);     // Multiple null values allowed.

        System.out.println("\nValue at null key : " + students.get(null)); // Priya
        System.out.println("All Students      : " + students);
        System.out.println("Size              : " + students.size()); // 6

        // HashMap uses a hash table. Iteration order is unspecified.
        // put(), get() and remove() take O(1) time on average.
        // For internal working, refer to C_Set/Hash-Table.md.
        // Coordinate access if multiple threads use this map and one writes to it.


        // ---------------------------------------------------------
        // Using For Each
        // ---------------------------------------------------------

        System.out.println("\nRoll Number and Name");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        // ---------------------------------------------------------
        // Working with Different Types
        // ---------------------------------------------------------

        // Use specific types whenever possible. Object allows mixed types.

        Map<Object, Object> mixed = new HashMap<>();

        mixed.put(101, "Haya");
        mixed.put("Marks", 90);

        System.out.println("\nMixed Types : " + mixed);


        /*
         * ==========================================================
         *                      Constructors (4)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // HashMap()
        // ---------------------------------------------------------

        HashMap<Integer, String> map1 = new HashMap<>();

        map1.put(10, "A");
        map1.put(20, "B");
        map1.put(30, "C");

        System.out.println("\nHashMap()");
        System.out.println(map1);

        // Default capacity = 16 buckets, default load factor = 0.75.
        // The usual resize threshold here is 16 x 0.75 = 12 mappings.


        // ---------------------------------------------------------
        // HashMap(int initialCapacity)
        // ---------------------------------------------------------

        HashMap<Integer, String> map2 = new HashMap<>(32);

        System.out.println("\nHashMap(int initialCapacity)");
        System.out.println("Initial Size : " + map2.size()); // 0

        map2.put(10, "A");

        System.out.println("Current Size : " + map2.size()); // 1

        // Capacity refers to bucket slots. Size counts stored pairs.


        // ---------------------------------------------------------
        // HashMap(int initialCapacity, float loadFactor)
        // ---------------------------------------------------------

        // Same rehashing example as HashSet.

        HashMap<Integer, String> map3 = new HashMap<>(4, 0.75f);

        map3.put(10, "A");
        map3.put(20, "B");
        map3.put(30, "C");

        System.out.println("\nHashMap(int initialCapacity, float loadFactor)");
        System.out.println("Before Resize : " + map3); // Size = 3

        // Threshold = 4 x 0.75 = 3. The fourth distinct key crosses it.

        map3.put(40, "D");

        System.out.println("After Resize  : " + map3); // Size = 4

        // In OpenJDK the bucket array grows from 4 to 8 here.
        // Entries are redistributed. New threshold = 8 x 0.75 = 6.


        // ---------------------------------------------------------
        // HashMap(Map)
        // ---------------------------------------------------------

        HashMap<Integer, String> map4 = new HashMap<>(map1);

        System.out.println("\nHashMap(Map)");
        System.out.println("Original : " + map1);
        System.out.println("Copy     : " + map4);

        map4.remove(20);

        System.out.println("\nAfter Removing 20 from the Copy");
        System.out.println("Original : " + map1); // Still has 20.
        System.out.println("Copy     : " + map4); // Only 10 and 30.

        // Like clone(), this constructor makes a shallow copy. No cast is needed.


        // ---------------------------------------------------------
        // HashMap.newHashMap(expectedSize) - Java 19+
        // ---------------------------------------------------------

        // This static method accepts the number of pairs you expect to store.

        HashMap<Integer, String> planned = HashMap.newHashMap(100);

        System.out.println("\nActual Size (100 expected) : " + planned.size()); // 0


        /*
         * ==========================================================
         *          Working with a Custom Class as the Value
         * ==========================================================
         */

        // Same Car example as ArrayList. This time the key is the car ID.

        HashMap<Integer, Car> cars = new HashMap<>();

        cars.put(101, new Car("BMW", 900));
        cars.put(102, new Car("Toyota", 500));

        System.out.println("\nAll Cars : " + cars);
        System.out.println("Car 101  : " + cars.get(101)); // BMW (900)


        /*
         * ==========================================================
         *             HashMap Specific Method - clone()
         * ==========================================================
         */

        // A Map reference has no clone() method. Use a HashMap reference here.
        // clone() returns Object, so we cast the result back to our HashMap type.

        @SuppressWarnings("unchecked")
        HashMap<Integer, Car> copy = (HashMap<Integer, Car>) cars.clone();

        System.out.println("\nBefore Modifying the Clone");
        System.out.println("Original : " + cars);
        System.out.println("Clone    : " + copy);

        copy.remove(102); // Each map has its own entries.

        System.out.println("\nAfter Removing Car 102 from the Clone");
        System.out.println("Original has 102? " + cars.containsKey(102)); // true
        System.out.println("Clone has 102?    " + copy.containsKey(102)); // false

        copy.get(101).brand = "Audi"; // Both maps refer to the same Car object.

        System.out.println("\nAfter Changing the Brand");
        System.out.println("Original : " + cars.get(101)); // Audi (900)
        System.out.println("Clone    : " + copy.get(101)); // Audi (900)

        // This is a shallow copy. The copy constructor also shares the objects.


        /*
         * ==========================================================
         *           Working with a Custom Class as the Key
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Without overriding equals() and hashCode()
        // ---------------------------------------------------------

        Car first = new Car("BMW", 900);
        Car second = new Car("BMW", 900);

        HashMap<Car, String> owners = new HashMap<>();
        owners.put(first, "Rudra");

        System.out.println("\nSame Car object? " + (first == second)); // false
        System.out.println("Using first  : " + owners.get(first));    // Rudra
        System.out.println("Using second : " + owners.get(second));   // null

        // Car uses Object.equals(). Two separate objects with identical fields
        // still count as different keys here.


        // ---------------------------------------------------------
        // With equals() and hashCode()
        // ---------------------------------------------------------

        // We want two RollNo objects with the same number to act as one key.
        // See the small RollNo class at the end of this file.

        RollNo roll1 = new RollNo(101);
        RollNo roll2 = new RollNo(101);

        HashMap<RollNo, String> names = new HashMap<>();
        names.put(roll1, "Rudra");

        System.out.println("\nSame Object? " + (roll1 == roll2));     // false
        System.out.println("Equal Keys?  " + roll1.equals(roll2));    // true
        System.out.println("Using roll2 : " + names.get(roll2));     // Rudra

        names.put(roll2, "Arman");

        System.out.println("Using roll1 : " + names.get(roll1)); // Arman
        System.out.println("Size        : " + names.size());     // 1

        // Keep the fields used in equals() and hashCode() fixed.
        // If the hash changes, get() may search a different bucket.


        // ---------------------------------------------------------
        // Collision - Can different keys have the same hash code?
        // ---------------------------------------------------------

        String a = "Aa";
        String b = "BB";

        System.out.println("\nHash of Aa : " + a.hashCode()); // 2112
        System.out.println("Hash of BB : " + b.hashCode()); // 2112
        System.out.println("Equal Keys? " + a.equals(b));  // false

        HashMap<String, Integer> prices = new HashMap<>();

        prices.put(a, 10);
        prices.put(b, 20);

        System.out.println("Both Keys  : " + prices);
        System.out.println("Size       : " + prices.size()); // 2

        // Hashing helps find the bucket. Equality tells the keys apart.


        /*
         * ==========================================================
         *             Removing Entries During Traversal
         * ==========================================================
         */

        System.out.println("\nBefore Removal : " + map1);

        Iterator<Integer> iterator = map1.keySet().iterator();

        while (iterator.hasNext()) {

            int key = iterator.next();

            if (key == 20) {
                // map1.remove(key); // A later iterator step may throw ConcurrentModificationException.
                iterator.remove();   // Removes the key we just read.
            }
        }

        System.out.println("After Iterator Removal : " + map1);

        map1.entrySet().removeIf(entry -> entry.getKey() == 30);

        System.out.println("After removeIf()       : " + map1); // {10=A}


        /*
         * ==========================================================
         *             DSA Practice - Frequency Counting
         * ==========================================================
         */

        String word = "level";

        Map<Character, Integer> count = new HashMap<>();

        System.out.println("\nFrequency Counting");

        for (char ch : word.toCharArray()) {

            int oldCount = count.getOrDefault(ch, 0);
            count.put(ch, oldCount + 1);

            System.out.println(ch + " -> " + oldCount + " + 1 = " + count.get(ch));
        }

        // l -> 1, e -> 1, v -> 1, e -> 2, l -> 2
        // Short form for the two update lines -> count.merge(ch, 1, Integer::sum);


        /*
         * ==========================================================
         *        DSA Practice - First Non-Repeating Character
         * ==========================================================
         */

        // Read the original word again so we keep its character order.

        for (char ch : word.toCharArray()) {

            if (count.get(ch) == 1) {
                System.out.println("\nFirst Non-Repeating Character : " + ch); // v
                break;
            }
        }


        /*
         * ==========================================================
         *            DSA Practice - Group Words by Length
         * ==========================================================
         */

        String[] words = {"Java", "Go", "Rust", "SQL"};

        // Key -> word length. Value -> list of words with that length.
        Map<Integer, List<String>> groups = new HashMap<>();

        for (String item : words) {

            int length = item.length();

            // Create an empty list only the first time we see this length.
            groups.computeIfAbsent(length, key -> new ArrayList<>());

            // Java and Rust are both added to the list at key 4.
            groups.get(length).add(item);
        }

        System.out.println("\nWords of Length 4 : " + groups.get(4)); // [Java, Rust]
        System.out.println("All Groups        : " + groups);


        /*
         * ==========================================================
         *                   DSA Practice - Two Sum
         * ==========================================================
         */

        int[] numbers = {3, 2, 4};
        int target = 6;

        // At index 0, we need 3. No previous number yet, so store 3 -> 0.
        // At index 1, we need 4. We only have 3, so store 2 -> 1.
        // At index 2, we need 2. We already have 2 at index 1.

        int[] answer = twoSum(numbers, target);

        System.out.println("\nTwo Sum Indices : " + Arrays.toString(answer)); // [1, 2]

        int[] repeated = {3, 3};

        System.out.println("Repeated Number : " + Arrays.toString(twoSum(repeated, 6))); // [0, 1]

        System.out.println("\nHashMap Implementation Completed.");

    }

    // Key -> number, value -> first index where we saw it.
    // Average time O(n), extra space O(n).

    public static int[] twoSum(int[] numbers, int target) {

        Map<Long, Integer> seen = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {

            long number = numbers[i]; // long keeps the subtraction safe for large int values.
            long needed = target - number;

            // Check first so we cannot use the same index twice.
            if (seen.containsKey(needed)) {
                return new int[]{seen.get(needed), i};
            }

            seen.putIfAbsent(number, i);
        }

        return new int[0]; // No pair found.
    }
}


/*
 * ==========================================================
 *                 Custom Class - Car
 * ==========================================================
 */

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


/*
 * ==========================================================
 *                 Custom Class - RollNo
 * ==========================================================
 */

final class RollNo {

    final int number;

    RollNo(int number) {
        this.number = number;
    }

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof RollNo)) {
            return false;
        }

        RollNo other = (RollNo) obj;
        return this.number == other.number;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(number); // Equal roll numbers give the same hash code.
    }
}
