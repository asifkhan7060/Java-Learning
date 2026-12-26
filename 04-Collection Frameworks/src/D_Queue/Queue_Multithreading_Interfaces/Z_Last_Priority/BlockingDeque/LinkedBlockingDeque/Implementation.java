package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.BlockingDeque.LinkedBlockingDeque;

import java.util.List;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // ==========================================================
        // BlockingDeque extends both BlockingQueue and Deque.
        // ==========================================================

        BlockingDeque<Integer> deque = new LinkedBlockingDeque<>(3);

        deque.putLast(10);
        deque.putLast(20);
        deque.putFirst(5);

        System.out.println("Deque: " + deque); // [5, 10, 20]
        System.out.println("Offer first when full: " + deque.offerFirst(1)); // false

        System.out.println("Take first: " + deque.takeFirst()); // 5
        deque.putFirst(1);
        System.out.println("Take last: " + deque.takeLast());   // 20
        System.out.println("Remaining: " + deque);             // [1, 10]

        // ----------------------------------------------------------
        // Other constructors and the choice of removal end
        // ----------------------------------------------------------

        BlockingDeque<Integer> fifo = new LinkedBlockingDeque<>();
        fifo.putLast(10);
        fifo.putLast(20);
        System.out.println("FIFO: " + fifo.takeFirst()); // 10

        BlockingDeque<Integer> lifo = new LinkedBlockingDeque<>(List.of(10, 20));
        System.out.println("LIFO: " + lifo.takeLast());  // 20
        System.out.println("Remaining front: " + lifo.peekFirst()); // 10

        // takeFirst() waits when empty. pollFirst() returns null in that case.
        lifo.clear();
        System.out.println("Empty front: " + lifo.pollFirst()); // null
    }
}
