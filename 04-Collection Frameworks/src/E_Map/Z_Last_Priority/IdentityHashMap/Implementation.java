package E_Map.Z_Last_Priority.IdentityHashMap;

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
         *            Basic IdentityHashMap Implementation
         * ==========================================================
         */

        // Suppose we have two String objects containing exactly the same text.
        // We use new String() here to make sure they are separate objects.

        String a = new String("Java");
        String b = new String("Java");

        System.out.println("Same Text?   " + a.equals(b)); // true
        System.out.println("Same Object? " + (a == b));    // false


        // ---------------------------------------------------------
        // Using HashMap
        // ---------------------------------------------------------

        HashMap<String, Integer> normal = new HashMap<>();

        normal.put(a, 1);
        normal.put(b, 2); // Equal text, so the value at the existing key changes.

        System.out.println("\nHashMap");
        System.out.println("Size     : " + normal.size()); // 1
        System.out.println("Using a  : " + normal.get(a)); // 2
        System.out.println("Using b  : " + normal.get(b)); // 2


        // ---------------------------------------------------------
        // Using IdentityHashMap
        // ---------------------------------------------------------

        IdentityHashMap<String, Integer> identity = new IdentityHashMap<>();

        identity.put(a, 1);
        identity.put(b, 2); // Different references, so we have two keys.

        System.out.println("\nIdentityHashMap");
        System.out.println("Size     : " + identity.size()); // 2
        System.out.println("Using a  : " + identity.get(a)); // 1
        System.out.println("Using b  : " + identity.get(b)); // 2

        String c = new String("Java");

        System.out.println("Using c  : " + identity.get(c)); // null, c is a third object.

        identity.put(a, 3); // Same reference as before. Only a changes.

        System.out.println("\nAfter put(a, 3)");
        System.out.println("Using a  : " + identity.get(a)); // 3
        System.out.println("Using b  : " + identity.get(b)); // 2


        // ---------------------------------------------------------
        // Does containsValue() also use ==?
        // ---------------------------------------------------------

        IdentityHashMap<String, String> status = new IdentityHashMap<>();

        String active = new String("Active");
        String sameText = new String("Active");

        status.put(a, active);
        status.put(b, active); // A value can be shared.

        System.out.println("\nSame Object : " + status.containsValue(active));   // true
        System.out.println("Same Text   : " + status.containsValue(sameText)); // false

        status.put(null, "Unknown");
        status.put(null, null); // One null key. Multiple null values are allowed.

        System.out.println("Has Null Key?   " + status.containsKey(null));   // true
        System.out.println("Has Null Value? " + status.containsValue(null)); // true

        // Iteration order can vary. Coordinate shared writes between threads.


        /*
         * ==========================================================
         *                      Constructors (3)
         * ==========================================================
         */

        // ---------------------------------------------------------
        // IdentityHashMap()
        // ---------------------------------------------------------

        IdentityHashMap<String, Integer> map1 = new IdentityHashMap<>();

        map1.put(a, 10);
        map1.put(b, 20);

        System.out.println("\nIdentityHashMap()");
        System.out.println("Size : " + map1.size()); // 2


        // ---------------------------------------------------------
        // IdentityHashMap(int expectedMaxSize)
        // ---------------------------------------------------------

        IdentityHashMap<String, Integer> map2 = new IdentityHashMap<>(50);

        System.out.println("\nIdentityHashMap(int expectedMaxSize)");
        System.out.println("Before putAll() : " + map2.size()); // 0, space planned for 50 pairs.

        map2.putAll(map1);

        System.out.println("After putAll()  : " + map2.size()); // 2


        // ---------------------------------------------------------
        // IdentityHashMap(Map)
        // ---------------------------------------------------------

        // The copied map still recognizes the original key references a and b.

        IdentityHashMap<String, Integer> map3 = new IdentityHashMap<>(map1);

        System.out.println("\nIdentityHashMap(Map)");
        System.out.println("Using a : " + map3.get(a)); // 10
        System.out.println("Using b : " + map3.get(b)); // 20
        System.out.println("Using c : " + map3.get(c)); // null


        /*
         * ==========================================================
         *         IdentityHashMap Specific Method - clone()
         * ==========================================================
         */

        // Shallow copy. The same objects serve as keys in both maps.

        @SuppressWarnings("unchecked")
        IdentityHashMap<String, Integer> copy = (IdentityHashMap<String, Integer>) map1.clone();

        System.out.println("\nBefore Removing a");
        System.out.println("Original Size : " + map1.size()); // 2
        System.out.println("Clone Size    : " + copy.size()); // 2

        copy.remove(a);

        System.out.println("\nAfter Removing a from the Clone");
        System.out.println("Original Size : " + map1.size()); // 2
        System.out.println("Clone Size    : " + copy.size()); // 1
        System.out.println("Clone has b?  " + copy.containsKey(b)); // true


        /*
         * ==========================================================
         *                     Identity Hash Code
         * ==========================================================
         */

        System.out.println("\nString Hash of a   : " + a.hashCode());
        System.out.println("String Hash of b   : " + b.hashCode());
        System.out.println("Identity Hash of a : " + System.identityHashCode(a));
        System.out.println("Identity Hash of b : " + System.identityHashCode(b));

        // An identity hash helps find a starting slot. If occupied by a different
        // key, the search moves along the table. This is called linear probing.
        // Even identity hashes can collide. Only == confirms the same object.


        /*
         * ==========================================================
         *             Common Mistake - Shared References
         * ==========================================================
         */

        String x = "Java";
        String y = "Java";

        System.out.println("\nSame String Literal? " + (x == y)); // true, both use the same literal.

        Integer smallA = 100;
        Integer smallB = 100;
        Integer largeA = 200;
        Integer largeB = 200;

        System.out.println("Same Object for 100? " + (smallA == smallB));    // true, cached.
        System.out.println("Same Object for 200? " + (largeA == largeB));    // Depends on caching.
        System.out.println("Same Numeric Value?  " + largeA.equals(largeB)); // true

        // For ordinary roll numbers, use HashMap. We want equal numbers to match.


        /*
         * ==========================================================
         *          Practice - Tracking Two Separate Objects
         * ==========================================================
         */

        // Two lists can have equal contents. Suppose we need to visit each list once.

        List<String> first = new ArrayList<>();
        List<String> second = new ArrayList<>();

        first.add("Java");
        second.add("Java");

        IdentityHashMap<List<String>, String> visited = new IdentityHashMap<>();

        visited.put(first, "First List");
        visited.put(second, "Second List");

        System.out.println("\nEqual Contents? " + first.equals(second)); // true
        System.out.println("Objects Visited : " + visited.size());     // 2

        for (Map.Entry<List<String>, String> entry : visited.entrySet()) {
            System.out.println(entry.getValue() + " -> " + entry.getKey());
        }

        // The same idea is useful when tracking visited objects in an object graph.

        System.out.println("\nIdentityHashMap Implementation Completed.");

    }
}
