package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.PriorityBlockingQueue;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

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

        // ----------------------------------------------------------
        // Max-priority behavior with Comparator
        // ----------------------------------------------------------
        PriorityBlockingQueue<Integer> maxQueue =
                new PriorityBlockingQueue<>(11, Comparator.reverseOrder());
        maxQueue.offer(10);
        maxQueue.offer(40);
        maxQueue.offer(20);

        System.out.println("Max-priority head: " + maxQueue.take()); // 40

        // ----------------------------------------------------------
        // Initial capacity vs a fixed limit
        // ----------------------------------------------------------

        PriorityBlockingQueue<Integer> growing = new PriorityBlockingQueue<>(1);
        growing.put(7);
        growing.put(2); // The initial capacity of 1 does not block this insert.
        System.out.println("Items stored: " + growing.size()); // 2

        PriorityBlockingQueue<Integer> copy =
                new PriorityBlockingQueue<>(List.of(30, 10, 10));
        System.out.println("First two: " + copy.take() + ", " + copy.take()); // 10, 10

        /*
         * IMPORTANT:
         * - It does not have a fixed capacity limit like ArrayBlockingQueue.
         * - put() does not wait for space because the queue is unbounded.
         * - take() waits while the queue is empty.
         * - Iterator order is not guaranteed to be priority order.
         */
    }
}
