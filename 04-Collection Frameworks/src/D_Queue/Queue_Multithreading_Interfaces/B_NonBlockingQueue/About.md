# Java Non-Blocking Queues

> **Scope** — Study **ConcurrentLinkedQueue** and **ConcurrentLinkedDeque** together. Both let threads share work. The main decision is whether you need FIFO access or operations at both ends.
>
> The examples use `java.util.*` and `java.util.concurrent.*`.

## What is a Non-Blocking Queue?

A worker calls `poll()` to try to claim the next item. If the queue is empty, it gets `null` and can continue with another task. It does not have to wait for a producer.

**Non-blocking** describes the behavior of these implementations. Java provides the `Queue` and `Deque` interfaces here. There is no separate `NonBlockingQueue` interface.

### Hierarchy

```text
Collection → Queue
                ├── ConcurrentLinkedQueue
                └── Deque → ConcurrentLinkedDeque
```

Both classes are in `java.util.concurrent`.

```java
Queue<Integer> queue = new ConcurrentLinkedQueue<>();
Deque<Integer> deque = new ConcurrentLinkedDeque<>();
```

### Why Do We Need These Classes?

Suppose two workers share a list of completed downloads. When a worker finds a download, it processes it. When there is none, it can check for another kind of work.

- `ArrayDeque` and `LinkedList` require external coordination for concurrent modification.
- `ConcurrentLinkedQueue` lets either worker safely claim the next available download.
- `ConcurrentLinkedDeque` also lets a worker place an urgent retry at the front.

If the worker's only job is to **wait for new downloads**, use `BlockingQueue.take()` instead of calling `poll()` repeatedly in a tight loop.

## Implementations — Quick Comparison

| Feature | **ConcurrentLinkedQueue** | **ConcurrentLinkedDeque** |
|---------|:-------------------------:|:-------------------------:|
| Interface | `Queue` | `Deque` |
| Internal structure | Singly linked nodes | Doubly linked nodes |
| Insert | Tail | Front or rear |
| Remove | Head | Front or rear |
| Ordering | FIFO | FIFO or LIFO |
| Empty result | `poll() → null` | `pollFirst()` / `pollLast() → null` |
| Thread-safe | ✅ | ✅ |
| Allows duplicates | ✅ | ✅ |
| Allows `null` | ❌ | ❌ |
| Fixed capacity | ❌ | ❌ |
| `put()` / `take()` | ❌ | ❌ |
| `size()` | O(n) | O(n) |

### Common Characteristics

- Both use linked nodes and atomic updates so multiple threads can safely insert and remove elements.
- Neither sets a fixed upper limit. If producers are faster than consumers, pending items can keep using more memory.
- Their iterators are **weakly consistent**. They can reflect some concurrent changes without throwing `ConcurrentModificationException`. An iteration is not a frozen copy.
- `size()` walks the nodes. A concurrent change can make the count stale before the traversal finishes.

## ConcurrentLinkedQueue

### Overview

`ConcurrentLinkedQueue<E>` is a **thread-safe FIFO queue**. Use it when producers append work and consumers claim the oldest available item.

### ConcurrentLinkedQueue Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `ConcurrentLinkedQueue()` | `new ConcurrentLinkedQueue<>()` | Create an empty queue |
| `ConcurrentLinkedQueue(Collection<? extends E> c)` | `new ConcurrentLinkedQueue<>(List.of(10, 20))` | Copy elements in iteration order |

### Important Methods

| Method | Purpose |
|--------|---------|
| `offer(e)` / `add(e)` | Insert at the tail |
| `peek()` | Read the head without removing it |
| `poll()` | Remove and return the head, or return `null` |
| `remove()` / `element()` | Remove / examine the head, throwing if empty |
| `contains(o)` / `remove(o)` | Search for / remove a matching item |
| `iterator()` | Traverse while allowing concurrent changes |

### Example

