package D_Queue.Z_Last_Priority.TransferQueue.LinkedTransferQueue;

import java.util.concurrent.LinkedTransferQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        LinkedTransferQueue<String> queue = new LinkedTransferQueue<>();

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
        Thread.sleep(200); // Gives the consumer time to wait in take().

        System.out.println("Has waiting consumer: " + queue.hasWaitingConsumer());
        queue.transfer("Urgent task"); // Waits until consumer receives it.
        consumer.join();

        /**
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
