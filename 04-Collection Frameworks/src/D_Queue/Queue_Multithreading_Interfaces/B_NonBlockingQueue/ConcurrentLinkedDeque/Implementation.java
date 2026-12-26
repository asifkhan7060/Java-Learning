package D_Queue.Queue_Multithreading_Interfaces.B_NonBlockingQueue.ConcurrentLinkedDeque;

import java.util.concurrent.ConcurrentLinkedDeque;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // ==========================================================
        // Inserting, examining and removing at both ends
        // ==========================================================

        ConcurrentLinkedDeque<Integer> deque = new ConcurrentLinkedDeque<>();

        deque.offerFirst(20);
        deque.offerFirst(10);
        deque.offerLast(30);
        deque.offerLast(40);

        System.out.println("Deque: " + deque); // [10, 20, 30, 40]
        System.out.println("Front: " + deque.peekFirst());       // 10
        System.out.println("Rear: " + deque.peekLast());         // 40
        System.out.println("Poll first: " + deque.pollFirst()); // 10
        System.out.println("Poll last: " + deque.pollLast());   // 40
        System.out.println("Remaining: " + deque);              // [20, 30]

        // ----------------------------------------------------------
        // Two producers add at opposite ends
        // ----------------------------------------------------------

        Thread urgent = new Thread(() -> deque.offerFirst(5));
        Thread regular = new Thread(() -> deque.offerLast(35));
        urgent.start();
        regular.start();
        urgent.join();
        regular.join();

        // The two inserts affect different ends, so either can run first.
        System.out.println("After both producers: " + deque); // [5, 20, 30, 35]

        // ----------------------------------------------------------
        // ConcurrentLinkedDeque(Collection c) and stack operations
        // ----------------------------------------------------------

        ConcurrentLinkedDeque<Integer> copy = new ConcurrentLinkedDeque<>(deque);
        copy.push(1);
        System.out.println("Pop: " + copy.pop()); // 1
        System.out.println("Original: " + deque);

        copy.clear();
        System.out.println("Empty front: " + copy.pollFirst()); // null
        System.out.println("Empty rear: " + copy.pollLast());   // null

        /*
         * This Deque is thread-safe and non-blocking. A poll from an
         * empty deque returns null immediately; it does not wait.
         */
    }
}
