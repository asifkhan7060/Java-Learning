package D_Queue.Queue_Multithreading_Interfaces.A_BlockingQueue;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        /*
         * ==========================================================
         *                    BLOCKINGQUEUE METHODS
         * ==========================================================
         * put(e)                   → waits while full
         * take()                   → waits while empty
         * offer(e, time, unit)     → waits up to a time limit
         * poll(time, unit)         → waits up to a time limit
         * remainingCapacity()      → available capacity estimate
         * drainTo(collection)      → transfers available elements
         */

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

        queue.put(10);
        queue.put(20);
        System.out.println("Queue: " + queue);
        System.out.println("Remaining capacity: " + queue.remainingCapacity());

        // Immediate offer does not wait when the bounded queue is full.
        System.out.println("Offer while full: " + queue.offer(30)); // false

        // ----------------------------------------------------------
        // Three ways to handle a full queue
        // ----------------------------------------------------------

        try {
            queue.add(30);
        } catch (IllegalStateException full) {
            System.out.println("add(30): IllegalStateException");
        }

        boolean added = queue.offer(30, 50, TimeUnit.MILLISECONDS);
        System.out.println("Timed offer: " + added); // false

        // A put(30) here would wait forever in this single-threaded part.
        // Removing an item creates space for another producer.
        System.out.println("Take: " + queue.take()); // 10
        System.out.println("Offer after take: " + queue.offer(30)); // true

        // Timed methods wait only up to the supplied duration.
        System.out.println("Timed poll: " + queue.poll(1, TimeUnit.SECONDS));

        // ----------------------------------------------------------
        // Take a batch, then try to read from the empty queue
        // ----------------------------------------------------------

        queue.put(40); // [30, 40]
        List<Integer> batch = new ArrayList<>();
        int moved = queue.drainTo(batch, 1);
        System.out.println("Moved " + moved + " item: " + batch); // [30]
        queue.drainTo(batch);
        System.out.println("Complete batch: " + batch);           // [30, 40]
        System.out.println("Empty timed poll: "
                + queue.poll(50, TimeUnit.MILLISECONDS));         // null

        /*
         * ==========================================================
         *                 SIMPLE PRODUCER-CONSUMER
         * ==========================================================
         * A sentinel value tells the consumer that production is done.
         * The queue is bounded, so put() may wait when it is full.
         */

        BlockingQueue<String> workQueue = new ArrayBlockingQueue<>(2);
        // Reserve STOP for shutdown. This example has one consumer.
        String stopSignal = "STOP";

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    String task = workQueue.take();
                    if (stopSignal.equals(task)) {
                        break;
                    }
                    System.out.println("Processing: " + task);
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }, "Printer");

        // The main thread is the producer. No sleep is needed.
        consumer.start();
        try {
            workQueue.put("Task-A");
            workQueue.put("Task-B");
            workQueue.put(stopSignal);
            consumer.join();
        } finally {
            // If the producer is interrupted, release a waiting consumer.
            if (consumer.isAlive()) {
                consumer.interrupt();
            }
        }
    }
}
