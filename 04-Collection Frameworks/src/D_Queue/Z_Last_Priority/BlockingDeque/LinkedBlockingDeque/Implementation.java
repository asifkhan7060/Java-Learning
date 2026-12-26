package D_Queue.Z_Last_Priority.BlockingDeque.LinkedBlockingDeque;

import java.util.concurrent.LinkedBlockingDeque;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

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

        /**
         * Constructors:
         * LinkedBlockingDeque()
         * LinkedBlockingDeque(int capacity)
         * LinkedBlockingDeque(Collection<? extends E> collection)
         *
         * It implements BlockingDeque, which extends both
         * BlockingQueue and Deque.
         */
    }
}
