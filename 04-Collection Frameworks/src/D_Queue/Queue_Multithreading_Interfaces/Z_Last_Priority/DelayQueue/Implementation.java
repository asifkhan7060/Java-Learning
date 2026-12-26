package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.DelayQueue;

import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // =======================================================
        // DelayQueue - process jobs as their delays expire
        // =======================================================
        // Add the later deadline first. The earlier one still becomes the head.

        DelayQueue<DelayedTask> queue = new DelayQueue<>();
        long start = System.nanoTime();
        queue.put(new DelayedTask("Long task", start, 1400));
        queue.put(new DelayedTask("Short task", start, 700));

        System.out.println("Size : " + queue.size());  // 2, including unexpired jobs
        System.out.println("Peek : " + queue.peek()); // Short task
        // Even if a debugger pauses the program until a task expires,
        // never call take() more times than there are tasks left.
        DelayedTask ready = queue.poll();
        System.out.println("Immediate poll: " + ready); // normally null

        // Only this thread removes items in this demo.
        while (!queue.isEmpty()) {
            System.out.println("Waiting for the next task...");
            System.out.println("Take: " + queue.take());
        }

        // A task can also be cancelled explicitly before it is due.
        DelayedTask retry = new DelayedTask("Retry", System.nanoTime(), 5000);
        queue.put(retry);
        DelayQueue<DelayedTask> copy = new DelayQueue<>(queue);
        System.out.println("Cancelled : " + queue.remove(retry)); // true
        System.out.println("Original size : " + queue.size());    // 0
        System.out.println("Copy size : " + copy.size());         // 1
    }

    private static class DelayedTask implements Delayed {
        private final String name;
        private final long expiresAtNanos;

        private DelayedTask(String name, long startNanos, long delayMillis) {
            this.name = name;
            this.expiresAtNanos = startNanos
                    + TimeUnit.MILLISECONDS.toNanos(delayMillis);
        }

        @Override
        public long getDelay(TimeUnit unit) {
            long remaining = expiresAtNanos - System.nanoTime();
            return unit.convert(remaining, TimeUnit.NANOSECONDS);
        }

        @Override
        public int compareTo(Delayed other) {
            // All elements in this example are DelayedTask objects.
            // Compare the fixed deadlines, so equal deadlines compare as zero.
            DelayedTask task = (DelayedTask) other;
            return Long.compare(expiresAtNanos - task.expiresAtNanos, 0L);
        }

        @Override
        public String toString() {
            return name;
        }
    }
}
