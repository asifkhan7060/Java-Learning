package E_Map.ConcurrentMap;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {
        conditionalUpdates();
        computeAndTraverse();
        countWithTwoWorkers();
    }

    // ==========================================================
    // 1. Conditional operations on a single mapping
    // ==========================================================

    private static void conditionalUpdates() {
        ConcurrentMap<Integer, String> status = new ConcurrentHashMap<>();
        System.out.println("First put: " + status.putIfAbsent(101, "Pending")); // null
        System.out.println("Second put: " + status.putIfAbsent(101, "New"));    // Pending

        boolean first = status.replace(101, "Pending", "Running");
        boolean again = status.replace(101, "Pending", "Running");
        System.out.println("First claim: " + first);  // true
        System.out.println("Second claim: " + again); // false
        System.out.println("Previous state: " + status.replace(101, "Done")); // Running
        System.out.println("Remove running: " + status.remove(101, "Running")); // false
        System.out.println("Remove done: " + status.remove(101, "Done"));       // true
        System.out.println("Current status: " + status.getOrDefault(101, "Missing"));
    }

    // ==========================================================
    // 2. Updating and traversing a ConcurrentMap
    // ==========================================================

    private static void computeAndTraverse() {
        ConcurrentMap<Integer, String> map = new ConcurrentHashMap<>();
        map.put(1, "Java");
        map.compute(1, (k, v) -> v + " Programming");
        map.computeIfAbsent(2, k -> "Python");
        map.computeIfAbsent(2, k -> "Kotlin"); // Already present
        map.computeIfPresent(2, (k, v) -> v + " 3");
        map.computeIfPresent(99, (k, v) -> "Skipped");
        map.merge(2, " Tutorial", String::concat);
        map.merge(3, "Go", String::concat);
        System.out.println("\nMerged value: " + map.get(2)); // Python 3 Tutorial

        // These bulk operations do not freeze the map while they run.
        map.replaceAll((key, value) -> value.toUpperCase(Locale.ROOT));
        map.forEach((id, value) -> System.out.println(id + " -> " + value));
        System.out.println("Keys: " + map.keySet());
        System.out.println("Values: " + map.values());
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("Entry: " + entry);
        }
        Iterator<Map.Entry<Integer, String>> iterator = map.entrySet().iterator();
        while (iterator.hasNext()) System.out.println("Read: " + iterator.next());
        map.entrySet().stream().filter(e -> e.getKey() == 1).forEach(System.out::println);
    }

    // ==========================================================
    // 3. Two workers increment one counter
    // ==========================================================

    private static void countWithTwoWorkers() throws InterruptedException {
        ConcurrentMap<String, Integer> visits = new ConcurrentHashMap<>();
        Runnable count = () -> {
            for (int i = 0; i < 1_000; i++) {
                // Separate get() and put() calls could overwrite another update.
                visits.merge("home", 1, Integer::sum);
            }
        };

        Thread a = new Thread(count, "Worker-A");
        Thread b = new Thread(count, "Worker-B");
        a.start();
        b.start();
        a.join();
        b.join();

        // join() waits until both loops finish. merge() protects each update.
        int total = visits.getOrDefault("home", 0);
        System.out.println("\nVisits after both workers: " + total); // 2000
        if (total != 2_000) throw new AssertionError("Expected 2000 visits");
    }
}
