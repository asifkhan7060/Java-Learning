# Java BlockingQueue Interface

> **Scope** — Learn how a producer and a consumer share work using **BlockingQueue**, **ArrayBlockingQueue** and **LinkedBlockingQueue**. Start here after `Thread`, `Runnable`, synchronization and basic thread communication.
>
> The examples use `java.util.*` and `java.util.concurrent.*`. Snippets with waiting methods assume `main` declares `throws InterruptedException`.

## What is BlockingQueue?

`BlockingQueue<E>` extends `Queue<E>`. It adds methods that let a thread **wait for an element** or **wait for space**.

```java
public interface BlockingQueue<E> extends Queue<E>
```

A **producer** adds work. A **consumer** takes work. The queue holds the items between these two steps.

### Why Do We Need BlockingQueue?

Imagine a printer with room for two waiting documents. A student sends three documents before the printer picks up the first one.

| Step | Operation | Waiting documents | Result |
|------|-----------|-------------------|--------|
| 1 | `put("Report")` | `[Report]` | One slot remains |
| 2 | `put("Invoice")` | `[Report, Invoice]` | Both slots are full |
| 3 | `put("Resume")` | `[Report, Invoice]` | The producer waits |
| 4 | Another thread calls `take()` | `[Invoice]` | The printer receives `Report` |
| 5 | The pending `put()` completes | `[Invoice, Resume]` | The producer can continue |

When the queue is empty, the printer can call `take()` and wait for the next document. The queue handles the waiting and wake-up logic that we would otherwise need to write with `wait()` and `notify()`.

> **Backpressure** means a full buffer can slow down a faster producer. Here, the third `put()` waits until the printer frees a slot.

### Hierarchy

```text
Collection → Queue → BlockingQueue
                         ├── ArrayBlockingQueue
                         └── LinkedBlockingQueue
```

These are the two FIFO implementations in this folder. The [specialized queues](../Z_Last_Priority/About.md) also support blocking operations. Their ordering or handoff rules differ.

### Main Characteristics

- Individual queue operations are **thread-safe**.
- `null` elements are rejected. An unsuccessful `poll()` can therefore return `null` unambiguously.
- Capacity depends on the implementation and constructor.
- The method you call decides whether the thread waits, times out or receives an immediate result.
- Both classes here use **FIFO**. A `PriorityBlockingQueue` selects by priority.

## BlockingQueue Implementations — Quick Comparison

| Feature | **ArrayBlockingQueue** | **LinkedBlockingQueue** |
|---------|:----------------------:|:-----------------------:|
| Internal structure | Fixed-size circular array | Linked nodes |
| Capacity | Required | Optional |
| Default limit | No default constructor | `Integer.MAX_VALUE` |
| Ordering | FIFO | FIFO |
| Duplicates | ✅ | ✅ |
| Allows `null` | ❌ | ❌ |
| Thread-safe | ✅ | ✅ |
| Fairness constructor | ✅ | ❌ |
| Insert / remove at queue ends | O(1) | O(1) |
| `contains(o)` / `remove(o)` | O(n) | O(n) |

> These costs describe the data structure. A thread can spend additional time waiting for a lock, an element or a free slot.

## Core BlockingQueue Methods

### Inherited from Queue

`add(e)`, `offer(e)`, `remove()`, `poll()`, `element()` and `peek()` still work. The new choices are **waiting** and **waiting up to a time limit**.

| If the operation cannot proceed | Insert into a full queue | Remove from an empty queue | Examine an empty queue |
|---------------------------------|--------------------------|----------------------------|------------------------|
| Throw an exception | `add(e)` | `remove()` | `element()` |
| Return a special value | `offer(e) → false` | `poll() → null` | `peek() → null` |
| Wait until possible | `put(e)` | `take()` | — |
| Wait up to a limit | `offer(e, time, unit)` | `poll(time, unit)` | — |

A full bounded queue causes `add(e)` to throw `IllegalStateException`. On an empty queue, `remove()` and `element()` throw `NoSuchElementException`.

### BlockingQueue-Specific Methods

| Method | Purpose |
|--------|---------|
| `put(e)` | Insert when space is available |
| `take()` | Wait for and remove the next available item |
| `offer(e, time, unit)` | Return `false` if the time runs out before insertion |
| `poll(time, unit)` | Return `null` if the time runs out before removal |
| `remainingCapacity()` | Check the current number of free slots |
| `drainTo(c)` | Move available items to another collection and return the count |
| `drainTo(c, max)` | Move at most `max` available items |

