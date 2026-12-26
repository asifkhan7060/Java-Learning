package D_Queue.Multithreading.BlockingQueue.ArrayBlockingQueue;

import java.util.concurrent.ArrayBlockingQueue;

public class Implementation {

    public static void main(String[] args) {

        /**
         * ArrayBlockingQueue is a bounded FIFO BlockingQueue backed by
         * a fixed-size array. Its capacity is required at construction.
         */

        ArrayBlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);
        System.out.println("Offer when full: " + queue.offer(40)); // false
        System.out.println("Remaining capacity: " + queue.remainingCapacity());
        System.out.println("Poll: " + queue.poll());
        System.out.println("After poll: " + queue);

        /**
         * Fairness option:
         * false (default) does not guarantee waiting threads access
         * in arrival order. true favors threads waiting longest.
         */

        ArrayBlockingQueue<String> fairQueue =
                new ArrayBlockingQueue<>(5, true);
        fairQueue.offer("A");
        fairQueue.offer("B");
        System.out.println("Fair queue: " + fairQueue);

        /**
         * Constructors:
         * ArrayBlockingQueue(int capacity)
         * ArrayBlockingQueue(int capacity, boolean fair)
         * ArrayBlockingQueue(int capacity, boolean fair,
         *                    Collection<? extends E> collection)
         */
    }
}
