package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.TransferQueue.LinkedTransferQueue;

import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TransferQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // ==========================================================
        // LinkedTransferQueue supports both buffering and direct transfer.
        // ==========================================================

        TransferQueue<String> queue = new LinkedTransferQueue<>();

        // No consumer is currently waiting. A regular offer stores the task.
        System.out.println("Offer: " + queue.offer("Report"));     // true
        System.out.println("Buffered: " + queue.poll());          // Report

        // A failed tryTransfer does not leave the element in the queue.
        System.out.println("Waiting: " + queue.hasWaitingConsumer()); // false
        System.out.println("Estimated consumers: " + queue.getWaitingConsumerCount());
        System.out.println("Immediate: " + queue.tryTransfer("Retry")); // false
        boolean received = queue.tryTransfer("Retry", 50, TimeUnit.MILLISECONDS);
        System.out.println("Timed: " + received);                 // false
        System.out.println("Left behind: " + queue.poll());       // null

        // ----------------------------------------------------------
        // transfer() waits for receipt. join() waits for the worker to exit.
        // ----------------------------------------------------------

        Thread consumer = new Thread(() -> {
            try {
                String item = queue.take();
                System.out.println("Received: " + item);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();
        try {
            // No readiness check is needed. Either thread can run first.
            queue.transfer("Urgent task");
            consumer.join();
        } finally {
            if (consumer.isAlive()) {
                consumer.interrupt();
            }
        }
        System.out.println("Worker finished");
    }
}
