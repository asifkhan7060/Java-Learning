package D_Queue.Queue_Multithreading_Interfaces.B_NonBlockingQueue.ConcurrentLinkedDeque;

import java.util.concurrent.ConcurrentLinkedDeque;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // =======================================================
        // ConcurrentLinkedDeque - operations at both ends
        // =======================================================
        // The Deque methods are inherited. There is no takeFirst() or putLast().

        ConcurrentLinkedDeque<Integer> deque = new ConcurrentLinkedDeque<>();

        deque.offerFirst(20);
        deque.offerFirst(10);
        deque.offerLast(30);
        deque.offerLast(40);

        System.out.println("Deque: " + deque); // [10, 20, 30, 40]
        System.out.println("Poll first: " + deque.pollFirst()); // 10
        System.out.println("Poll last: " + deque.pollLast());   // 40
        System.out.println("Remaining: " + deque);              // [20, 30]

        // =======================================================
        // Insert a job at each end from another thread
        // =======================================================
        Thread producer = new Thread(() -> {
            deque.offerFirst(5);
            deque.offerLast(35);
        });

        producer.start();
        producer.join();

        System.out.println("After concurrent producer: " + deque); // [5, 20, 30, 35]

        /*
         * This Deque is thread-safe and non-blocking. A poll from an
         * empty deque returns null immediately; it does not wait.
         */

        // =======================================================
        // Collection constructor and stack operations
        // =======================================================

        ConcurrentLinkedDeque<Integer> copy = new ConcurrentLinkedDeque<>(deque);
        System.out.println("\nFront : " + copy.peekFirst()); // 5
        System.out.println("Rear  : " + copy.peekLast());   // 35

        copy.push(1); // addFirst(1)
        System.out.println("After push : " + copy); // [1, 5, 20, 30, 35]
        System.out.println("pop() : " + copy.pop()); // 1

        copy.clear();
        System.out.println("Empty pollFirst() : " + copy.pollFirst()); // null
        System.out.println("Empty pollLast()  : " + copy.pollLast());  // null
        System.out.println("Original : " + deque); // [5, 20, 30, 35]
    }
}
