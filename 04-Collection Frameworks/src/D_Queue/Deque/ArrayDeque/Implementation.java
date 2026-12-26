package D_Queue.Deque.ArrayDeque;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class Implementation {

    public static void main(String[] args) {

        /**
         * ==========================================================
         *                 ARRAYDEQUE CONSTRUCTORS
         * ==========================================================
         */

        ArrayDeque<Integer> defaultDeque = new ArrayDeque<>();
        ArrayDeque<Integer> expectedSizeDeque = new ArrayDeque<>(20);
        ArrayDeque<Integer> copiedDeque = new ArrayDeque<>(java.util.List.of(1, 2, 3));

        System.out.println("Default: " + defaultDeque);
        System.out.println("Expected size: " + expectedSizeDeque);
        System.out.println("Copied: " + copiedDeque);

        /**
         * ==========================================================
         *                   ARRAYDEQUE AS QUEUE
         * ==========================================================
         */

        Queue<String> queue = new ArrayDeque<>();
        queue.offer("First");
        queue.offer("Second");
        queue.offer("Third");

        System.out.println("\nQueue: " + queue);
        System.out.println("Next: " + queue.peek());
        System.out.println("Processed: " + queue.poll());
        System.out.println("Remaining: " + queue);

        /**
         * ==========================================================
         *                   ARRAYDEQUE AS DEQUE
         * ==========================================================
         */

        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(20);
        deque.addFirst(10);
        deque.addLast(30);
        deque.addLast(40);

        System.out.println("\nDeque: " + deque);
        System.out.println("Remove front: " + deque.removeFirst()); // 10
        System.out.println("Remove rear: " + deque.removeLast());   // 40
        System.out.println("Remaining: " + deque);                 // [20, 30]

        /**
         * ==========================================================
         *                   ARRAYDEQUE AS STACK
         * ==========================================================
         */

        Deque<String> stack = new ArrayDeque<>();
        stack.push("Java");
        stack.push("Collections");
        stack.push("Deque");

        System.out.println("\nStack: " + stack);
        System.out.println("Pop: " + stack.pop()); // Deque

        /**
         * IMPORTANT:
         * - ArrayDeque allows duplicates but rejects null.
         * - It does not support index-based access.
         * - It is not thread-safe.
         * - Use Queue or Deque as the reference type when possible.
         */
    }
}
