package D_Queue.Queue_Multithreading_Interfaces.B_NonBlockingQueue.ConcurrentLinkedQueue;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // =======================================================
        // ConcurrentLinkedQueue - FIFO
        // =======================================================
        // The Queue methods are inherited. There is no take() or put().

        ConcurrentLinkedQueue<Integer> queue = new ConcurrentLinkedQueue<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);
        System.out.println("Peek: " + queue.peek());
        System.out.println("Poll: " + queue.poll());
        System.out.println("After poll: " + queue);

        // =======================================================
        // Add work from a producer thread
        // =======================================================
        // join() is used only to make the final print predictable.
        Thread producer = new Thread(() -> {
            for (int i = 40; i <= 50; i += 10) {
                queue.offer(i);
            }
        });

        producer.start();
        producer.join();

        System.out.println("After producer: " + queue); // [20, 30, 40, 50]

        /*
         * Thread-safe does not mean blocking. poll() returns null
         * immediately when no element is available.
         */

        // =======================================================
        // Collection constructor, search and removal
        // =======================================================

        ConcurrentLinkedQueue<Integer> copy = new ConcurrentLinkedQueue<>(queue);
        System.out.println("\nContains 40 : " + copy.contains(40)); // true
        copy.remove(40); // remove(Object), not an index
        copy.add(60);
        System.out.println("Copy : " + copy); // [20, 30, 50, 60]

        // Here the producer is finished. While a producer is running,
        // null means empty at that moment, not necessarily finished.
        Integer job;
        System.out.print("FIFO removal : ");
        while ((job = copy.poll()) != null) {
            System.out.print(job + " ");
        }
        System.out.println("\nEmpty poll() : " + copy.poll()); // null
        System.out.println("Original : " + queue);             // [20, 30, 40, 50]
    }
}
