package D_Queue.Queue_Multithreading_Interfaces.A_BlockingQueue.LinkedBlockingQueue;

import java.util.concurrent.LinkedBlockingQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // =======================================================
        // LinkedBlockingQueue - linked nodes and FIFO
        // =======================================================
        // The explicit limit controls how much work can wait in the queue.

        /*
         * LinkedBlockingQueue is a FIFO BlockingQueue backed by linked
         * nodes. It can be bounded by supplying a capacity.
         */

        LinkedBlockingQueue<String> queue = new LinkedBlockingQueue<>(2);

        queue.put("Download");
        queue.put("Process");
        System.out.println("Queue: " + queue);
        System.out.println("Remaining capacity: " + queue.remainingCapacity());

        System.out.println("Take: " + queue.take());
        queue.put("Upload");
        System.out.println("After adding: " + queue);

        /*
         * Constructors:
         * LinkedBlockingQueue()                         → very large default bound
         * LinkedBlockingQueue(int capacity)             → explicit bound
         * LinkedBlockingQueue(Collection<? extends E>)  → from collection
         *
         * Prefer an explicit capacity when application memory and
         * workload should be controlled.
         */

        // =======================================================
        // Default and collection constructors
        // =======================================================

        LinkedBlockingQueue<String> empty = new LinkedBlockingQueue<>();
        System.out.println("\nDefault remaining capacity : " + empty.remainingCapacity());
        // Integer.MAX_VALUE is an upper bound. No large array is allocated.

        LinkedBlockingQueue<String> copy = new LinkedBlockingQueue<>(queue);
        System.out.println("Copied elements : " + copy); // [Process, Upload]
        System.out.println("Can original accept more? " + queue.offer("Save")); // false
        System.out.println("Can copy accept more? " + copy.offer("Save"));      // true
        // The collection constructor copies elements, not the old capacity.
    }
}
