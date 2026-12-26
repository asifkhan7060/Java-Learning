package D_Queue.Z_Last_Priority.ConcurrentLinkedDeque;

import java.util.concurrent.ConcurrentLinkedDeque;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        ConcurrentLinkedDeque<Integer> deque = new ConcurrentLinkedDeque<>();

        deque.offerFirst(20);
        deque.offerFirst(10);
        deque.offerLast(30);
        deque.offerLast(40);

        System.out.println("Deque: " + deque); // [10, 20, 30, 40]
        System.out.println("Poll first: " + deque.pollFirst()); // 10
        System.out.println("Poll last: " + deque.pollLast());   // 40
        System.out.println("Remaining: " + deque);              // [20, 30]

        Thread producer = new Thread(() -> {
            deque.offerFirst(5);
            deque.offerLast(35);
        });

        producer.start();
        producer.join();

        System.out.println("After concurrent producer: " + deque);

        /**
         * This Deque is thread-safe and non-blocking. A poll from an
         * empty deque returns null immediately; it does not wait.
         */
    }
}
