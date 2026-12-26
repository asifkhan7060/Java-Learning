package D_Queue.Z_Last_Priority.SynchronousQueue;

import java.util.concurrent.SynchronousQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        SynchronousQueue<String> handoff = new SynchronousQueue<>();

        Thread consumer = new Thread(() -> {
            try {
                System.out.println("Consumer waiting...");
                String item = handoff.take();
                System.out.println("Consumer received: " + item);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();
        Thread.sleep(200); // Allows the consumer to reach take().

        System.out.println("Producer handing off item...");
        handoff.put("Message"); // Completes when consumer takes the item.
        consumer.join();

        /**
         * There is no storage buffer. put() and take() must meet for
         * the transfer to complete.
         */
    }
}
