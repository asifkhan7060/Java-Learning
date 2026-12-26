package D_Queue.Multithreading.BlockingQueue.LinkedBlockingQueue;

import java.util.concurrent.LinkedBlockingQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        /**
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

        /**
         * Constructors:
         * LinkedBlockingQueue()                         → very large default bound
         * LinkedBlockingQueue(int capacity)             → explicit bound
         * LinkedBlockingQueue(Collection<? extends E>)  → from collection
         *
         * Prefer an explicit capacity when application memory and
         * workload should be controlled.
         */
    }
}
