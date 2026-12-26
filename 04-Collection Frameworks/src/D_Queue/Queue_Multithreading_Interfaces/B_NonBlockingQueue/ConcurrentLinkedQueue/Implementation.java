package D_Queue.Queue_Multithreading_Interfaces.B_NonBlockingQueue.ConcurrentLinkedQueue;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // ==========================================================
        // FIFO operations inherited from Queue
        // ==========================================================

        ConcurrentLinkedQueue<Integer> queue = new ConcurrentLinkedQueue<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);
        System.out.println("Peek: " + queue.peek());
        System.out.println("Poll: " + queue.poll());
        System.out.println("After poll: " + queue);

        // A producer can add work through the same thread-safe queue.
        Thread producer = new Thread(() -> {
            for (int i = 40; i <= 50; i += 10) {
                queue.offer(i);
            }
        });

        producer.start();
        producer.join();

        System.out.println("After producer: " + queue);

        // ----------------------------------------------------------
        // ConcurrentLinkedQueue(Collection c)
        // ----------------------------------------------------------

        ConcurrentLinkedQueue<Integer> copy = new ConcurrentLinkedQueue<>(queue);
        System.out.println("Copied items: " + copy);        // [20, 30, 40, 50]
        System.out.println("Removed 30? " + copy.remove(30)); // true
        System.out.println("Original: " + queue);            // [20, 30, 40, 50]

        // ----------------------------------------------------------
        // Two workers try to claim one item
        // ----------------------------------------------------------

        ConcurrentLinkedQueue<Integer> work = new ConcurrentLinkedQueue<>();
        work.offer(10);

        Runnable claim = () -> {
            // Avoid isEmpty() followed by remove(). Either worker can win.
            Integer item = work.poll();
            String name = Thread.currentThread().getName();
            System.out.println(name + " received " + item);
        };

        Thread first = new Thread(claim, "Worker A");
        Thread second = new Thread(claim, "Worker B");
        first.start();
        second.start();
        first.join();
        second.join();

        // One worker receives 10. The other gets null without waiting.
        // The worker names and print order may vary.
        System.out.println("Empty poll: " + work.poll()); // null
    }
}
