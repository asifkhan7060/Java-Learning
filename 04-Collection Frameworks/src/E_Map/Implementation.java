package E_Map;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *              Basic Map Implementation
         * ==========================================================
         */

        Map<String, Integer> students = new LinkedHashMap<>();

        // Map             -> Interface
        // String          -> Key type (Student Name)
        // Integer         -> Value type (Student Marks)
        // students        -> Reference variable
        // LinkedHashMap   -> Implementation that maintains insertion order
        // <>              -> Java infers String and Integer from the left side.


        // ---------------------------------------------------------
        // Storing Key-Value Pairs
        // ---------------------------------------------------------

        // put(key, value) -> Stores a key-value pair.

        students.put("Rudra", 80);
        students.put("Haya", 70);
        students.put("Arman", 90);

        System.out.println("Original Map : " + students); // {Rudra=80, Haya=70, Arman=90}


        // ---------------------------------------------------------
        // Duplicate Keys - Not Allowed
        // ---------------------------------------------------------

        students.put("Haya", 95);

        System.out.println("Duplicate Key : " + students); // {Rudra=80, Haya=95, Arman=90}

        // Haya already exists, so the old value 70 is replaced with 95.
        // No new entry is created.


        // ---------------------------------------------------------
        // Duplicate Values - Allowed
        // ---------------------------------------------------------

        students.put("Aditya", 80);

        System.out.println("Duplicate Value : " + students);
        // {Rudra=80, Haya=95, Arman=90, Aditya=80}

        // Rudra and Aditya both have 80 marks.
        // Different keys can have the same value.


        // ---------------------------------------------------------
        // Null Key - Only One Allowed
        // ---------------------------------------------------------

        students.put(null, 50);

        System.out.println("First Null Key : " + students); // {Rudra=80, Haya=95, Arman=90, Aditya=80, null=50}

        students.put(null, 60);

        System.out.println("Second Null Key : " + students); // {Rudra=80, Haya=95, Arman=90, Aditya=80, null=60}

        // The second null key replaces the previous value 50 with 60.


        // ---------------------------------------------------------
        // Null Values - Multiple Allowed
        // ---------------------------------------------------------

        students.put("Rohan", null);
        students.put("Harry", null);

        System.out.println("Null Values : " + students); // {Rudra=80, Haya=95, Arman=90, Aditya=80, null=60, Rohan=null, Harry=null}

        // Multiple keys can have null values.


        /*
         * Remember:
         *
         * Duplicate Keys    -> Not Allowed (Value gets replaced)
         * Duplicate Values  -> Allowed
         * Null Key          -> Only One Allowed (for another values gets replaced)
         * Null Values       -> Multiple Allowed
         *
         * Note:
         * Null support depends on the Map implementation.
         * The above rules apply to HashMap and LinkedHashMap.
         */


        /*
         * ==========================================================
         *                    Core Map Methods
         * ==========================================================
         */

        // Collection -> AR5C
        // Map        -> PGUR5C

        // In Map, replace Add with Put, Get and Update.

        // P  -> Put
        // G  -> Get
        // U  -> Update
        // R  -> Remove
        // 5C -> Check, Count, Clear, Convert, Compare


        /*
         * ==========================================================
         *                          P - Put
         * ==========================================================
         */

        Map<String, Integer> marks = new LinkedHashMap<>();


        // ---------------------------------------------------------
        // put(key, value)
        // ---------------------------------------------------------

        // Inserts a new key-value pair or updates an existing value.
        // Returns the previous value associated with the key.

        marks.put("Rudra", 80);
        marks.put("Haya", 70);
        marks.put("Arman", 80);

        System.out.println("\nOriginal Map : " + marks); // {Rudra=80, Haya=70, Arman=80}

        Integer oldMarks = marks.put("Haya", 75);
        Integer nullCheck = marks.put("Aditya", 100);

        System.out.println("Previous Marks of Haya   : " + oldMarks);  // 70
        System.out.println("Previous Marks of Aditya : " + nullCheck); // null

        System.out.println("After put() : " + marks); // {Rudra=80, Haya=75, Arman=80, Aditya=100}

        // Haya   -> Existing key, returns previous value 70.
        // Aditya -> New key, returns null.

        // put() also returns null if the previous value was null (Ex - If haya was previous null instead 70)

        // marks.put("Aman", "90");
        // Compile-time error. Value must be an Integer.


        // ---------------------------------------------------------
        // putAll(map)
        // ---------------------------------------------------------

        // Copies all key-value pairs from another Map.

        Map<String, Integer> anotherMap = new LinkedHashMap<>();

        anotherMap.put("Arman", 85);
        anotherMap.put("Priya", 90);
        anotherMap.put("Rohan", null);

        System.out.println("\nBefore putAll() : " + marks);
        System.out.println("Another Map     : " + anotherMap);

        marks.putAll(anotherMap); // putAll() returns void (nothing).

        System.out.println("After putAll()  : " + marks);

        // Arman -> Existing key, value updated from 80 to 85.
        // Priya -> New key, added.
        // Rohan -> New key with null value, added.


        // ---------------------------------------------------------
        // putIfAbsent(key, value)
        // ---------------------------------------------------------

        // Inserts a value only if the key is missing or its existing value is null.
        // Returns the previous value associated with the key, or null if absent.

        System.out.println("\nBefore putIfAbsent() : " + marks);

        Integer result1 = marks.putIfAbsent("Haya", 100); // Existing value 75, no change.
        Integer result2 = marks.putIfAbsent("Aman", 60);  // Missing key, added.
        Integer result3 = marks.putIfAbsent("Rohan", 90); // Existing value null, updated.

        System.out.println("Returned Value (Haya)  : " + result1); // 75
        System.out.println("Returned Value (Aman)  : " + result2); // null
        System.out.println("Returned Value (Rohan) : " + result3); // null

        System.out.println("After putIfAbsent()  : " + marks);


        /*
         * ==========================================================
         *                          G - Get
         * ==========================================================
         */

        // List -> get(0)       -> retrieves an element using its index.
        // Map  -> get("Haya")  -> retrieves a value using its key.


        // ---------------------------------------------------------
        // get(key)
        // ---------------------------------------------------------

        // Returns the value associated with the given key.

        System.out.println("\nget(Haya) : " + marks.get("Haya")); // 75
        System.out.println("get(Ali)  : " + marks.get("Ali"));    // null

        // If the key does not exist, get() returns null.
        // No exception occurs for this missing key.


        // ---------------------------------------------------------
        // getOrDefault(key, defaultValue)
        // ---------------------------------------------------------

        // Returns the existing value if the key exists.
        // Otherwise, returns the specified default value.

        System.out.println("\nHaya's Marks : " + marks.getOrDefault("Haya", 0)); // 75

        System.out.println("Ali's Marks  : " + marks.getOrDefault("Ali", 0)); // 0 - because there is no Ali Key


        /*
         * ==========================================================
         *                         U - Update
         * ==========================================================
         */

        // Easy Memory Trick -> RCM

        // R -> Replace
        // C -> Compute
        // M -> Merge


        // ---------------------------------------------------------
        // replace(key, newValue)
        // ---------------------------------------------------------

        // Updates the value only if the key already exists (like put())
        // Returns the previous value.

        System.out.println("\nBefore replace() : " + marks);

        Integer previous = marks.replace("Haya", 80);

        marks.replace("Sara", 65); // Missing key, nothing happens.

        System.out.println("Old Marks        : " + previous); // 75

        System.out.println("After replace()  : " + marks);

        // Haya -> Updated from 75 to 80.
        // Sara -> Not added because the key does not exist.

        // NOTE - Difference between put and replace
        // put()     -> Can insert and update.
        // replace() -> Can only update an existing key.


        // ---------------------------------------------------------
        // replace(key, oldValue, newValue)
        // ---------------------------------------------------------

        // Updates the value only if both key and old value match.
        // Returns true or false.

        System.out.println("\nBefore replace() : " + marks.get("Haya")); // 80

        boolean firstTry = marks.replace("Haya", 75, 90);
        boolean secondTry = marks.replace("Haya", 80, 90);

        System.out.println("Was it 75?       : " + firstTry);  // false
        System.out.println("Was it 80?       : " + secondTry); // true

        System.out.println("After replace()  : " + marks.get("Haya")); // 90

        // First attempt  -> 75 does not match 80, no update.
        // Second attempt -> 80 matches 80, updated to 90.


        // ---------------------------------------------------------
        // replaceAll(function)
        // ---------------------------------------------------------

        // Updates all values using the given function.

        // Example -> Give every student 2 extra marks.

        System.out.println("\nBefore replaceAll() : " + marks);

        marks.replaceAll((name, score) -> score + 2);

        System.out.println("After replaceAll()  : " + marks);

        // name  -> Current key
        // score -> Current value

        // Rudra  -> 80 + 2 = 82
        // Haya   -> 90 + 2 = 92....etc

        // All values are non-null at this point.
        // Adding 2 to a null Integer would throw NullPointerException.


        // ---------------------------------------------------------
        // compute(key, function)
        // ---------------------------------------------------------

        // Calculates a new value for the given key.
        // Runs whether the key exists or not.
        // Note: replaceAll() applies the function to all key-value pairs, while compute() applies it to one specified key and its current value.

        // Example -> Give Rudra 5 extra marks.

        System.out.println("\nBefore compute() : " + marks.get("Rudra")); // 82

        marks.compute("Rudra", (name, oldScore) -> {

            if (oldScore == null) {
                return 5;
            }

            return oldScore + 5;
        });

        System.out.println("After compute()  : " + marks.get("Rudra")); // 87

        // name     -> Key (Rudra)
        // oldScore -> Existing value (82)

        // If key is missing or value is null -> Store 5.
        // If value exists                    -> Add 5.

        // NOTE - In both replaceAll() and compute(), {} is optional for a single expression but compulsory for multiple statements.
        // When using {}, an explicit return is required.

        // ---------------------------------------------------------
        // computeIfAbsent(key, function)
        // ---------------------------------------------------------

        // Calculates and inserts a value only if the key is missing
        // or its existing value is null.

        System.out.println("\nBefore computeIfAbsent() : " + marks);

        marks.computeIfAbsent("Sara", name -> 60);
        marks.computeIfAbsent("Haya", name -> 60);

        System.out.println("After computeIfAbsent()  : " + marks);

        // Sara -> Missing key, added with 60.
        // Haya -> Already has 92, function is skipped.


        // ---------------------------------------------------------
        // computeIfPresent(key, function)
        // ---------------------------------------------------------

        // Calculates a new value only if the key exists
        // and its current value is non-null.

        System.out.println("\nBefore computeIfPresent() : " + marks);

        marks.computeIfPresent("Sara", (name, score) -> score + 5);

        marks.computeIfPresent("Zoya", (name, score) -> score + 5);

        System.out.println("After computeIfPresent()  : " + marks);

        // Sara -> Existing key, 60 + 5 = 65.
        // Zoya -> Missing key, function is skipped.

        // Note:
        // computeIfAbsent()  -> Only key, since no existing value is available.
        // Example: name -> 60

        // computeIfPresent() -> Both key and value, since a value already exists.
        // Example: (name, score) -> score + 5

        // compute() -> Both key and value, even if the value is null.
        // Example: (name, score) -> score == null ? 60 : score + 5


        // ---------------------------------------------------------
        // merge(key, value, function)
        // ---------------------------------------------------------

        // Existing value       -> Combine old and new values.
        // Missing key          -> Insert the supplied value.
        // Existing null value  -> Store the supplied value directly.

        System.out.println("\nBefore merge() : " + marks);

        marks.merge("Sara", 5, (oldScore, bonus) -> oldScore + bonus);

        marks.merge("Zoya", 5, (oldScore, bonus) -> oldScore + bonus);

        System.out.println("After merge()  : " + marks);

        // Sara -> Existing value, 65 + 5 = 70.
        // Zoya -> Missing key, directly stores 5.

        // Short form for addition:
        // marks.merge("Sara", 5, Integer::sum); // method referencing concept...will learn ahead

        // Integer::sum is equivalent to (a, b) -> a + b.
        // The supplied value in merge() must be non-null.


        // ---------------------------------------------------------
        // What happens if the function returns null?
        // ---------------------------------------------------------

        System.out.println("\nBefore returning null : " + marks);

        marks.compute("Zoya", (name, score) -> null); // Removes the existing entry Zoya.

        marks.computeIfAbsent("Zoya", name -> null); // No new entry is created.

        System.out.println("Is Zoya present? " + marks.containsKey("Zoya")); // false

        System.out.println("After returning null  : " + marks);

        /*
         * If the function returns null:
         *
         * compute()          -> Removes existing entry.
         * computeIfPresent() -> Removes existing entry.
         * computeIfAbsent()  -> Leaves the Map unchanged.
         * merge()            -> Removes existing entry.

         // simple function se null return karoge toh wo entry gayab

         */


        /*
         * ==========================================================
         *                         R - Remove
         * ==========================================================
         */


        // ---------------------------------------------------------
        // remove(key)
        // ---------------------------------------------------------

        // Removes the entire key-value pair using the key.
        // Returns the previous value.

        System.out.println("\nBefore remove() : " + marks);

        Integer removedMarks = marks.remove("Sara");

        System.out.println("Removed Marks   : " + removedMarks); // 70

        System.out.println("After remove()  : " + marks);

        // Sara and her marks are both removed.

        // marks.remove("Unknown");
        // Missing key -> Returns null, no change in the Map.


        // ---------------------------------------------------------
        // remove(key, value)
        // ---------------------------------------------------------

        // Removes the entry only when both key and value match.
        // Returns true or false.

        System.out.println("\nAli's Marks : " + marks.get("Ali")); // 52

        System.out.println("Remove Ali with 50 : " + marks.remove("Ali", 50)); // false

        System.out.println("Remove Ali with 52 : " + marks.remove("Ali", 52)); // true

        System.out.println("After remove()     : " + marks);

        // First attempt  -> Value does not match.
        // Second attempt -> Value matches, entry removed.


        /*
         * ==========================================================
         *                         C - Check
         * ==========================================================
         */


        // ---------------------------------------------------------
        // containsKey(key)
        // ---------------------------------------------------------

        // Checks whether the given key exists.

        System.out.println("\nCurrent Map : " + marks);

        System.out.println("containsKey(Haya) : " + marks.containsKey("Haya")); // true

        System.out.println("containsKey(Ali)  : " + marks.containsKey("Ali")); // false


        // ---------------------------------------------------------
        // containsValue(value)
        // ---------------------------------------------------------

        // Checks whether the given value exists.

        System.out.println("\ncontainsValue(92) : " + marks.containsValue(92)); // true

        System.out.println("containsValue(50) : " + marks.containsValue(50)); // false

        // containsKey()   -> Searches student names.
        // containsValue() -> Searches student marks.


        /*
         * ==========================================================
         *                         C - Count
         * ==========================================================
         */


        // ---------------------------------------------------------
        // size()
        // ---------------------------------------------------------

        // Returns the total number of key-value pairs.

        System.out.println("\nCurrent Map : " + marks);

        System.out.println("Size : " + marks.size()); // 7

        // Remaining students:
        // Rudra, Haya, Arman, Aditya, Priya, Rohan and Aman.

        // Duplicate values are counted separately.
        // size() counts entries, not distinct values.


        // ---------------------------------------------------------
        // isEmpty()
        // ---------------------------------------------------------

        // Checks whether the Map contains zero entries.

        System.out.println("Is Empty : " + marks.isEmpty()); // false


        /*
         * ==========================================================
         *                         C - Clear
         * ==========================================================
         */


        // ---------------------------------------------------------
        // clear()
        // ---------------------------------------------------------

        // Removes all key-value pairs from the Map.

        System.out.println("\nBefore clear() : " + marks);

        marks.clear();

        System.out.println("After clear()  : " + marks);           // {}
        System.out.println("Size           : " + marks.size());    // 0
        System.out.println("Is Empty       : " + marks.isEmpty()); // true


        /*
         * ==========================================================
         *               C - Convert (Collection Views)
         * ==========================================================
         */

        // Map provides three Collection views.

        // keySet()   -> All keys
        // values()   -> All values
        // entrySet() -> All key-value pairs

        // Reuse the empty Map with three simple pairs.

        marks.put("Rudra", 80);
        marks.put("Haya", 70);
        marks.put("Arman", 80);

        System.out.println("\nOriginal Map : " + marks); // {Rudra=80, Haya=70, Arman=80}


        // ---------------------------------------------------------
        // keySet()
        // ---------------------------------------------------------

        // Returns all keys as a Set.
        // Keys are unique, so the return type is Set.

        Set<String> keys = marks.keySet();

        System.out.println("Keys : " + keys); // [Rudra, Haya, Arman]


        // ---------------------------------------------------------
        // values()
        // ---------------------------------------------------------

        // Returns all values as a Collection.
        // Values can contain duplicates.

        Collection<Integer> values = marks.values();

        System.out.println("Values : " + values); // [80, 70, 80]


        // ---------------------------------------------------------
        // entrySet()
        // ---------------------------------------------------------

        // Returns all key-value pairs as a Set.
        // Map.Entry represents a single key-value pair.

        Set<Map.Entry<String, Integer>> entries = marks.entrySet();

        System.out.println("Entries : " + entries); // [Rudra=80, Haya=70, Arman=80]


        // ---------------------------------------------------------
        // Why are they called Views?
        // ---------------------------------------------------------

        // These views are directly connected to the original Map.
        // Changes made to the Map are reflected in its views.
        // Supported changes made through views also affect the Map.


        // Case 1 -> Modify the original Map.

        marks.put("Ali", 90);

        System.out.println("\nAfter put() : " + marks);
        System.out.println("Keys after put() : " + keys); // [Rudra, Haya, Arman, Ali]

        // We did not call keySet() again.
        // Ali automatically appears in the existing keys view.


        // Case 2 -> Modify the keys view.

        keys.remove("Ali"); // Here, remove() comes from the Set interface, which extends Collection (indirectly collection it is collection method)
        // Since keySet() returns a Set, you can use Set methods on keys.

        System.out.println("Map after remove() : " + marks); // {Rudra=80, Haya=70, Arman=80}
        System.out.println("Key after remove() : " +keys);

        // Removing Ali from keys also removes Ali from the Map.


        // Case 3 -> Adding directly through the keys view.

        // keys.add("Ali");
        // UnsupportedOperationException

        // Java cannot determine which value should be assigned to Ali.


        /*
         * ==========================================================
         *                        C - Compare
         * ==========================================================
         */


        // ---------------------------------------------------------
        // equals(Object o)
        // ---------------------------------------------------------

        // Two ordinary Maps are equal if they contain the same key-value pairs, regardless of insertion order.

        Map<String, Integer> other = new LinkedHashMap<>();

        other.put("Arman", 80);
        other.put("Haya", 70);
        other.put("Rudra", 80);

        System.out.println("\nFirst Map  : " + marks); // {Rudra=80, Haya=70, Arman=80}

        System.out.println("Second Map : " + other); // {Arman=80, Haya=70, Rudra=80}

        System.out.println("equals()   : " + marks.equals(other)); // true

        // Insertion order is different.
        // All key-value pairs are the same.


        // ---------------------------------------------------------
        // hashCode()
        // ---------------------------------------------------------

        // Returns the hash code of the Map.

        System.out.println("\nFirst hashCode()  : " + marks.hashCode());

        System.out.println("Second hashCode() : " + other.hashCode());

        // Equal Maps must have the same hash code.
        // Different Maps can also have the same hash code.


        /*
         * ==========================================================
         *                  Traversal of Map
         * ==========================================================
         */

        // Map does not extend Collection or Iterable.

        // Therefore, we cannot directly use an enhanced for loop on a Map object.

        // We can traverse a Map using:

        // 1. keySet()
        // 2. values()
        // 3. entrySet()
        // 4. Iterator through a Collection view
        // 5. forEach()


        // ---------------------------------------------------------
        // 1. Traversal using keySet()
        // ---------------------------------------------------------

        System.out.println("\nKeys : "+keys);

        System.out.println("\nUsing keySet()");

        for (String name : keys) { // Direct using Enhanced for loop over map Not allowed ex- String name : marks

            System.out.println("Name : " + name);

        }


        // ---------------------------------------------------------
        // 2. Traversal using values()
        // ---------------------------------------------------------

        System.out.println("\nValues : "+values);

        System.out.println("\nUsing values()");

        for (Integer score : values) {

            System.out.println("Marks : " + score);

        }


        // ---------------------------------------------------------
        // 3. Traversal using entrySet()
        // ---------------------------------------------------------

        System.out.println("\nEntries : "+entries);

        // Map.Entry<K, V> represents one key-value pair.

        System.out.println("\nUsing entrySet()");

        for (Map.Entry<String, Integer> entry : entries) {

            System.out.println(entry);

        }


        // ---------------------------------------------------------
        // 4. Traversal using Iterator
        // ---------------------------------------------------------

        // Map does not directly provide iterator().
        // We can obtain an Iterator through keySet(), values() or entrySet().

        System.out.println("\nEntries : "+entries);

        System.out.println("\nUsing Iterator");

        Iterator<Map.Entry<String, Integer>> iterator1 = entries.iterator();

        while (iterator1.hasNext()) {

            Map.Entry<String, Integer> entry = iterator1.next();

            System.out.println(entry);

        }


        // ---------------------------------------------------------
        // 5. Traversal using forEach()
        // ---------------------------------------------------------

        // forEach() is a method of the Map interface.
        // It performs an action on every key-value pair.

        // First parameter  -> Key
        // Second parameter -> Value

        System.out.println("\nUsing forEach()");

        marks.forEach((name, score) -> System.out.println(name + " = " + score));


        /*
         * ==========================================================
         *                 Map.Entry Instance Methods
         * ==========================================================
         */

        // getKey()        -> Returns the key.
        // getValue()      -> Returns the value.
        // setValue(value) -> Updates the value.

        // These methods are used when iterating via entrySet or Iterator

        // Iterating via entrySet

        System.out.println("\nBefore setValue() : " + marks);

        for (Map.Entry<String, Integer> entry : entries) {

            String name = entry.getKey();

            int score = entry.getValue();

            System.out.println(name + " scored " + score);

            if (name.equals("Haya")) {

                entry.setValue(95);

            }
        }

        System.out.println("After setValue()  : " + marks); // {Rudra=80, Haya=95, Arman=80}

        // setValue() updates the corresponding value in the original LinkedHashMap.


        // Iterating via Iterator

        marks.put("Ali", 30);

        System.out.println("\nBefore Iterator Removal : " + marks);

        Iterator<Map.Entry<String, Integer>> iterator = entries.iterator();

        while (iterator.hasNext()) {

            Map.Entry<String, Integer> entry = iterator.next();

            if (entry.getValue() < 40) {

                iterator.remove();

            }
        }

        System.out.println("After Iterator Removal  : " + marks); // {Rudra=80, Haya=95, Arman=80}

        // Ali is removed because his marks are below 40.


        /*
         * ==========================================================
         *                  Map.Entry Static Methods
         * ==========================================================
         */

        // Static methods are called using Map.Entry directly.

        // 1. comparingByKey()
        // 2. comparingByKey(Comparator)
        // 3. comparingByValue()
        // 4. comparingByValue(Comparator)
        // 5. copyOf(entry)


        // ---------------------------------------------------------
        // Preparing entries for sorting
        // ---------------------------------------------------------

        // Remember list.sort() from List?

        // Convert the Map entries into an ArrayList
        // so that we can apply sorting operations.

        List<Map.Entry<String, Integer>> list = new ArrayList<>(entries);

        System.out.println("\nBefore Sorting : " + list); // [Rudra=80, Haya=95, Arman=80]


        // ---------------------------------------------------------
        // Map.Entry.comparingByKey()
        // ---------------------------------------------------------

        // Sort entries by keys in natural order.

        list.sort(Map.Entry.comparingByKey());

        System.out.println("Names A to Z : " + list); // [Arman=80, Haya=95, Rudra=80]


        // ---------------------------------------------------------
        // Map.Entry.comparingByKey(Comparator)
        // ---------------------------------------------------------

        // Sort entries by keys using custom ordering.

        list.sort(Map.Entry.comparingByKey(Comparator.reverseOrder()));

        System.out.println("Names Z to A : " + list); // [Rudra=80, Haya=95, Arman=80]


        // ---------------------------------------------------------
        // Map.Entry.comparingByValue()
        // ---------------------------------------------------------

        // Sort entries by values in natural order.

        list.sort(Map.Entry.comparingByValue());

        System.out.println("Lowest First : " + list); // [Rudra=80, Arman=80, Haya=95]


        // ---------------------------------------------------------
        // Map.Entry.comparingByValue(Comparator)
        // ---------------------------------------------------------

        // Sort entries by values using custom ordering.

        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        System.out.println("Highest First : " + list); // [Haya=95, Rudra=80, Arman=80]


        System.out.println("Original Map : " + marks); // {Rudra=80, Haya=95, Arman=80}

        // Sorting changes the order of the ArrayList.
        // The original Map maintains its insertion order.


        // ---------------------------------------------------------------------------------------
        // Map.Entry.copyOf(entry) - Java 17+ - low priority - can skip implementation for now!!!
        // ----------------------------------------------------------------------------------------

        // Creates an unmodifiable copy of a single key-value pair.

        for (Map.Entry<String, Integer> entry : entries) {

            if (entry.getKey().equals("Haya")) {

                Map.Entry<String, Integer> saved = Map.Entry.copyOf(entry);

                entry.setValue(100);

                System.out.println("\nSaved Entry   : " + saved);
                // Haya=95

                System.out.println("Current Entry : " + entry);
                // Haya=100

                // saved.setValue(50);
                // UnsupportedOperationException
            }
        }

        // Changing the original entry does not change the saved entry.
        // Map.Entry.copyOf() rejects null keys and values.


        /*
         * ==========================================================
         *                 Map Static Factory Methods
         * ==========================================================
         */

        // Static Factory Methods are used to create objects
        // by calling static methods.

        // Easy Memory Trick -> OEC

        // O -> of(), ofEntries()
        // E -> entry()
        // C -> copyOf()


        // ---------------------------------------------------------
        // Map.of() - Java 9+
        // ---------------------------------------------------------

        // Creates an unmodifiable Map with up to 10 key-value pairs.

        Map<String, Integer> fixed = Map.of(
                "Rudra", 80,
                "Haya", 70
        );

        System.out.println("\nMap.of() : " + fixed);

        // fixed.put("Ali", 90); // UnsupportedOperationException

        // Map.of("Haya", 70, "Haya", 85); // IllegalArgumentException - Duplicate keys.

        // Map.of("Haya", null); // NullPointerException - Null value.


        // ---------------------------------------------------------
        // Map.entry() - Java 9+
        // ---------------------------------------------------------

        // Creates a single unmodifiable key-value pair.

        Map.Entry<String, Integer> one = Map.entry("Rudra", 80);

        System.out.println("\nMap.entry() : " + one); // Rudra=80

        // one.setValue(90); // UnsupportedOperationException


        // ---------------------------------------------------------
        // Map.ofEntries() - Java 9+
        // ---------------------------------------------------------

        // Creates an unmodifiable Map using individual entries.
        // Can also be used for more than 10 key-value pairs.

        Map<String, Integer> result = Map.ofEntries(
                one,
                Map.entry("Haya", 70),
                Map.entry("Arman", 80)
        );

        System.out.println("\nMap.ofEntries() : " + result);

        // result.put("Ali", 90); // UnsupportedOperationException

        // Map.of() and Map.ofEntries() reject duplicate keys.
        // Both reject null keys and null values.
        // Their printed order is not guaranteed.


        // ---------------------------------------------------------
        // Map.copyOf() - Java 10+
        // ---------------------------------------------------------

        // Creates an unmodifiable copy of an existing Map.
        // Later changes to the original Map's mappings
        // do not affect the copied Map.

        Map<String, Integer> copy = Map.copyOf(marks);

        System.out.println("\nOriginal Map : " + marks);

        System.out.println("Copied Map   : " + copy);

        // copy.clear(); // UnsupportedOperationException
        

        System.out.println("\nMap Implementation Completed.");

    }
}