# Java BlockingQueue Interface

> **Scope** — Study this after `Thread`, `Runnable`, synchronization and basic thread coordination. Learn the producer–consumer pattern once, then compare `ArrayBlockingQueue` and `LinkedBlockingQueue`.

## What is BlockingQueue?

`BlockingQueue<E>` extends `Queue<E>`. It adds methods that can **wait for space or for an available element**.

```java
public interface BlockingQueue<E> extends Queue<E>
```

A **producer** creates work. A **consumer** takes work from the queue. For example, a website accepts file uploads and a background worker processes them.

```text
Producer                FIFO buffer (capacity 2)             Consumer
submit job  ── put() ──► [ Job B ] [ Job A ] ── take() ──► process job
                           tail      head

When full, put() waits for space.
When empty, take() waits for a job.
```

### Why Do We Need It?

A worker repeatedly calling `poll()` on an empty queue can waste CPU time. Calling `take()` lets it wait until work arrives. A bounded queue also gives **back-pressure**. When workers fall behind, `put()` makes producers wait for free space. The queue handles this coordination without manual `wait()` and `notify()` calls.

### Hierarchy

```text
Collection → Queue → BlockingQueue
                     ├── ArrayBlockingQueue
                     ├── LinkedBlockingQueue
                     ├── PriorityBlockingQueue
                     ├── DelayQueue
                     ├── SynchronousQueue
                     ├── BlockingDeque → LinkedBlockingDeque
                     └── TransferQueue → LinkedTransferQueue
```

`BlockingDeque` also extends `Deque`. The last five branches have their own examples in [Z_Last_Priority](../Z_Last_Priority/About.md).

## Core BlockingQueue Methods

**One problem, four choices.** What should happen when a bounded FIFO queue cannot perform an operation immediately?

| Operation | Throw an exception | Return a special value | Wait | Wait up to a limit |
|---|---|---|---|---|
| Insert when full | `add(e)` | `offer(e)` → `false` | `put(e)` | `offer(e, t, unit)` → `false` on timeout |
| Remove when empty | `remove()` | `poll()` → `null` | `take()` | `poll(t, unit)` → `null` on timeout |
| Read when empty | `element()` | `peek()` → `null` | — | — |

- `add(e)` on a full bounded queue throws `IllegalStateException`. `remove()` and `element()` on an empty FIFO queue throw `NoSuchElementException`.
- `put()`, `take()` and the timed methods can throw `InterruptedException`. Handle it or declare it on the calling method.
- These queues are thread-safe, allow duplicate entries and reject `null`. A queue may be bounded or effectively unbounded. Ordering depends on the implementation.

| Other method | Purpose |
|---|---|
| `remainingCapacity()` | Reports how many more items could fit right now. Another thread may use those slots. |
| `drainTo(target)` | Moves available elements into another collection and returns the number moved. |
| `drainTo(target, max)` | Moves at most `max` available elements. Useful for batch processing. |

### Dry Run with Capacity 2

```java
BlockingQueue<Integer> nums = new ArrayBlockingQueue<>(2);

nums.put(10);                          // [10]
nums.put(20);                          // [10, 20]
System.out.println(nums.offer(30));    // false
System.out.println(nums.take());       // 10
System.out.println(nums.offer(30));    // true
System.out.println(nums);              // [20, 30]
```

If the third insertion used `put(30)`, this single thread would wait before reaching `take()`. Another thread would have to free a slot or interrupt it.

> **Reference type** — `Queue<Integer> q = new ArrayBlockingQueue<>(2);` exposes the ordinary queue methods. Use `BlockingQueue<Integer>` to call `put()`, `take()` and the timed methods.

---

## Implementations — Quick Comparison

| Feature | [`ArrayBlockingQueue`](#arrayblockingqueue) | [`LinkedBlockingQueue`](#linkedblockingqueue) |
|---|---|---|
| Internal structure | Fixed circular array | Linked nodes |
| Capacity | Required at creation | Optional. Defaults to `Integer.MAX_VALUE` |
| Storage | Allocates slots up front | Allocates a node for each insertion |
| Order | FIFO | FIFO |
| Fairness setting | Optional | No constructor flag |
| Best fit | Predictable buffer size | Allocate nodes as the backlog grows |

### ArrayBlockingQueue

A fixed array reuses empty slots. Removing the head frees a slot for the next insertion. The array never grows.

```text
Capacity 3     Physical slots        Logical FIFO order
Insert 10,20,30   [10][20][30]       10 → 20 → 30
Take 10           [  ][20][30]       20 → 30
Insert 40         [40][20][30]       20 → 30 → 40
```

| Constructor | Purpose |
|---|---|
| `ArrayBlockingQueue(capacity)` | Empty buffer with a fixed positive capacity |
| `ArrayBlockingQueue(capacity, fair)` | Optional FIFO access for waiting threads |
| `ArrayBlockingQueue(capacity, fair, c)` | Starts with the elements of `c`. They must fit. |

**Fairness** concerns waiting threads. Both fair and default queues keep the **elements** in FIFO order. Enabling fairness can reduce throughput.

[ArrayBlockingQueue/Implementation.java](ArrayBlockingQueue/Implementation.java)

### LinkedBlockingQueue

Each insertion adds a node at the tail. Removing the head releases its slot in the capacity count.

```text
Head → [Download] → [Process]          capacity 2
take() returns Download
put("Upload")
Head → [Process]  → [Upload]           capacity 2
```

| Constructor | Purpose |
|---|---|
| `LinkedBlockingQueue()` | Empty queue with the default upper bound |
| `LinkedBlockingQueue(capacity)` | Empty queue with a specified positive limit |
| `LinkedBlockingQueue(c)` | Copies the collection in iteration order using the default upper bound |

Choose an explicit limit when callers can submit work faster than workers can process it. The default limit can exhaust available memory long before the queue reaches it.

[LinkedBlockingQueue/Implementation.java](LinkedBlockingQueue/Implementation.java)

---

## Producer–Consumer Example

Run [Implementation.java](Implementation.java). The example uses two threads, a two-slot buffer and a reserved `"STOP"` message.

| Step | Producer | Consumer |
|---|---|---|
| 1 | Adds `Task-A` and `Task-B` | Calls `take()` for the next task |
| 2 | Adds `STOP` when space is available | Processes A, then B |
| 3 | Finishes | Reads `STOP` and exits |

The exact timing can vary. FIFO ensures the consumer sees A, B and then the stop signal. `join()` lets the main thread wait for both threads to finish. With several consumers, this approach usually needs one stop signal per consumer.

## Performance and Common Mistakes

- For both FIFO classes, inserting at the tail and removing the head normally require **O(1)** data structure work. A search by value takes **O(n)**. Time spent waiting depends on other threads.
- A `BlockingQueue` still supports immediate `offer()` and `poll()`. The **method** determines whether the caller waits for capacity or data.
- Avoid checking `remainingCapacity()` before inserting. Use the return value of `offer()` to tell whether insertion succeeded.
- `PriorityBlockingQueue` uses a heap and has no fixed capacity. Study it when the next job should depend on priority.

> **Quick Revision** — Use `put()` / `take()` for waiting, `offer()` / `poll()` for immediate results, and timed overloads when the wait needs a limit.

[Java 21 API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/package-summary.html) — [BlockingQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/BlockingQueue.html) · [ArrayBlockingQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ArrayBlockingQueue.html) · [LinkedBlockingQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/LinkedBlockingQueue.html)

[Back to Queue](../../About.md) · [Next — Non-blocking queues](../B_NonBlockingQueue/About.md)
