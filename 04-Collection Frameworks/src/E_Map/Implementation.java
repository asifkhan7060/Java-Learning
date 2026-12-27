package E_Map;

import java.util.*;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *                  Basic Map Implementation
         * ==========================================================
         */

        // In a List, get(0) reads the element at index 0.
        // In a Map, get("Haya") reads the value stored against the key "Haya".

        Map<String, Integer> marks = new LinkedHashMap<>();

        // Map             -> Interface
        // String          -> Key type (name)
        // Integer         -> Value type (marks)
        // marks           -> Reference variable
        // LinkedHashMap   -> Keeps the examples in insertion order
        // <>              -> Java infers String and Integer from the left side.

        // Collection uses AR5C. For Map, replace Add with Put, Get and Update.
        // PGUR5C -> Put, Get, Update, Remove, Check, Count, Clear, Convert, Compare.


        /*
         * ==========================================================
         *                          P - Put
         * ==========================================================
         */

        // ---------------------------------------------------------
        // put(key, value)
        // ---------------------------------------------------------

        // Adds a pair. Using the same key again replaces its value.

        marks.put("Rudra", 80);
        marks.put("Haya", 70);
        marks.put("Arman", 80);   // Two students can have the same marks.

        System.out.println("Original Map : " + marks); // {Rudra=80, Haya=70, Arman=80}

        Integer oldMarks = marks.put("Haya", 75);

        System.out.println("Old Marks    : " + oldMarks); // 70
        System.out.println("After put()  : " + marks);    // {Rudra=80, Haya=75, Arman=80}

        // put() returns the previous value, or null if there was no previous mapping.
        // marks.put("Aman", "90");  // Compile-time error. The value must be an Integer.


        // ---------------------------------------------------------
        // putAll(map)
        // ---------------------------------------------------------

        // Copies all pairs from another map. Matching keys get the incoming values.

        Map<String, Integer> anotherMap = new LinkedHashMap<>();

        anotherMap.put("Arman", 85);
        anotherMap.put("Priya", 90);

        System.out.println("\nBefore putAll() : " + marks);
        System.out.println("Another Map     : " + anotherMap);

        marks.putAll(anotherMap);

        System.out.println("After putAll()  : " + marks); // Arman updated, Priya added.


        // ---------------------------------------------------------
        // putIfAbsent(key, value)
        // ---------------------------------------------------------

        // Adds a value when the key is missing or its current value is null.

        System.out.println("\nBefore putIfAbsent() : " + marks);

        marks.putIfAbsent("Haya", 100); // Already has 75, so keep 75.
        marks.putIfAbsent("Aman", 60);  // New key.

        System.out.println("After putIfAbsent()  : " + marks);


        /*
         * ==========================================================
         *                          G - Get
         * ==========================================================
         */

        // ---------------------------------------------------------
        // get(key)
        // ---------------------------------------------------------

        System.out.println("\nget(Haya) : " + marks.get("Haya")); // 75
        System.out.println("get(Ali)  : " + marks.get("Ali"));  // null


        // ---------------------------------------------------------
        // getOrDefault(key, defaultValue)
        // ---------------------------------------------------------

        // What if Ali has no entry? Use 0 for this lookup.

        System.out.println("\nHaya's Marks : " + marks.getOrDefault("Haya", 0)); // 75
        System.out.println("Ali's Marks  : " + marks.getOrDefault("Ali", 0));  // 0
        System.out.println("Was Ali added? " + marks.containsKey("Ali"));      // false


        // ---------------------------------------------------------
        // Missing Key vs Null Value
        // ---------------------------------------------------------

        marks.put("Ali", null); // Registered, marks pending.

        System.out.println("\nget(Ali)              : " + marks.get("Ali"));             // null
        System.out.println("containsKey(Ali)      : " + marks.containsKey("Ali"));     // true
        System.out.println("getOrDefault(Ali, 0)  : " + marks.getOrDefault("Ali", 0)); // null

        // The default applies only when the key is missing.
        marks.putIfAbsent("Ali", 50);

        System.out.println("After putIfAbsent()   : " + marks.get("Ali")); // 50


        /*
         * ==========================================================
         *                         U - Update
         * ==========================================================
         */

        // ---------------------------------------------------------
        // replace(key, newValue)
        // ---------------------------------------------------------

        // Updates an existing key. A missing key stays missing.

        System.out.println("\nBefore replace() : " + marks);

        Integer previous = marks.replace("Haya", 80);
        marks.replace("Sara", 65); // No Sara in the map yet.

        System.out.println("Old Marks        : " + previous); // 75
        System.out.println("After replace()  : " + marks);


        // ---------------------------------------------------------
        // replace(key, oldValue, newValue)
        // ---------------------------------------------------------

        // Both the key and the old value must match.

        System.out.println("\nBefore replace() : " + marks.get("Haya")); // 80

        boolean firstTry = marks.replace("Haya", 75, 90);
        boolean secondTry = marks.replace("Haya", 80, 90);

        System.out.println("Was it 75?       : " + firstTry);  // false
        System.out.println("Was it 80?       : " + secondTry); // true
        System.out.println("After replace()  : " + marks.get("Haya")); // 90


        // ---------------------------------------------------------
        // replaceAll(function)
        // ---------------------------------------------------------

        // Give everyone 2 extra marks.
        // For each pair, Java supplies the name and the current marks.
        // The expression after -> gives the new value. For Haya, 90 + 2 becomes 92.

        System.out.println("\nBefore replaceAll() : " + marks);

        marks.replaceAll((name, score) -> score + 2);

        System.out.println("After replaceAll()  : " + marks); // Haya=92


        // ---------------------------------------------------------
        // compute(key, function)
        // ---------------------------------------------------------

        // Runs even if the key is missing. In that case oldScore is null.

        System.out.println("\nBefore compute() : " + marks.get("Rudra")); // 82

        marks.compute("Rudra", (name, oldScore) -> {
            if (oldScore == null) {
                return 5;
            }
            return oldScore + 5;
        });

        System.out.println("After compute()  : " + marks.get("Rudra")); // 87


        // ---------------------------------------------------------
        // computeIfAbsent(key, function)
        // ---------------------------------------------------------

        // Java calls the function only if the key is missing or its value is null.
        // putIfAbsent() takes a ready value. computeIfAbsent() calculates it on demand.

        System.out.println("\nBefore computeIfAbsent() : " + marks);

        marks.computeIfAbsent("Sara", name -> 60);  // Adds Sara.
        marks.computeIfAbsent("Haya", name -> 60);  // Keeps 92.

        System.out.println("After computeIfAbsent()  : " + marks);


        // ---------------------------------------------------------
        // computeIfPresent(key, function)
        // ---------------------------------------------------------

        // Only runs for a key with an existing, non-null value.

        System.out.println("\nBefore computeIfPresent() : " + marks);

        marks.computeIfPresent("Sara", (name, score) -> score + 5); // 60 + 5
        marks.computeIfPresent("Zoya", (name, score) -> score + 5); // Skipped.

        System.out.println("After computeIfPresent()  : " + marks);


        // ---------------------------------------------------------
        // merge(key, value, function)
        // ---------------------------------------------------------

        // If a value exists, combine it with the incoming value.
        // For a missing key or a null value, store the incoming value directly.

        System.out.println("\nBefore merge() : " + marks);

        marks.merge("Sara", 5, (oldScore, bonus) -> oldScore + bonus); // 65 + 5 = 70
        marks.merge("Zoya", 5, (oldScore, bonus) -> oldScore + bonus); // Stores 5.

        System.out.println("After merge()  : " + marks);

        // Short form for addition -> marks.merge("Sara", 5, Integer::sum);


        // ---------------------------------------------------------
        // What happens if the function returns null?
        // ---------------------------------------------------------

        marks.compute("Zoya", (name, score) -> null); // Removes Zoya.
        marks.computeIfAbsent("Zoya", name -> null);  // Leaves Zoya absent.

        System.out.println("\nIs Zoya present? " + marks.containsKey("Zoya")); // false

        // A null result from computeIfPresent() or the merge() function
        // also removes the existing mapping.


        /*
         * ==========================================================
         *                         R - Remove
         * ==========================================================
         */

        // ---------------------------------------------------------
        // remove(key)
        // ---------------------------------------------------------

        // Removes the pair and returns its previous value.

        System.out.println("\nBefore remove() : " + marks);

        Integer removedMarks = marks.remove("Sara");

        System.out.println("Removed Marks   : " + removedMarks); // 70
        System.out.println("After remove()  : " + marks);


        // ---------------------------------------------------------
        // remove(key, value)
        // ---------------------------------------------------------

        // Removes the pair only when both match.

        System.out.println("\nRemove Ali with 50 : " + marks.remove("Ali", 50)); // false
        System.out.println("Remove Ali with 52 : " + marks.remove("Ali", 52)); // true
        System.out.println("After remove()     : " + marks);


        /*
         * ==========================================================
         *                         C - Check
         * ==========================================================
         */

        // containsKey() searches names. containsValue() searches marks.

        System.out.println("\ncontainsKey(Haya) : " + marks.containsKey("Haya")); // true
        System.out.println("containsKey(Ali)  : " + marks.containsKey("Ali"));  // false
        System.out.println("containsValue(92) : " + marks.containsValue(92));   // true
        System.out.println("containsValue(50) : " + marks.containsValue(50));   // false


        /*
         * ==========================================================
         *                         C - Count
         * ==========================================================
         */

        // size() counts pairs, even when some students have equal marks.

        System.out.println("\nSize     : " + marks.size());    // 5
        System.out.println("Is Empty : " + marks.isEmpty()); // false


        /*
         * ==========================================================
         *                         C - Clear
         * ==========================================================
         */

        System.out.println("\nBefore clear() : " + marks);

        marks.clear();

        System.out.println("After clear()  : " + marks);           // {}
        System.out.println("Is Empty       : " + marks.isEmpty()); // true


        /*
         * ==========================================================
         *               C - Convert (Collection Views)
         * ==========================================================
         */

        // Reuse the empty map with three simple pairs.

        marks.put("Rudra", 80);
        marks.put("Haya", 70);
        marks.put("Arman", 80);

        System.out.println("\nOriginal Map : " + marks);


        // ---------------------------------------------------------
        // keySet()
        // ---------------------------------------------------------

        // Keys are unique, so we get a Set.

        Set<String> keys = marks.keySet();

        System.out.println("Keys         : " + keys); // [Rudra, Haya, Arman]


        // ---------------------------------------------------------
        // values()
        // ---------------------------------------------------------

        // Values can repeat, so we get a Collection.

        Collection<Integer> values = marks.values();

        System.out.println("Values       : " + values); // [80, 70, 80]


        // ---------------------------------------------------------
        // entrySet()
        // ---------------------------------------------------------

        // One Map.Entry represents one key-value pair, e.g. Haya=70.

        Set<Map.Entry<String, Integer>> entries = marks.entrySet();

        System.out.println("Entries      : " + entries); // [Rudra=80, Haya=70, Arman=80]


        // ---------------------------------------------------------
        // Why do we call them views?
        // ---------------------------------------------------------

        // Change the map and check the Set we created above.

        marks.put("Ali", 90);

        System.out.println("\nKeys after put() : " + keys); // Ali appears.

        // Now change the Set and check the map.

        keys.remove("Ali");

        System.out.println("Map after remove() : " + marks); // Ali disappears.

        // keys.add("Ali"); // UnsupportedOperationException. What value would Ali get?


        /*
         * ==========================================================
         *                        C - Compare
         * ==========================================================
         */

        // Two ordinary maps are equal if they contain the same pairs.
        // Insert the same three pairs in a different order.

        Map<String, Integer> other = new LinkedHashMap<>();

        other.put("Arman", 80);
        other.put("Haya", 70);
        other.put("Rudra", 80);

        System.out.println("\nFirst Map  : " + marks);
        System.out.println("Second Map : " + other);
        System.out.println("equals()   : " + marks.equals(other)); // true
        System.out.println("First hashCode()  : " + marks.hashCode());
        System.out.println("Second hashCode() : " + other.hashCode());

        other.put("Haya", 95);

        System.out.println("Equal after changing Haya? " + marks.equals(other)); // false

        // Equal maps have the same hash code. Different maps can share a hash code too.


        /*
         * ==========================================================
         *              Traversal and Map.Entry Methods
         * ==========================================================
         */

        // Map does not extend Collection or Iterable.
        // Use a for-each loop on a view, or call marks.forEach().


        // ---------------------------------------------------------
        // Using keySet() and values()
        // ---------------------------------------------------------

        System.out.println("\nUsing keySet()");

        for (String name : keys) {
            System.out.println("Name : " + name);
        }

        System.out.println("\nUsing values()");

        for (Integer score : values) {
            System.out.println("Marks : " + score);
        }


        // ---------------------------------------------------------
        // Using entrySet() - getKey(), getValue() and setValue()
        // ---------------------------------------------------------

        System.out.println("\nBefore setValue() : " + marks);

        for (Map.Entry<String, Integer> entry : entries) {

            String name = entry.getKey();
            int score = entry.getValue();

            System.out.println(name + " scored " + score);

            if (name.equals("Haya")) {
                entry.setValue(95); // Updates Haya in the original map.
            }
        }

        System.out.println("After setValue()  : " + marks); // Haya=95


        // ---------------------------------------------------------
        // Using forEach()
        // ---------------------------------------------------------

        // The first parameter receives the key. The second receives its value.

        System.out.println("\nUsing forEach()");

        marks.forEach((name, score) -> System.out.println(name + " -> " + score));


        // ---------------------------------------------------------
        // Using Iterator
        // ---------------------------------------------------------

        // During iteration, use iterator.remove() to remove the current entry safely.

        marks.put("Ali", 30);

        System.out.println("\nBefore Iterator Removal : " + marks);

        Iterator<Map.Entry<String, Integer>> iterator = entries.iterator();

        while (iterator.hasNext()) {

            Map.Entry<String, Integer> entry = iterator.next();

            if (entry.getValue() < 40) {
                iterator.remove();
            }
        }

        System.out.println("After Iterator Removal  : " + marks); // Ali removed.


        /*
         * ==========================================================
         *                  Map.Entry Static Methods
         * ==========================================================
         */

        // ---------------------------------------------------------
        // comparingByKey() and comparingByValue()
        // ---------------------------------------------------------

        // Remember list.sort() from List? Put the entries into an ArrayList.
        // Sorting this list leaves the map's order unchanged.

        List<Map.Entry<String, Integer>> list = new ArrayList<>(marks.entrySet());

        System.out.println("\nBefore Sorting : " + list);

        list.sort(Map.Entry.comparingByKey());
        System.out.println("Names A to Z   : " + list); // Arman, Haya, Rudra

        list.sort(Map.Entry.comparingByKey(Comparator.reverseOrder()));
        System.out.println("Names Z to A   : " + list); // Rudra, Haya, Arman

        list.sort(Map.Entry.comparingByValue());
        System.out.println("Lowest First   : " + list); // 80, 80, 95

        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        System.out.println("Highest First  : " + list); // 95, 80, 80

        System.out.println("Original Map   : " + marks);


        // ---------------------------------------------------------
        // Map.Entry.copyOf(entry)
        // ---------------------------------------------------------

        // Save one pair while reading it. This copy cannot be updated.

        for (Map.Entry<String, Integer> entry : marks.entrySet()) {

            if (entry.getKey().equals("Haya")) {

                Map.Entry<String, Integer> saved = Map.Entry.copyOf(entry);
                entry.setValue(100);

                System.out.println("\nSaved Entry   : " + saved); // Haya=95
                System.out.println("Current Entry : " + entry); // Haya=100

                // saved.setValue(50); // UnsupportedOperationException
            }
        }


        /*
         * ==========================================================
         *                 Map Static Factory Methods
         * ==========================================================
         */

        // ---------------------------------------------------------
        // Map.of()
        // ---------------------------------------------------------

        // Supply up to 10 pairs. The returned map is unmodifiable.

        Map<String, Integer> fixed = Map.of("Rudra", 80, "Haya", 70);

        System.out.println("\nMap.of() : " + fixed);

        // fixed.put("Ali", 90);            // UnsupportedOperationException
        // Map.of("Haya", 70, "Haya", 85);  // IllegalArgumentException
        // Map.of("Haya", null);            // NullPointerException


        // ---------------------------------------------------------
        // Map.entry()
        // ---------------------------------------------------------

        // Creates one unmodifiable pair.

        Map.Entry<String, Integer> one = Map.entry("Rudra", 80);

        System.out.println("\nMap.entry() : " + one); // Rudra=80


        // ---------------------------------------------------------
        // Map.ofEntries()
        // ---------------------------------------------------------

        // Pass individual entries. This also works for more than 10 pairs.

        Map<String, Integer> result = Map.ofEntries(
                one,
                Map.entry("Haya", 70),
                Map.entry("Arman", 80)
        );

        System.out.println("\nMap.ofEntries() : " + result);

        // Map.of() and Map.ofEntries() reject duplicate keys.
        // These factories reject null keys and values. Printed order can vary.


        // ---------------------------------------------------------
        // Map.copyOf()
        // ---------------------------------------------------------

        // Save the current pairs. Later replacements in marks won't change the copy.
        // Collections.unmodifiableMap() gives a read-only view that follows changes.

        Map<String, Integer> copy = Map.copyOf(marks);
        Map<String, Integer> view = Collections.unmodifiableMap(marks);

        System.out.println("\nBefore Change : " + marks.get("Haya")); // 100

        marks.put("Haya", 90);

        System.out.println("Original Map  : " + marks.get("Haya")); // 90
        System.out.println("Map.copyOf()  : " + copy.get("Haya"));  // 100
        System.out.println("Read-only View: " + view.get("Haya"));  // 90

        // copy.clear(); // UnsupportedOperationException

        System.out.println("\nMap Implementation Completed.");

    }
}
