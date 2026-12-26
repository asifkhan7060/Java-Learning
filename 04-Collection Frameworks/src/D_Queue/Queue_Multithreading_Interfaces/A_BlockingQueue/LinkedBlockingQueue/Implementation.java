package D_Queue.Queue_Multithreading_Interfaces.A_BlockingQueue.LinkedBlockingQueue;

import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        /*
         * LinkedBlockingQueue is a FIFO BlockingQueue backed by linked
         * nodes. It can be bounded by supplying a capacity.
         */

        // ----------------------------------------------------------
        // LinkedBlockingQueue() and LinkedBlockingQueue(int capacity)
        // ----------------------------------------------------------

        LinkedBlockingQueue<String> defaultQueue = new LinkedBlockingQueue<>();
        System.out.println("Default limit: " + defaultQueue.remainingCapacity());
        // Integer.MAX_VALUE. Nodes are allocated as elements arrive.

        LinkedBlockingQueue<String> queue = new LinkedBlockingQueue<>(2);

        queue.put("Download");
        queue.put("Process");
        System.out.println("Queue: " + queue);
        System.out.println("Remaining capacity: " + queue.remainingCapacity());

        System.out.println("Can upload now? " + queue.offer("Upload")); // false
        System.out.println("Take: " + queue.take());                    // Download
        queue.put("Upload");
        System.out.println("After adding: " + queue);

        // ----------------------------------------------------------
        // LinkedBlockingQueue(Collection c)
        // ----------------------------------------------------------

        LinkedBlockingQueue<String> copy =
                new LinkedBlockingQueue<>(List.of("Download", "Process"));
        System.out.println("\nCopied tasks: " + copy);
        System.out.println("Can add Upload? " + copy.offer("Upload")); // true

        // The collection supplies initial items. Its size does not set a limit.
        // Set an explicit capacity to control a growing backlog.
    }
}
