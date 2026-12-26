package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.PriorityBlockingQueue;

import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // =======================================================
        // PriorityBlockingQueue - natural ordering
        // =======================================================
        // Like PriorityQueue, the default order puts the smallest number first.

        /*
         * PriorityBlockingQueue is a thread-safe priority queue.
         * It is effectively unbounded and uses priority ordering,
         * not FIFO insertion order.
         */

        PriorityBlockingQueue<Integer> minQueue = new PriorityBlockingQueue<>();
        minQueue.put(40);
        minQueue.put(10);
        minQueue.put(30);

        System.out.println("Head: " + minQueue.peek()); // 10
        System.out.println("Take: " + minQueue.take()); // 10

        System.out.print("Remaining priority order: ");
        while (!minQueue.isEmpty()) {
            System.out.print(minQueue.poll() + " ");
        }
        System.out.println();

        // =======================================================
        // Custom ordering with Comparator.reverseOrder()
        // =======================================================
        // Max-priority behavior with Comparator.
        PriorityBlockingQueue<Integer> maxQueue =
                new PriorityBlockingQueue<>(11, Comparator.reverseOrder());
        maxQueue.offer(10);
        maxQueue.offer(40);
        maxQueue.offer(20);

        System.out.println("Max-priority head: " + maxQueue.take()); // 40

        /*
         * IMPORTANT:
         * - It does not have a fixed capacity limit like ArrayBlockingQueue.
         * - put() does not wait for space because the queue is unbounded.
         * - take() waits while the queue is empty.
         * - Iterator order is not guaranteed to be priority order.
         */

        // =======================================================
        // Initial capacity and collection constructors
        // =======================================================

        PriorityBlockingQueue<Integer> jobs = new PriorityBlockingQueue<>(1);
        jobs.put(20);
        jobs.put(10);
        jobs.put(10); // Duplicate priorities are allowed.
        System.out.println("\nSize after three insertions : " + jobs.size()); // 3

        PriorityBlockingQueue<Integer> copy = new PriorityBlockingQueue<>(jobs);
        System.out.println("First from copy : " + copy.poll());   // 10
        System.out.println("Second from copy : " + copy.poll());  // 10
        System.out.println("Original size : " + jobs.size());     // 3
    }
}
