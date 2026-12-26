package D_Queue.Queue.LinkedList;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Implementation {

    public static void main(String[] args) {

        /**
         * ==========================================================
         *                LINKEDLIST AS A QUEUE
         * ==========================================================
         * LinkedList implements Deque, and Deque extends Queue.
         * Therefore, LinkedList can be stored in a Queue reference.
         */

        Queue<Integer> queue = new LinkedList<>();

        // FIFO: insert at rear, remove from front.
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);          // [10, 20, 30]
        System.out.println("Head: " + queue.peek());    // 10
        System.out.println("Removed: " + queue.poll()); // 10
        System.out.println("After poll: " + queue);     // [20, 30]

        /**
         * ==========================================================
         *                 LINKEDLIST AS A DEQUE
         * ==========================================================
         * Use a Deque reference when both ends are required.
         */

        Deque<Integer> deque = new LinkedList<>();

        deque.offerFirst(20);
        deque.offerFirst(10);
        deque.offerLast(30);
        deque.offerLast(40);

        System.out.println("\nDeque: " + deque); // [10, 20, 30, 40]
        System.out.println("First: " + deque.peekFirst());
        System.out.println("Last: " + deque.peekLast());

        System.out.println("Removed first: " + deque.pollFirst()); // 10
        System.out.println("Removed last: " + deque.pollLast());   // 40
        System.out.println("Remaining: " + deque);                 // [20, 30]

        /**
         * ==========================================================
         *                  LINKEDLIST AS A STACK
         * ==========================================================
         * Deque also provides push() and pop() for LIFO behavior.
         */

        Deque<Integer> stack = new LinkedList<>();
        stack.push(100);
        stack.push(200);
        stack.push(300);

        System.out.println("\nStack: " + stack);
        System.out.println("Popped: " + stack.pop()); // 300
        System.out.println("Remaining: " + stack);

        /**
         * IMPORTANT:
         * - Queue reference exposes Queue methods only.
         * - Deque reference exposes Queue + Deque methods.
         * - LinkedList also implements List, but index-based access
         *   is not the purpose of this Queue demonstration.
         * - LinkedList permits null, but null is best avoided in Queue
         *   code because poll()/peek() also use null to signal empty.
         */
    }
}
