package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.SynchronousQueue;

import java.util.concurrent.SynchronousQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // =======================================================
        // SynchronousQueue - direct handoff
        // =======================================================
        // There is no buffer. Check the result before any consumer starts.

        SynchronousQueue<String> handoff = new SynchronousQueue<>();

        System.out.println("offer() without consumer : " + handoff.offer("Test")); // false
        System.out.println("Stored elements : " + handoff.size()); // 0
        System.out.println("poll() without producer : " + handoff.poll()); // null

        // -----------------------------------------------------
        // put() and take() must meet. Either thread can arrive first.
        // -----------------------------------------------------

        Thread consumer = new Thread(() -> {
            try {
                System.out.println("Consumer waiting...");
                String item = handoff.take();
                System.out.println("Consumer received: " + item);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();
        // The order of the waiting and handing-off messages may vary.

        System.out.println("Producer handing off item...");
        handoff.put("Message"); // Completes when consumer takes the item.
        consumer.join();

        /*
         * There is no storage buffer. put() and take() must meet for
         * the transfer to complete.
         */

        // =======================================================
        // Fairness constructor
        // =======================================================

        SynchronousQueue<String> fair = new SynchronousQueue<>(true);
        System.out.println("Fair queue capacity : " + fair.remainingCapacity()); // 0
        // Fairness affects access for waiting threads. It adds no storage.
    }
}
