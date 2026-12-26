package D_Queue.Deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class Implementation {

    public static void main(String[] args) {

        /**
         * ==========================================================
         *              METHODS INHERITED FROM COLLECTION
         * ==========================================================
         * General Collection methods are covered in A_Collection.
         */

        /**
         * ==========================================================
         *                METHODS INHERITED FROM QUEUE
         * ==========================================================
         * add(e) / offer(e)
         * remove() / poll()
         * element() / peek()
         */

        /**
         * ==========================================================
         *                    DEQUE METHODS
         * ==========================================================
         * addFirst(e) / addLast(e)
         * offerFirst(e) / offerLast(e)
         * removeFirst() / removeLast()
         * pollFirst() / pollLast()
         * getFirst() / getLast()
         * peekFirst() / peekLast()
         * push(e) / pop()
         * removeFirstOccurrence(o) / removeLastOccurrence(o)
         * descendingIterator()
         */

        Deque<Integer> deque = new ArrayDeque<>();

        // Insert at both ends.
        deque.offerFirst(20);
        deque.offerFirst(10);
        deque.offerLast(30);
        deque.offerLast(40);
        System.out.println("Deque: " + deque); // [10, 20, 30, 40]

        // Examine both ends without removing.
        System.out.println("First: " + deque.peekFirst()); // 10
        System.out.println("Last: " + deque.peekLast());   // 40

        // Remove from both ends.
        System.out.println("Removed first: " + deque.pollFirst()); // 10
        System.out.println("Removed last: " + deque.pollLast());   // 40
        System.out.println("Remaining: " + deque);                // [20, 30]

        // ----------------------------------------------------------
        // Queue (FIFO) behavior
        // ----------------------------------------------------------

        Deque<Integer> queue = new ArrayDeque<>();
        queue.offerLast(1);
        queue.offerLast(2);
        queue.offerLast(3);
        System.out.println("\nQueue behavior, remove: " + queue.pollFirst()); // 1

        // ----------------------------------------------------------
        // Stack (LIFO) behavior
        // ----------------------------------------------------------

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(100);
        stack.push(200);
        stack.push(300);
        System.out.println("Stack: " + stack);
        System.out.println("Pop: " + stack.pop()); // 300

        /**
         * NOTE:
         * push(e) inserts at the front and pop() removes from the front.
         * That is why the pair follows LIFO behavior.
         */
    }
}
