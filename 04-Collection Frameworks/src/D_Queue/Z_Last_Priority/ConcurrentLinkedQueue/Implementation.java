package D_Queue.Z_Last_Priority.ConcurrentLinkedQueue;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        ConcurrentLinkedQueue<Integer> queue = new ConcurrentLinkedQueue<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);
        System.out.println("Peek: " + queue.peek());
        System.out.println("Poll: " + queue.poll());
        System.out.println("After poll: " + queue);

        Thread producer = new Thread(() -> {
            for (int i = 40; i <= 50; i += 10) {
                queue.offer(i);
            }
        });

        producer.start();
        producer.join();

        System.out.println("After producer: " + queue);

        /**
         * Thread-safe does not mean blocking. poll() returns null
         * immediately when no element is available.
         */
    }
}
