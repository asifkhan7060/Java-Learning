package D_Queue.Z_Last_Priority.DelayQueue;

import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public class Implementation {

    public static void main(String[] args) throws InterruptedException {

        DelayQueue<DelayedTask> queue = new DelayQueue<>();
        queue.put(new DelayedTask("Short task", 700));
        queue.put(new DelayedTask("Long task", 1400));

        System.out.println("Immediate poll: " + queue.poll());
        System.out.println("Waiting for first task...");
        System.out.println("Take: " + queue.take());
        System.out.println("Take: " + queue.take());
    }

    private static class DelayedTask implements Delayed {
        private final String name;
        private final long expiresAtNanos;

        private DelayedTask(String name, long delayMillis) {
            this.name = name;
            this.expiresAtNanos = System.nanoTime()
                    + TimeUnit.MILLISECONDS.toNanos(delayMillis);
        }

        @Override
        public long getDelay(TimeUnit unit) {
            long remaining = expiresAtNanos - System.nanoTime();
            return unit.convert(remaining, TimeUnit.NANOSECONDS);
        }

        @Override
        public int compareTo(Delayed other) {
            return Long.compare(
                    this.getDelay(TimeUnit.NANOSECONDS),
                    other.getDelay(TimeUnit.NANOSECONDS)
            );
        }

        @Override
        public String toString() {
            return name;
        }
    }
}
