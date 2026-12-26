package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.TransferQueue.LinkedTransferQueue;

import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TransferQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // =======================================================
        // TransferQueue - buffering vs confirmed receipt
        // =======================================================
        // LinkedTransferQueue implements TransferQueue and has no fixed capacity.

        TransferQueue<String> queue = new LinkedTransferQueue<>();

        // Ordinary buffering works without a consumer.
        queue.put("Routine task");
        TransferQueue<String> copy = new LinkedTransferQueue<>(queue);
        System.out.println("Copy : " + copy); // [Routine task]
        System.out.println("Buffered item : " + queue.poll()); // Routine task

        // Immediate and timed transfer before a consumer exists.
        System.out.println("tryTransfer() : " + queue.tryTransfer("A")); // false
        System.out.println("Timed attempt : "
                + queue.tryTransfer("B", 20, TimeUnit.MILLISECONDS)); // false
        System.out.println("Queue after both attempts : " + queue); // []

        // -----------------------------------------------------
        // transfer() - wait until a consumer receives this item
        // -----------------------------------------------------

        // A waiting consumer receives the transferred element.
        Thread consumer = new Thread(() -> {
            try {
                System.out.println("Consumer waiting...");
                String item = queue.take();
                System.out.println("Received: " + item);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();
        // Both observations can vary with thread scheduling.
        // Calling transfer() works even when the consumer has not reached take().
        System.out.println("Estimated waiting count : " + queue.getWaitingConsumerCount());

        System.out.println("Has waiting consumer: " + queue.hasWaitingConsumer());
        queue.transfer("Urgent task"); // Waits until consumer receives it.
        consumer.join();
        System.out.println("Handoff complete. Queue empty : " + queue.isEmpty()); // true

        /*
         * Other useful methods:
         * tryTransfer(e)
         * tryTransfer(e, timeout, unit)
         * getWaitingConsumerCount()
         *
         * LinkedTransferQueue is effectively unbounded. transfer() is
         * different from offer(): transfer waits for actual receipt.
         */
    }
}
