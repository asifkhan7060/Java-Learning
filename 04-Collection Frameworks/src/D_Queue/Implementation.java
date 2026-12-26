package D_Queue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Deque;
import java.util.LinkedList;

public class Implementation {

    public static void main(String[] args) {

        /*
         * ==========================================================
         *              METHODS INHERITED FROM COLLECTION
         * ==========================================================
         * Queue extends Collection, so Collection methods are also
         * available. Their general behavior is covered in A_Collection.
         *
         * addAll()          remove(Object)       removeAll()
         * retainAll()       removeIf()           contains()
         * containsAll()     size()               isEmpty()
         * clear()           toArray()            iterator()
         * stream()          parallelStream()     spliterator()
         */

        /*
         * ==========================================================
         *                    QUEUE INTERFACE
         * ==========================================================
         * Queue defines three important method pairs:
         *
         * add(e) / offer(e)       → Insert (at the tail for FIFO)
         * remove() / poll()       → Remove the head
         * element() / peek()      → Examine the head
         *
         * Use an interface reference so the code depends on Queue,
         * not on a particular implementation.
         */

        Queue<Integer> queue = new ArrayDeque<>();

        // ----------------------------------------------------------
        // add() and offer()
        // ----------------------------------------------------------

        System.out.println("add() and offer()");
        queue.add(10);
        queue.offer(20);
        queue.offer(30);
        System.out.println("Queue: " + queue); // [10, 20, 30]

        // ----------------------------------------------------------
        // element() and peek()
        // ----------------------------------------------------------

        System.out.println("\nelement() and peek()");
        System.out.println("element(): " + queue.element()); // 10
        System.out.println("peek(): " + queue.peek());       // 10
        System.out.println("Queue remains: " + queue);       // Not removed

        // ----------------------------------------------------------
        // remove() and poll()
        // ----------------------------------------------------------

        System.out.println("\nremove() and poll()");
        System.out.println("remove(): " + queue.remove()); // 10
        System.out.println("poll(): " + queue.poll());     // 20
        System.out.println("Remaining: " + queue);         // [30]

        // ----------------------------------------------------------
        // Empty Queue behavior
        // ----------------------------------------------------------

        queue.clear();
        System.out.println("\nEmpty Queue behavior");
        System.out.println("peek(): " + queue.peek()); // null
        System.out.println("poll(): " + queue.poll()); // null

        try {
            queue.element();
        } catch (java.util.NoSuchElementException exception) {
            System.out.println("element(): throws NoSuchElementException");
        }

        try {
            queue.remove();
        } catch (java.util.NoSuchElementException exception) {
            System.out.println("remove(): throws NoSuchElementException");
        }

        /*
         * NOTE:
         * add() and offer() can behave differently in a capacity-
         * restricted Queue. For example, ArrayBlockingQueue may reject
         * an insertion when full. That topic is covered in the
         * Queue_Multithreading_Interfaces/A_BlockingQueue folder.
         */

        // =======================================================
        // LinkedList as Queue and Deque
        // =======================================================

        // Same object, two reference types. No extra copy is made.
        Deque<String> documents = new LinkedList<>();
        Queue<String> printQueue = documents;

        printQueue.offer("Report");
        printQueue.offer("Invoice");
        printQueue.offer("Resume");
        System.out.println("\nLinkedList as Queue : " + printQueue);
        System.out.println("poll() : " + printQueue.poll()); // Report

        // printQueue.offerFirst("Urgent"); // Queue has no offerFirst().
        documents.offerFirst("Urgent");
        System.out.println("After offerFirst() : " + printQueue); // [Urgent, Invoice, Resume]
        System.out.println("pollLast() : " + documents.pollLast()); // Resume
        System.out.println("Remaining : " + printQueue);            // [Urgent, Invoice]
    }
}
