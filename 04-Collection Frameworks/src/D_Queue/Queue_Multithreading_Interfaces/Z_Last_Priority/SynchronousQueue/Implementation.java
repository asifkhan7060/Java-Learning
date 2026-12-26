package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.SynchronousQueue;

import java.util.concurrent.SynchronousQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // ==========================================================
        // No buffer and no waiting consumer
        // ==========================================================

        SynchronousQueue<String> handoff = new SynchronousQueue<>();
        System.out.println("Offer: " + handoff.offer("Message")); // false
        System.out.println("Stored: " + handoff.size());          // 0
        System.out.println("Poll: " + handoff.poll());            // null

        // ----------------------------------------------------------
        // Direct handoff between producer and consumer
        // ----------------------------------------------------------

        Thread consumer = new Thread(() -> {
            try {
                String item = handoff.take();
                System.out.println("Consumer received: " + item);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();
        try {
            System.out.println("Producer handing off item...");
            // Either thread may arrive first. put() and take() pair up.
            handoff.put("Message");
            consumer.join();
        } finally {
            if (consumer.isAlive()) {
                consumer.interrupt();
            }
        }

        System.out.println("After handoff: " + handoff.size()); // 0

        // SynchronousQueue(boolean fair) orders waiting threads.
        // Choosing fair mode does not create a storage slot.
        SynchronousQueue<String> fair = new SynchronousQueue<>(true);
        System.out.println("Free slots: " + fair.remainingCapacity()); // 0
    }
}