```java
BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

queue.put(10);
queue.put(20);
boolean added = queue.offer(30, 50, TimeUnit.MILLISECONDS); // false
int first = queue.take();                                   // 10
queue.put(30);                                              // [20, 30]
```

In this single-threaded example, replacing the timed `offer()` with `put(30)` would leave that thread waiting before it could reach `take()`.

> **Reference type** — `Queue<Integer>` exposes `offer()` and `poll()`. Declare `BlockingQueue<Integer>` when you also need `put()`, `take()` or the timed methods.

## ArrayBlockingQueue

### Overview

`ArrayBlockingQueue` stores items in a **fixed-size array**. Choose it when you know how many tasks may wait at once.

### Characteristics and Internal Working

- The read and write positions wrap around the array. Removing an item frees a slot for reuse.
- The array keeps its original capacity. The number of stored items changes.
- Fair mode gives waiting threads access in FIFO order. The elements follow FIFO in either mode.

### ArrayBlockingQueue Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `ArrayBlockingQueue(int capacity)` | `new ArrayBlockingQueue<>(3)` | Three slots, default fairness policy |
| `ArrayBlockingQueue(int capacity, boolean fair)` | `new ArrayBlockingQueue<>(3, true)` | Order waiting threads fairly |
| `ArrayBlockingQueue(int capacity, boolean fair, Collection<? extends E> c)` | `new ArrayBlockingQueue<>(3, false, List.of(10, 20))` | Start with two items and one free slot |

Capacity must be positive, and the initial collection must fit. Fair access can reduce throughput, so use it when the order of waiting threads matters.

**Practice** — [ArrayBlockingQueue/Implementation.java](ArrayBlockingQueue/Implementation.java) compares a full queue, a freed slot and the fairness option.

## LinkedBlockingQueue

### Overview

`LinkedBlockingQueue` stores each item in a **linked node**. You can set an upper limit even though the nodes are allocated as items arrive.

### Characteristics and Internal Working

- An insertion links a node at the tail. A removal takes the item at the head.
- The no-argument constructor uses `Integer.MAX_VALUE` as the limit. It does not allocate that many nodes at startup.
- An explicit capacity lets a slow consumer apply backpressure to a producer using `put()`.

### LinkedBlockingQueue Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `LinkedBlockingQueue()` | `new LinkedBlockingQueue<>()` | Empty queue with the default limit |
| `LinkedBlockingQueue(int capacity)` | `new LinkedBlockingQueue<>(2)` | Limit the queue to two items |
| `LinkedBlockingQueue(Collection<? extends E> c)` | `new LinkedBlockingQueue<>(List.of("A", "B"))` | Copy in iteration order with the default limit |

**Practice** — [LinkedBlockingQueue/Implementation.java](LinkedBlockingQueue/Implementation.java) follows `Download`, `Process` and `Upload` through a two-slot queue.

## Producer-Consumer Example

Run [Implementation.java](Implementation.java). The first example compares the method pairs. The second uses a producer and a consumer.

1. The producer submits `Task-A` and `Task-B`, followed by a reserved `STOP` message.
2. The consumer calls `take()` for each item and processes the two tasks in FIFO order.
3. On receiving `STOP`, the consumer exits. The main thread calls `join()` to wait for completion.

```text
Processing: Task-A
Processing: Task-B
```

`BlockingQueue` has no built-in `close()`. A reserved end marker works here because there is one consumer. With several consumers, plan how **each** one will stop.

## Common Mistakes

| Mistake | Reality |
|---------|---------|
| Every method on a blocking queue waits | `offer(e)` and `poll()` return immediately with respect to capacity and availability |
| `remainingCapacity() > 0` reserves a slot | Another producer can fill it. Check the result of `offer(e)` |
| A large default limit prevents memory problems | A backlog can exhaust memory well before the limit |
| Catching `InterruptedException` and continuing silently | Propagate the exception or restore the interrupt flag and exit the task |

## Quick Revision

| Requirement | Choice |
|-------------|--------|
| Fixed-size FIFO buffer | **ArrayBlockingQueue** |
| Linked FIFO buffer with an optional limit | **LinkedBlockingQueue** |
| Wait for work or space | `take()` / `put()` |
| Give up after a deadline | Timed `poll()` / `offer()` |

**Next** — [Non-blocking queues](../B_NonBlockingQueue/About.md) cover the case where a worker can do something else if no item is ready.
