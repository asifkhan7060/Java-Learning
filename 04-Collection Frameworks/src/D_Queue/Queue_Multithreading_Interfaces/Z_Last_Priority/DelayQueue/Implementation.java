package D_Queue.Queue_Multithreading_Interfaces.Z_Last_Priority.DelayQueue;

import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        // ==========================================================
        // Both tasks use the same start time. The shorter delay wins
        // even though we insert the longer task first.
        // ==========================================================

        DelayQueue<DelayedTask> queue = new DelayQueue<>();
        long start = System.nanoTime();
        queue.put(new DelayedTask("Long task", start, 1400));
        queue.put(new DelayedTask("Short task", start, 700));

        System.out.println("Stored: " + queue.size()); // 2, including future tasks
        System.out.println("Head: " + queue.peek());   // Short task
        DelayedTask first = queue.poll();
        System.out.println("Immediate poll: " + first); // Usually null

        // If the program paused in a debugger, poll() may have removed
        // the first task already. Only wait for items that are still here.
        while (!queue.isEmpty()) { // This demo has exactly one consumer.
            System.out.println("Waiting for next task...");
            System.out.println("Take: " + queue.take());
        }
    }

    private static class DelayedTask implements Delayed {
        private final String name;
        private final long expiresAtNanos;

        private DelayedTask(String name, long start, long delayMillis) {
            this.name = name;
            this.expiresAtNanos = start
                    + TimeUnit.MILLISECONDS.toNanos(delayMillis);
        }

        @Override
        public long getDelay(TimeUnit unit) {
            long remaining = expiresAtNanos - System.nanoTime();
            return unit.convert(remaining, TimeUnit.NANOSECONDS);
        }

        @Override
        public int compareTo(Delayed other) {
            // This queue holds only DelayedTask objects. Compare fixed
            // deadlines, without sampling two moving delays at different times.
            DelayedTask task = (DelayedTask) other;
            return Long.compare(expiresAtNanos - task.expiresAtNanos, 0L);
        }

        @Override
        public String toString() {
            return name;
        }
    }
}
