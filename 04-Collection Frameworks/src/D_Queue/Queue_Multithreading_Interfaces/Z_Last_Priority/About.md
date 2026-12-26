# Specialized Blocking Queues

> **Scope** — This is the common guide for `Z_Last_Priority`. Read [BlockingQueue](../A_BlockingQueue/About.md) first. Each class still has its own `Implementation.java`.

## Why Are These Topics Last?

A normal producer–consumer example covers adding work, waiting for space and taking work. Each topic below changes **one rule**. Start with the rule you need.

| What changes? | Choose | Example |
|---|---|---|
| Which job goes first? | [`PriorityBlockingQueue`](#priorityblockingqueue) | Process critical tickets first |
| Must a job go straight to a worker? | [`SynchronousQueue`](#synchronousqueue) | Hand a job directly to a free worker |
| When can the job be taken? | [`DelayQueue`](#delayqueue) | Retry a failed upload after a delay |
| Can a worker take from either end? | [`LinkedBlockingDeque`](#blockingdeque-and-linkedblockingdeque) | Process urgent work from the front |
| Can the producer choose to wait for receipt? | [`LinkedTransferQueue`](#transferqueue-and-linkedtransferqueue) | Confirm that a worker picked up a job |

### Hierarchy

```text
Queue
└── BlockingQueue
    ├── PriorityBlockingQueue
    ├── SynchronousQueue
    ├── DelayQueue
    ├── BlockingDeque → LinkedBlockingDeque
    └── TransferQueue → LinkedTransferQueue
```

`BlockingDeque` also extends `Deque`. All five implementations are thread-safe and reject `null`. Each supports immediate and waiting operations. The condition for a successful operation varies.

---

## PriorityBlockingQueue

**What is it?** A thread-safe priority queue backed by a binary heap. A consumer can wait for a job and then take the highest-priority job currently available.

```java
BlockingQueue<Integer> jobs = new PriorityBlockingQueue<>();
jobs.put(40);
jobs.put(10);
jobs.put(30);

System.out.println(jobs.peek());  // 10
System.out.println(jobs.take());  // 10
System.out.println(jobs.take());  // 30
```

### Constructors and Ordering

| Constructor | Purpose |
|---|---|
| `PriorityBlockingQueue()` | Natural ordering, smallest first |
| `PriorityBlockingQueue(initialCapacity)` | Sets the initial heap size. The heap can grow. |
| `PriorityBlockingQueue(initialCapacity, comparator)` | Custom order, such as `Comparator.reverseOrder()` |
| `PriorityBlockingQueue(c)` | Builds a queue from a collection |

- **Insert** — `put(e)` has no capacity wait. The queue is logically unbounded, so available memory still matters.
- **Remove** — `take()` waits when empty. `poll()` returns `null` when empty.
- **Read** — `peek()` returns the head. Iteration and printing may show a different order from repeated removal.
- **Ties** — Equal priorities do not guarantee FIFO order. Add a sequence number as a secondary comparison if arrival order matters.
- **Performance** — Heap insertion and removal normally take O(log n). Reading the root takes O(1), excluding contention.

> **Common mistake** — If a worker takes `40` before `10` arrives, the queue cannot undo that choice. Priority applies to the items still waiting.

[Implementation.java](PriorityBlockingQueue/Implementation.java) · [Binary heap dry run](../../PriorityQueue/Heap.md)

---

## SynchronousQueue

**What is it?** A queue with **zero storage capacity**. An insertion succeeds when it meets a matching removal. Even a queue of capacity one behaves differently.

```text
ArrayBlockingQueue(1)   producer → [job] → consumer can arrive later
SynchronousQueue        producer ──job──► consumer must accept the handoff
```

### Constructors

- `new SynchronousQueue<>()` uses the default policy. Waiting threads have no guaranteed access order.
- `new SynchronousQueue<>(true)` gives waiting threads FIFO access.

### Important Methods

| Method | Result |
|---|---|
| `offer(e)` | Returns `false` if no consumer can receive the item immediately |
| `put(e)` | Waits for a matching consumer |
| `poll()` | Returns `null` if no producer can hand over an item immediately |
| `take()` | Waits for a matching producer |
| `size()` / `remainingCapacity()` | Both always return `0` |
| `peek()` | Always returns `null` because no elements are buffered |

**Use case** — Direct handoff to a worker, including thread pools configured with `SynchronousQueue`. A single thread calling `put()` and then `take()` would wait at the first call.

[Implementation.java](SynchronousQueue/Implementation.java) uses a separate consumer so the calls can meet.

---

## DelayQueue

**What is it?** An unbounded blocking queue of elements implementing `Delayed`. The earliest deadline determines the head. A consumer using `take()` waits until an item is due.

### Internal Working

Suppose both retries are scheduled at the same instant.

```text
Time      Queue contents               Operation and result
0 ms      A (700 ms), B (1400 ms)      peek() → A, poll() → null
700 ms    A is due                     take() → A
1400 ms   B is due                     take() → B
```

`size()` includes unexpired items. `peek()` can already show a task while `poll()` still returns `null`. A separate `remove(object)` call can cancel an item before it expires.

### Required Methods of Delayed

| Method | Purpose |
|---|---|
| `getDelay(TimeUnit unit)` | Returns time remaining in the requested unit. A delay of zero or less in nanoseconds means the task is due. |
| `compareTo(Delayed other)` | Compares deadlines so the earliest expiry comes first |

Use `new DelayQueue<>()` for an empty queue or `new DelayQueue<>(c)` for existing delayed tasks. The example stores a deadline once and computes the remaining time using `System.nanoTime()`.

**Use cases** — Delayed retries, session expiry and other expiration records. A worker must still process the returned task. For automatic execution of a task after a delay, consider `ScheduledExecutorService`.

[Implementation.java](DelayQueue/Implementation.java) includes the complete `DelayedTask` class.

---

## BlockingDeque and LinkedBlockingDeque

`BlockingDeque<E>` extends **both** `BlockingQueue<E>` and `Deque<E>`. `LinkedBlockingDeque<E>` implements it with linked nodes. Threads can wait for space or data at either end.

```java
BlockingDeque<Integer> jobs = new LinkedBlockingDeque<>(3);
jobs.putLast(10);
jobs.putLast(20);
jobs.putFirst(5);                            // [5, 10, 20]

System.out.println(jobs.offerFirst(1));       // false (full)
System.out.println(jobs.takeFirst());         // 5
jobs.putFirst(1);
System.out.println(jobs.takeLast());          // 20
System.out.println(jobs);                     // [1, 10]
```

### Constructors

| Constructor | Capacity |
|---|---|
| `LinkedBlockingDeque()` | `Integer.MAX_VALUE` |
| `LinkedBlockingDeque(capacity)` | Specified positive limit |
| `LinkedBlockingDeque(c)` | `Integer.MAX_VALUE`, initially filled from `c` |

### Important Methods

| Operation | Front | Rear |
|---|---|---|
| Insert and wait for space | `putFirst(e)` | `putLast(e)` |
| Remove and wait for work | `takeFirst()` | `takeLast()` |
| Try inserting now | `offerFirst(e)` | `offerLast(e)` |
| Try removing now | `pollFirst()` | `pollLast()` |
| Read without removal | `peekFirst()` | `peekLast()` |

Timed overloads of `offerFirst()`, `offerLast()`, `pollFirst()` and `pollLast()` limit the wait. Use `putLast` + `takeFirst` for FIFO or `putFirst` + `takeFirst` for LIFO.

**Use case** — One worker can take from the front while another takes from the rear in a work-stealing design. For immediate operations without a capacity limit, compare [ConcurrentLinkedDeque](../B_NonBlockingQueue/About.md). For ordinary single-threaded tasks, use `ArrayDeque`.

[Implementation.java](BlockingDeque/LinkedBlockingDeque/Implementation.java)

---

## TransferQueue and LinkedTransferQueue

`TransferQueue<E>` extends `BlockingQueue<E>`. Its standard implementation, `LinkedTransferQueue<E>`, uses linked nodes and is unbounded. The producer can choose between buffering a job and waiting for a consumer to receive it.

```text
put(job)          → Job can stay in the queue. Producer continues.
transfer(job)     → Producer waits until a consumer receives this job.
tryTransfer(job)  → No consumer ready? Returns false and leaves no job.
```

### Constructors and Methods

Use `new LinkedTransferQueue<>()` for an empty queue or `new LinkedTransferQueue<>(c)` to start with an existing collection.

| Method | Purpose |
|---|---|
| `transfer(e)` | Waits until a consumer receives this item |
| `tryTransfer(e)` | Hands off immediately or returns `false` |
| `tryTransfer(e, time, unit)` | Tries until the time limit. On timeout, the item does not stay queued. |
| `hasWaitingConsumer()` | Reports whether a consumer is waiting at that moment |
| `getWaitingConsumerCount()` | Estimates how many consumers are waiting |

**Use case** — A dispatcher can enqueue routine tasks and wait for receipt of selected tasks. Receipt only confirms that a consumer took the task. Processing may still be underway.

[Implementation.java](TransferQueue/LinkedTransferQueue/Implementation.java) shows regular insertion, immediate and timed attempts, and a successful transfer.

---

## Quick Revision

**One producer, no consumer yet. What happens?**

| Call | Producer's result |
|---|---|
| `new ArrayBlockingQueue<>(1).put("A")` | Returns because the empty buffer has space |
| `new SynchronousQueue<>().offer("A")` | Returns `false` because nobody can receive A |
| `new LinkedTransferQueue<>().tryTransfer("A")` | Returns `false` and does not enqueue A |
| `new LinkedTransferQueue<>().put("A")` | Returns with A buffered |

> **Memory rule** — Priority decides **which** job. Delay decides **when**. A deque decides **which end**. Synchronous handoff requires a receiver. A transfer queue lets the producer choose when receipt matters.

[Java 21 API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/package-summary.html) — [PriorityBlockingQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/PriorityBlockingQueue.html) · [SynchronousQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/SynchronousQueue.html) · [DelayQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/DelayQueue.html) · [BlockingDeque](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/BlockingDeque.html) · [LinkedBlockingDeque](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/LinkedBlockingDeque.html) · [TransferQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/TransferQueue.html) · [LinkedTransferQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/LinkedTransferQueue.html)

[Back to Queue](../../About.md) · [BlockingQueue](../A_BlockingQueue/About.md) · [Non-blocking queues](../B_NonBlockingQueue/About.md)
