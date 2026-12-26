package D_Queue.Queue.PriorityQueue;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Implementation {

    public static void main(String[] args) {

        /**
         * ==========================================================
         *                 DEFAULT PRIORITYQUEUE
         * ==========================================================
         * Default PriorityQueue uses natural ordering.
         * For Integer, the smallest value has the highest priority.
         */

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(40);
        minHeap.offer(10);
        minHeap.offer(30);
        minHeap.offer(20);

        System.out.println("Min-Heap peek: " + minHeap.peek()); // 10
        System.out.println("Heap representation: " + minHeap);

        System.out.print("Priority removal order: ");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " "); // 10 20 30 40
        }
        System.out.println();

        /**
         * ==========================================================
         *                     MAX-HEAP
         * ==========================================================
         * reverseOrder() makes the largest value the highest priority.
         */

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Comparator.reverseOrder());

        maxHeap.add(40);
        maxHeap.add(10);
        maxHeap.add(30);
        maxHeap.add(20);

        System.out.println("\nMax-Heap peek: " + maxHeap.peek()); // 40
        System.out.print("Priority removal order: ");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.poll() + " "); // 40 30 20 10
        }
        System.out.println();

        /**
         * ==========================================================
         *                  CUSTOM COMPARATOR
         * ==========================================================
         * Here, tasks with a smaller priority number are processed first.
         */

        PriorityQueue<Task> tasks = new PriorityQueue<>(
                Comparator.comparingInt(task -> task.priority)
        );

        tasks.offer(new Task("Send email", 3));
        tasks.offer(new Task("Fix critical bug", 1));
        tasks.offer(new Task("Update report", 2));

        System.out.println("\nTasks by priority:");
        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());
        }

        /**
         * IMPORTANT:
         * Printing or iterating over a PriorityQueue does not guarantee
         * sorted order. Repeated poll() returns elements by priority.
         * PriorityQueue does not allow null elements.
         */
    }

    private static class Task {
        private final String name;
        private final int priority;

        private Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return name + " (priority=" + priority + ")";
        }
    }
}
