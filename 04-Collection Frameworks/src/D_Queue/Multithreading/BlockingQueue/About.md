# Java BlockingQueue — Multithreading Notes

> **When to Study:** Read this folder during Multithreading, after understanding Thread, Runnable, synchronization, and basic thread coordination. BlockingQueue is not needed to complete beginner-level Queue and DSA fundamentals.

## What is BlockingQueue?

`BlockingQueue<E>` is an interface that extends `Queue<E>` and adds operations that can **wait** when the required condition is not currently satisfied.

- A producer can wait when a bounded queue is full.
- A consumer can wait when the queue is empty.
- It is commonly used to coordinate producer and consumer threads.

```java
public interface BlockingQueue<E> extends Queue<E>
```

## Why Do We Need BlockingQueue?

With a normal Queue, a consumer that finds no element must decide how to wait or retry. BlockingQueue provides built-in waiting operations, reducing the need to write manual wait/notify coordination for this common pattern.

```text
Producer Thread                    Consumer Thread
      |                                   |
      | put(task)                         | take()
      v                                   v
   +-----------------------------------------+
   |              BlockingQueue              |
   +-----------------------------------------+
      |                                   |
   Waits if full                  Waits if empty
```

## Main Characteristics

- Designed for communication between threads.
- Thread-safe implementations coordinate concurrent access.
- Does not allow `null` elements.
- May be bounded or effectively unbounded, depending on the implementation.
- Provides blocking and timed operations.
- Usually follows FIFO, but `PriorityBlockingQueue` uses priority ordering.

## Important BlockingQueue Methods

| Method | Behavior |
|--------|----------|
| `put(e)` | Inserts; waits if the queue is full |
| `take()` | Removes the head; waits if the queue is empty |
| `offer(e, time, unit)` | Waits up to the given time for space; returns false if not inserted |
| `poll(time, unit)` | Waits up to the given time for an element; returns null if none arrives |
| `remainingCapacity()` | Estimates how many more elements can be added without blocking |
| `drainTo(collection)` | Removes available elements and adds them to another collection |

`add()` and immediate `offer()` do not wait for space. On a full bounded queue, `add()` throws `IllegalStateException` and `offer()` returns `false`.

## Main Implementations

| Implementation | Internal structure | Capacity / ordering | Main use |
|----------------|--------------------|---------------------|----------|
| `ArrayBlockingQueue` | Fixed-size array | Bounded; FIFO | Fixed-capacity producer-consumer buffer |
| `LinkedBlockingQueue` | Linked nodes | Bounded if capacity supplied; FIFO | Linked queue with optional capacity limit |
| `PriorityBlockingQueue` | Binary heap | Effectively unbounded; priority order | Concurrent priority-based processing |

Other specialized classes such as `DelayQueue` and `SynchronousQueue` are in `Z_Last_Priority` because they solve more specific problems.

## Producer-Consumer Pattern

A producer creates work and puts it into the queue. A consumer takes work from the queue. If no work exists, `take()` waits; when work is added, the waiting consumer can continue.

A bounded queue also applies back-pressure: when it becomes full, producers using `put()` wait until space becomes available.

## Important Learning Order

1. Understand Thread and Runnable.
2. Understand synchronization and thread coordination.
3. Learn the Producer-Consumer problem.
4. Learn the BlockingQueue contract and `put()` / `take()`.
5. Study ArrayBlockingQueue and LinkedBlockingQueue.
6. Study PriorityBlockingQueue and specialized queues later.

## When to Use BlockingQueue?

Use it when threads need a safe shared work queue and waiting behavior is useful. Do not use it just because the application has a Queue; ordinary single-threaded DSA tasks generally need `ArrayDeque` or `PriorityQueue` instead.