```java
Queue<Integer> queue = new ConcurrentLinkedQueue<>(List.of(10, 20));

queue.offer(30);                  // [10, 20, 30]
System.out.println(queue.peek()); // 10, still present
System.out.println(queue.poll()); // 10, now removed
System.out.println(queue);        // [20, 30]
```

**Practice** — [ConcurrentLinkedQueue/Implementation.java](ConcurrentLinkedQueue/Implementation.java) adds `40` and `50` from a producer thread and shows what an empty `poll()` returns.

## ConcurrentLinkedDeque

### Overview

`ConcurrentLinkedDeque<E>` is a **thread-safe double-ended queue**. Both ends are available to all threads. You decide how to use them.

### ConcurrentLinkedDeque Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `ConcurrentLinkedDeque()` | `new ConcurrentLinkedDeque<>()` | Create an empty deque |
| `ConcurrentLinkedDeque(Collection<? extends E> c)` | `new ConcurrentLinkedDeque<>(List.of(20, 30))` | Copy in order from first to last |

### Important Methods

| Operation | Front | Rear |
|-----------|-------|------|
| Insert | `offerFirst(e)` / `addFirst(e)` | `offerLast(e)` / `addLast(e)` |
| Examine | `peekFirst()` | `peekLast()` |
| Remove | `pollFirst()` | `pollLast()` |

Use `offerLast()` with `pollFirst()` for **FIFO**. For **LIFO**, `push()` and `pop()` both work at the front. `pop()` throws if the deque is empty, so use `pollFirst()` when an empty result is expected.

### Example

```java
Deque<Integer> deque = new ConcurrentLinkedDeque<>(List.of(20, 30));

deque.offerFirst(10);                  // [10, 20, 30]
deque.offerLast(40);                   // [10, 20, 30, 40]
System.out.println(deque.pollFirst()); // 10
System.out.println(deque.pollLast());  // 40
System.out.println(deque);             // [20, 30]
```

**Practice** — [ConcurrentLinkedDeque/Implementation.java](ConcurrentLinkedDeque/Implementation.java) also demonstrates two producers adding at opposite ends.

## Why Check the Result of poll()?

Suppose `[10]` is the entire queue. Each individual call is thread-safe, but two separate calls can be interrupted by another thread's operation.

| Step | Worker A | Worker B | Queue |
|------|----------|----------|-------|
| 1 | `isEmpty()` returns `false` | — | `[10]` |
| 2 | — | `poll()` returns `10` | `[]` |
| 3 | `remove()` throws `NoSuchElementException` | — | `[]` |

Claim the item in **one operation** and check what you actually received.

```java
Integer item = queue.poll();
if (item != null) {
    System.out.println("Processing " + item);
}
```

> **Key Point** — An empty result describes that attempt. A producer may add another item immediately afterwards.

## Blocking vs Non-Blocking

| Requirement | **Non-blocking choice** | **Blocking choice** |
|-------------|-------------------------|---------------------|
| FIFO | `ConcurrentLinkedQueue` | `ArrayBlockingQueue` / `LinkedBlockingQueue` |
| Both ends | `ConcurrentLinkedDeque` | `LinkedBlockingDeque` |
| No work available | `poll()` returns `null` | `take()` can wait |
| Nothing at the front | `pollFirst()` returns `null` | `takeFirst()` can wait |
| Limit a growing backlog | No capacity limit | Set an explicit capacity and use `put()` or `putFirst()` |

A blocking queue also offers immediate operations. Calling `poll()` on an empty `ArrayBlockingQueue` returns `null`, just as it does on an empty `ConcurrentLinkedQueue`.

## Quick Revision

- **ConcurrentLinkedQueue** — use FIFO when a worker can continue on an empty result.
- **ConcurrentLinkedDeque** — use both ends when urgent and ordinary tasks share a deque.
- **BlockingQueue** — [wait for the next item or a free slot](../A_BlockingQueue/About.md).
- **BlockingDeque** — [wait at either end](../Z_Last_Priority/About.md#blockingdeque-and-linkedblockingdeque).
