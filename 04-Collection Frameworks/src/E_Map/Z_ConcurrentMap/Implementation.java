package E_Map.Z_ConcurrentMap;

import java.util.concurrent.*;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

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
         *             Basic ConcurrentMap Implementation
         * ==========================================================
         */

        // Read this example after learning Thread, Runnable and join().
        // ConcurrentMap extends Map. You already know these method names.
        // Here the check and the change can happen together as one atomic operation.

        ConcurrentMap<Integer, String> jobs = new ConcurrentHashMap<>();

        // Key   -> Job ID
        // Value -> Current status of the job


        /*
         * ==========================================================
         *                    Conditional Updates
         * ==========================================================
         */

        // ---------------------------------------------------------
        // putIfAbsent(key, value)
        // ---------------------------------------------------------

        // Register job 101 only once.

        String first = jobs.putIfAbsent(101, "Pending");

        System.out.println("First Call Returned  : " + first); // null, job just added.
        System.out.println("After First Call     : " + jobs);  // {101=Pending}

        String second = jobs.putIfAbsent(101, "New");

        System.out.println("Second Call Returned : " + second); // Pending
        System.out.println("After Second Call    : " + jobs);   // {101=Pending}


        // ---------------------------------------------------------
        // replace(key, oldValue, newValue)
        // ---------------------------------------------------------

        // Two workers try to claim the same job. Only a Pending job can be claimed.

        System.out.println("\nBefore replace() : " + jobs);

        boolean workerA = jobs.replace(101, "Pending", "Running");
        boolean workerB = jobs.replace(101, "Pending", "Running");

        System.out.println("Worker A got the job? " + workerA); // true
        System.out.println("Worker B got the job? " + workerB); // false
        System.out.println("After replace()  : " + jobs); // {101=Running}


        // ---------------------------------------------------------
        // replace(key, newValue)
        // ---------------------------------------------------------

        // The job is finished. Replace its status and read the old value.

        String previous = jobs.replace(101, "Done");

        System.out.println("\nOld Status     : " + previous);      // Running
        System.out.println("Current Status : " + jobs.get(101)); // Done
        System.out.println("Missing Job    : " + jobs.replace(102, "Done")); // null


        // ---------------------------------------------------------
        // remove(key, expectedValue)
        // ---------------------------------------------------------

        // A worker should remove a job only if the status still matches.

        System.out.println("\nBefore remove()   : " + jobs);
        System.out.println("Remove Running?   : " + jobs.remove(101, "Running")); // false
        System.out.println("Remove Done?      : " + jobs.remove(101, "Done"));    // true
        System.out.println("After remove()    : " + jobs); // {}


        // ---------------------------------------------------------
        // getOrDefault()
        // ---------------------------------------------------------

        System.out.println("\nJob 101 : " + jobs.getOrDefault(101, "Missing")); // Missing
        System.out.println("Size    : " + jobs.size()); // 0, the fallback was only read.


        /*
         * ==========================================================
         *               Updating One Mapping at a Time
         * ==========================================================
         */

        // Count visits to each page. Each update below is atomic for its key
        // in ConcurrentHashMap. Keep the calculation short and avoid writing
        // to the same map from inside the function.

        ConcurrentMap<String, Integer> visits = new ConcurrentHashMap<>();

        visits.put("home", 10);


        // ---------------------------------------------------------
        // compute()
        // ---------------------------------------------------------

        // Java passes null as the old count if the page is missing.

        System.out.println("\nBefore compute() : " + visits);

        visits.compute("home", (page, count) -> {
            if (count == null) {
                return 0;
            }
            return count + 2;
        });

        System.out.println("After compute()  : " + visits); // {home=12}


        // ---------------------------------------------------------
        // computeIfAbsent()
        // ---------------------------------------------------------

        visits.computeIfAbsent("home", page -> 5); // Keeps 12.
        visits.computeIfAbsent("shop", page -> 5); // Starts at 5.

        System.out.println("\nAfter computeIfAbsent()");
        System.out.println("Home : " + visits.get("home")); // 12
        System.out.println("Shop : " + visits.get("shop")); // 5


        // ---------------------------------------------------------
        // computeIfPresent()
        // ---------------------------------------------------------

        visits.computeIfPresent("shop", (page, count) -> count * 2);
        visits.computeIfPresent("cart", (page, count) -> count * 2); // Missing, so skipped.

        System.out.println("\nAfter computeIfPresent()");
        System.out.println("Shop : " + visits.get("shop")); // 10
        System.out.println("Cart : " + visits.get("cart")); // null


        // ---------------------------------------------------------
        // merge()
        // ---------------------------------------------------------

        // Integer::sum means (oldCount, incoming) -> oldCount + incoming.

        visits.merge("home", 1, Integer::sum); // 12 + 1
        visits.merge("cart", 1, Integer::sum); // First visit.

        System.out.println("\nAfter merge()");
        System.out.println("Home : " + visits.get("home")); // 13
        System.out.println("Cart : " + visits.get("cart")); // 1


        // ---------------------------------------------------------
        // replaceAll() and forEach()
        // ---------------------------------------------------------

        // Entries are updated individually. Other threads may see some changes
        // before the rest are finished. Traversal order can vary.

        System.out.println("\nBefore replaceAll() : " + visits);

        visits.replaceAll((page, count) -> count + 1);

        System.out.println("After replaceAll()");

        visits.forEach((page, count) -> System.out.println(page + " -> " + count));

        // home -> 14, shop -> 11, cart -> 2
        // Updating two different keys together would need separate coordination.


        /*
         * ==========================================================
         *      Why can get() followed by put() lose an update?
         * ==========================================================
         */

        // Simulate one possible order of events. Both workers read before either writes.

        ConcurrentMap<String, Integer> counter = new ConcurrentHashMap<>();

        counter.put("home", 10);

        int readByA = counter.get("home"); // 10
        int readByB = counter.get("home"); // 10

        counter.put("home", readByA + 1); // A writes 11.
        counter.put("home", readByB + 1); // B also writes 11.

        System.out.println("\nTwo Visits using Separate Reads and Writes");
        System.out.println("Expected : 12");
        System.out.println("Actual   : " + counter.get("home")); // 11

        // Try the same two visits again, starting from 10.

        counter.put("home", 10);

        counter.merge("home", 1, Integer::sum); // 10 -> 11
        counter.merge("home", 1, Integer::sum); // 11 -> 12

        System.out.println("Using merge() : " + counter.get("home")); // 12


        /*
         * ==========================================================
         *           Two Threads Updating the Same Counter
         * ==========================================================
         */

        // Start a fresh counter. Each worker records 1000 visits.

        ConcurrentMap<String, Integer> shared = new ConcurrentHashMap<>();

        Runnable countVisits = () -> {

            for (int i = 0; i < 1000; i++) {
                shared.merge("home", 1, Integer::sum);
            }
        };

        Thread a = new Thread(countVisits, "Worker A");
        Thread b = new Thread(countVisits, "Worker B");

        a.start();
        b.start();

        // join() makes main wait for both workers before printing the result.
        // merge() protects each increment while they are running.

        a.join();
        b.join();

        int total = shared.getOrDefault("home", 0);

        System.out.println("\nExpected Visits : " + (1000 + 1000));
        System.out.println("Actual Visits   : " + total); // 2000

        assert total == 2000;

        System.out.println("\nConcurrentMap Implementation Completed.");

    }
}
