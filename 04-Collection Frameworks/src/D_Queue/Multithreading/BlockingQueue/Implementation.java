package D_Queue.Multithreading.BlockingQueue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        /**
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

        // Removing an item creates space for another producer.
        System.out.println("Take: " + queue.take()); // 10
        System.out.println("Offer after take: " + queue.offer(30)); // true

        // Timed methods wait only up to the supplied duration.
        System.out.println("Timed poll: " + queue.poll(1, TimeUnit.SECONDS));

        /**
         * ==========================================================
         *                 SIMPLE PRODUCER-CONSUMER
         * ==========================================================
         * A sentinel value tells the consumer that production is done.
         * The queue is bounded, so put() may wait when it is full.
         */

        BlockingQueue<String> workQueue = new ArrayBlockingQueue<>(2);
        String stopSignal = "STOP";

        Thread producer = new Thread(() -> {
            try {
                workQueue.put("Task-A");
                workQueue.put("Task-B");
                workQueue.put(stopSignal);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });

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
        });

        consumer.start();
        producer.start();
        producer.join();
        consumer.join();
    }
}
