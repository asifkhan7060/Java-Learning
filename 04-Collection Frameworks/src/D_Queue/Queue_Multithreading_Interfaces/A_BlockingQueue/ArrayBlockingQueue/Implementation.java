package D_Queue.Queue_Multithreading_Interfaces.A_BlockingQueue.ArrayBlockingQueue;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ArrayBlockingQueue is a bounded FIFO BlockingQueue backed by
         * a fixed-size array. Its capacity is required at construction.
         */

        // ----------------------------------------------------------
        // ArrayBlockingQueue(int capacity)
        // ----------------------------------------------------------

        ArrayBlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);
        System.out.println("Offer when full: " + queue.offer(40)); // false
        System.out.println("Remaining capacity: " + queue.remainingCapacity());
        System.out.println("Poll: " + queue.poll());
        System.out.println("After poll: " + queue);        // [20, 30]
        System.out.println("Retry 40: " + queue.offer(40)); // true
        System.out.println("After retry: " + queue);         // [20, 30, 40]

        /*
         * Fairness option:
         * false (default) does not guarantee waiting threads access
         * in arrival order. true favors threads waiting longest.
         */

        ArrayBlockingQueue<String> fairQueue =
                new ArrayBlockingQueue<>(5, true);
        fairQueue.offer("A");
        fairQueue.offer("B");
        System.out.println("Fair queue: " + fairQueue);

        // The flag controls waiting threads. Both queues keep items in FIFO order.

        // ----------------------------------------------------------
        // ArrayBlockingQueue(int capacity, boolean fair, Collection c)
        // ----------------------------------------------------------

        ArrayBlockingQueue<Integer> copy =
                new ArrayBlockingQueue<>(3, false, List.of(10, 20));
        System.out.println("\nInitial elements: " + copy);           // [10, 20]
        System.out.println("Items stored: " + copy.size());        // 2
        System.out.println("Free slots: " + copy.remainingCapacity()); // 1
    }
}
