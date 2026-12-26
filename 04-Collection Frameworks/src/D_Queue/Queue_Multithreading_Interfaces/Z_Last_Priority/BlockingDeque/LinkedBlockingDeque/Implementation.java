package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.BlockingDeque.LinkedBlockingDeque;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.TimeUnit;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // =======================================================
        // BlockingDeque - wait at either end
        // =======================================================
        // The linked implementation uses the same capacity for both ends.

        LinkedBlockingDeque<Integer> deque = new LinkedBlockingDeque<>(3);

        deque.putLast(10);
        deque.putLast(20);
        deque.putFirst(5);

        System.out.println("Deque: " + deque); // [5, 10, 20]
        System.out.println("Offer first when full: " + deque.offerFirst(1)); // false

        System.out.println("Take first: " + deque.takeFirst()); // 5
        deque.putFirst(1);
        System.out.println("Take last: " + deque.takeLast());   // 20
        System.out.println("Remaining: " + deque);             // [1, 10]

        /*
         * Constructors:
         * LinkedBlockingDeque()
         * LinkedBlockingDeque(int capacity)
         * LinkedBlockingDeque(Collection<? extends E> collection)
         *
         * It implements BlockingDeque, which extends both
         * BlockingQueue and Deque.
         */

        // =======================================================
        // Other constructors and immediate operations
        // =======================================================

        BlockingDeque<Integer> empty = new LinkedBlockingDeque<>();
        System.out.println("\nDefault remaining capacity : " + empty.remainingCapacity());

        BlockingDeque<Integer> copy = new LinkedBlockingDeque<>(deque);
        System.out.println("Front : " + copy.peekFirst()); // 1
        System.out.println("Rear : " + copy.peekLast());   // 10
        copy.offerLast(50);
        System.out.println("pollLast()  : " + copy.pollLast());  // 50
        System.out.println("pollFirst() : " + copy.pollFirst()); // 1

        // Wait up to a limit instead of waiting indefinitely.
        System.out.println("Timed poll on empty deque : "
                + empty.pollLast(20, TimeUnit.MILLISECONDS)); // null
    }
}
