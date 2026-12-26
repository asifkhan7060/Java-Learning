# Java Non-Blocking Queues

> **Scope** — Learn `ConcurrentLinkedQueue` and `ConcurrentLinkedDeque` together. Both let threads share work. Choose between them by deciding **which ends you need**.

## What is a Non-Blocking Queue?

Imagine a worker checking for a print job. If there is no job, it can do something else and check again later.

```java
Queue<String> jobs = new ConcurrentLinkedQueue<>();
System.out.println(jobs.poll());   // null

jobs.offer("Report");
System.out.println(jobs.peek());   // Report
System.out.println(jobs.poll());   // Report
```

`poll()` returns `null` when the queue is empty. It does not wait for a producer. If you want the worker to wait for a job, use `take()` on a [BlockingQueue](../A_BlockingQueue/About.md).

### Hierarchy

```text
Collection
└── Queue
    ├── ConcurrentLinkedQueue
    └── Deque
        └── ConcurrentLinkedDeque
```

Both classes belong to `java.util.concurrent`. Declare the reference as `Queue` for FIFO operations or `Deque` to access both ends.

## Quick Comparison

| Feature | [`ConcurrentLinkedQueue`](#concurrentlinkedqueue) | [`ConcurrentLinkedDeque`](#concurrentlinkeddeque) |
|---|---|---|
| Reference type | `Queue<E>` | `Deque<E>` |
| Internal structure | Singly linked nodes | Doubly linked nodes |
| Insert | Tail | Front or rear |
| Remove | Head | Front or rear |
| Processing order | FIFO | FIFO or LIFO |
| Example | Collect print jobs in arrival order | Put an urgent job at the front |

### Common Characteristics

- Both support concurrent access. A plain `LinkedList` or `ArrayDeque` needs external coordination for concurrent writes.
- Both allow duplicates and reject `null`. This makes a `null` result from `poll()` unambiguous.
- Both are unbounded. A fast producer can build up a backlog because there is no capacity limit to slow it down.
- Both use non-blocking algorithms. Under contention, a thread may retry an update. Neither class provides `put()` or `take()`.
- Their iterators are **weakly consistent**. They can reflect some changes made during traversal without throwing `ConcurrentModificationException`. A traversal is not a fixed snapshot.

### Constructors

| Start with | Queue | Deque |
|---|---|---|
| No elements | `new ConcurrentLinkedQueue<>()` | `new ConcurrentLinkedDeque<>()` |
| An existing collection `c` | `new ConcurrentLinkedQueue<>(c)` | `new ConcurrentLinkedDeque<>(c)` |

Both copy element references in the source's iteration order. Neither constructor takes a capacity.

---

## ConcurrentLinkedQueue

Use this for **FIFO** processing when multiple threads submit or retrieve items.

```text
poll() ← [10] → [20] → [30] ← offer(40)
          head           tail

After offer(40)   [10, 20, 30, 40]
After poll()      [20, 30, 40]       returns 10
```

| Method | Purpose |
|---|---|
| `offer(e)` / `add(e)` | Insert at the tail |
| `peek()` / `element()` | Read the head. On empty, `peek()` returns `null` and `element()` throws. |
| `poll()` / `remove()` | Remove the head. On empty, `poll()` returns `null` and `remove()` throws. |
| `remove(o)` / `contains(o)` | Remove one matching element or check for a match |
| `iterator()` | Traverse from head to tail |

> **Practice** — [ConcurrentLinkedQueue/Implementation.java](ConcurrentLinkedQueue/Implementation.java) shows FIFO removal, a second producer and the empty result.

---

## ConcurrentLinkedDeque

Use this when threads need **both ends**. A normal job can enter at the rear while an urgent job enters at the front.

```java
Deque<Integer> jobs = new ConcurrentLinkedDeque<>();
jobs.offerLast(20);
jobs.offerFirst(10);
jobs.offerLast(30);                  // [10, 20, 30]

System.out.println(jobs.pollLast()); // 30
System.out.println(jobs.poll());     // 10
System.out.println(jobs);            // [20]
```

| Operation | Front | Rear |
|---|---|---|
| Insert | `addFirst(e)` / `offerFirst(e)` | `addLast(e)` / `offerLast(e)` |
| Read | `peekFirst()` | `peekLast()` |
| Remove | `pollFirst()` | `pollLast()` |
| Remove a match | `removeFirstOccurrence(o)` | `removeLastOccurrence(o)` |

- **FIFO** — `offerLast(e)` followed by `pollFirst()`.
- **LIFO** — `push(e)` followed by `pop()`. Both use the front. On an empty deque, `pop()` throws and `pollFirst()` returns `null`.

> **Reference type** — `Queue<Integer> q = new ConcurrentLinkedDeque<>();` is valid. To call `offerFirst()` or `pollLast()`, declare the reference as `Deque<Integer>`.

> **Practice** — [ConcurrentLinkedDeque/Implementation.java](ConcurrentLinkedDeque/Implementation.java) shows both ends, stack operations and a producer thread.

---

## Blocking vs Non-Blocking

| Requirement | Non-blocking choice | Choice with waiting methods |
|---|---|---|
| FIFO | `ConcurrentLinkedQueue` | `ArrayBlockingQueue` or `LinkedBlockingQueue` |
| Both ends | `ConcurrentLinkedDeque` | `LinkedBlockingDeque` |
| No work available | `poll()` returns `null` | `take()` waits. Immediate `poll()` is still available. |
| Limit the backlog | No built-in capacity bound | Supply a fixed capacity and use `put()` to wait for space |

## Performance and Common Mistakes

| Operation | Typical work without contention |
|---|---|
| Insert or remove at a supported end | Usually O(1) amortized |
| `contains(o)`, `remove(o)` or traversal | O(n) |
| `size()` | O(n). The result may already be stale while other threads are changing the queue. |

**Why avoid `if (!pending.isEmpty()) pending.remove()`?** Another consumer could remove the last job between those two calls. Use the result of a single `poll()`.

```java
Queue<String> pending = new ConcurrentLinkedQueue<>();
pending.offer("Report");
String job = pending.poll();
if (job != null) {
    System.out.println("Processing " + job);
}
```

A `null` result only means no job was available **at that moment**. A producer may add one later.

> **Quick Revision** — Start with `ConcurrentLinkedQueue` for FIFO. Add `ConcurrentLinkedDeque` when both ends matter. If a worker should wait, choose a blocking queue.

[Java 21 API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/package-summary.html) — [ConcurrentLinkedQueue](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ConcurrentLinkedQueue.html) · [ConcurrentLinkedDeque](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ConcurrentLinkedDeque.html)

[Back to Queue](../../About.md) · [Specialized queues](../Z_Last_Priority/About.md)
