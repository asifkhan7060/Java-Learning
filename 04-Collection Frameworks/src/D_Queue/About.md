# Java Queue Interface

> **Scope** — Start with `Queue`, `LinkedList`, `PriorityQueue`, `Deque` and `ArrayDeque`. After you learn threads, use the three shared guides below. Each links to its own runnable examples.

| Study order | Examples and guides | What to practise |
|---|---|---|
| Core | [Queue](Implementation.java) · [PriorityQueue](PriorityQueue/Implementation.java) · [Deque](Deque/Implementation.java) · [ArrayDeque](Deque/ArrayDeque/Implementation.java) | FIFO, priority, both ends and LIFO |
| A | [BlockingQueue](Queue_Multithreading_Interfaces/A_BlockingQueue/About.md) | Bounded buffers and producer–consumer coordination |
| B | [Non-blocking queues](Queue_Multithreading_Interfaces/B_NonBlockingQueue/About.md) | Thread-safe FIFO and double-ended operations |
| Z | [Last priority](Queue_Multithreading_Interfaces/Z_Last_Priority/About.md) | Priority, handoff, delay, blocking deques and transfers |

Use **Java 21+** for the full examples, including `Deque.reversed()`. The snippets assume `java.util.*` and, for multithreading, `java.util.concurrent.*`. Run the linked `Implementation.java` files for complete programs.

## What is Queue?

`Queue<E>` is a child interface of `Collection<E>` that stores elements waiting to be processed. Most Queue implementations follow **FIFO (First In, First Out)**: the first element inserted is normally the first one removed.

```java
public interface Queue<E> extends Collection<E>
```

Elements are commonly inserted at the **rear (tail)** and removed from the **front (head)**.

```text
poll() ← [10] [20] [30] [40] ← offer(e)
          head           tail

poll() returns 10, leaving [20, 30, 40].
```

**Example:** A printer normally processes documents in the order they were submitted.

```java
Queue<String> documents = new LinkedList<>();
documents.offer("Report");
documents.offer("Invoice");
documents.offer("Resume");

System.out.println(documents.poll()); // Report
```

> **Important:** FIFO is the common Queue behavior, but not every Queue follows FIFO. `PriorityQueue` removes elements according to priority.

## Why Do We Need Queue?

A `List` is useful when we need index-based access or insertion at a particular position. Sequential processing usually needs simpler operations:

- Add an item for later processing.
- Process the next available item.
- Examine the next item without removing it.
- Follow the ordering rule of the selected Queue implementation.

Common examples include waiting lines, printer jobs, request handling, BFS, and task processing.

## Queue Hierarchy

```text
Iterable
└── Collection
    └── Queue
        ├── PriorityQueue
        ├── ConcurrentLinkedQueue
        ├── Deque
        │   ├── ArrayDeque
        │   ├── LinkedList
        │   └── ConcurrentLinkedDeque
        └── BlockingQueue
            ├── ArrayBlockingQueue
            ├── LinkedBlockingQueue
            ├── PriorityBlockingQueue
            ├── DelayQueue
            ├── SynchronousQueue
            ├── BlockingDeque → LinkedBlockingDeque
            └── TransferQueue → LinkedTransferQueue
```

The diagram omits abstract base classes and shows each type once. `Queue`, `Deque`, `BlockingQueue`, `BlockingDeque` and `TransferQueue` are interfaces. The implementations shown under them are classes.

- `PriorityQueue` supports `Queue` through `AbstractQueue`. It does not implement `Deque`.
- `Deque` extends `Queue` and, from Java 21, `SequencedCollection`.
- `LinkedList` implements both `List` and `Deque`. A `Queue` reference exposes only the queue and collection operations.
- `BlockingQueue` extends `Queue`. `TransferQueue` extends `BlockingQueue`.
- `BlockingDeque` extends **both** `BlockingQueue` and `Deque`.

## Why Multiple Queue Implementations?

The `Queue` interface defines **what** operations are available. Each implementation decides **how** elements are stored and processed.

- `LinkedList` — linked nodes with List and Deque operations.
- `PriorityQueue` — processes elements according to priority.
- `ArrayDeque` — resizable circular array for a FIFO Queue or LIFO Stack.
- Blocking and concurrent queues — support communication between threads. Study them later.

## Queue Implementations — Quick Comparison

| Feature | **LinkedList** | **PriorityQueue** | **ArrayDeque** |
|---------|:--------------:|:-----------------:|:--------------:|
| Interface implemented | List + Deque | Queue | Deque (therefore Queue) |
| Internal structure | Doubly linked list | Binary heap | Resizable circular array |
| Ordering | FIFO when used as Queue | Priority order | FIFO or LIFO |
| Null allowed | Yes | No | No |
| Duplicates | Yes | Yes | Yes |
| Add / offer | O(1) at tail | O(log n) | Amortized O(1) at ends |
| Remove / poll | O(1) at head | O(log n) | Amortized O(1) at ends |
| Peek | O(1) | O(1) | O(1) |
| Thread-safe | No | No | No |

> **Selection rule:** Use `ArrayDeque` for most ordinary Queue or Stack tasks, `PriorityQueue` when priority ordering is required, and `LinkedList` when its List/Deque capabilities are also useful.

## Core Queue Methods

Queue defines six important methods. Each operation has an exception-based version and a special-value version.

| Operation | Exception-based | Special-value method | Empty / unavailable behavior |
|-----------|-----------------|-----------------------|------------------------------|
| Insert | `add(e)` | `offer(e)` | On a full bounded queue, `add()` throws `IllegalStateException` and `offer()` returns `false` |
| Remove head | `remove()` | `poll()` | `remove()` throws; `poll()` returns `null` |
| Examine head | `element()` | `peek()` | `element()` throws; `peek()` returns `null` |

### Inherited from Collection

These general methods come from `Collection`.

```text
addAll()          remove(Object)       removeAll()
retainAll()       removeIf()           contains()
containsAll()     size()               isEmpty()
clear()           toArray()            iterator()
stream()          parallelStream()     spliterator()
```

For unbounded queues such as `ArrayDeque`, `add()` and `offer()` normally both succeed for valid non-null elements. The difference matters with capacity-restricted queues such as `ArrayBlockingQueue`.

---

# LinkedList as Queue

## Overview — What is LinkedList as Queue?

`LinkedList<E>` implements both `List<E>` and `Deque<E>`. Since `Deque` extends `Queue`, LinkedList can be used as a Queue.

```java
Queue<Integer> queue = new LinkedList<>();
```

When accessed through a `Queue` reference, use FIFO operations: insert at the tail and remove from the head.

## Main Characteristics

- Uses a doubly linked list internally, with references to the first and last nodes.
- Adding at the tail and removing from the head take O(1) time.
- Allows duplicates and `null` values.
- Indexed access requires traversal; it is not fast random access.
- Not synchronized and not thread-safe by default.
- Also supports Deque operations at both ends.

## Internal Structure — Doubly Linked List

Each node stores an element and links to the previous and next nodes.

```text
       head                 tail
        ↓                    ↓
null ← [10] ⇄ [20] ⇄ [30] ⇄ [40] → null
```

As a Queue, `offer()` adds at the tail, `poll()` removes from the head, and `peek()` reads the head without removing it.

## LinkedList Constructors

| Constructor | Purpose |
|-------------|---------|
| `LinkedList()` | Creates an empty LinkedList |
| `LinkedList(Collection<? extends E> c)` | Creates a LinkedList containing another collection's elements in iterator order |

## Creating LinkedList as Queue

```java
Queue<String> queue = new LinkedList<>();
queue.offer("A");
queue.offer("B");
queue.offer("C");

System.out.println(queue);        // [A, B, C]
System.out.println(queue.peek()); // A
System.out.println(queue.poll()); // A
```

## Queue Operations and Performance

| Operation | Complexity | Behavior |
|-----------|------------|----------|
| `offer()` / `add()` | O(1) | Add at tail |
| `poll()` / `remove()` | O(1) | Remove head |
| `peek()` / `element()` | O(1) | Read head |
| `contains()` / `remove(Object)` | O(n) | Search for an element |

## When to Use LinkedList as Queue?

Use it when you also need LinkedList's List or Deque capabilities. For a simple Queue or Stack, `ArrayDeque` is generally the better default because it usually has lower per-element memory overhead and efficient end operations.

> **Practice** — [Implementation.java](Implementation.java) shows how `LinkedList` works through both `Queue` and `Deque` references. Avoid inserting `null`, because `poll()` also returns `null` for an empty queue.

---

# PriorityQueue

## Overview — What is PriorityQueue?

`PriorityQueue<E>` is a class that implements `Queue`. It processes elements according to **priority**, not insertion order. By default, the head is the least element according to natural ordering. A `Comparator` can change the ordering.

## Why Do We Need PriorityQueue?

A normal FIFO Queue processes the earliest inserted item first. Some tasks need the smallest, largest, or otherwise highest-priority item first.

Examples: Top K element problems, priority-based scheduling, and Dijkstra's shortest-path algorithm.

## Main Characteristics

- Extends `AbstractQueue` and supports `Queue` operations. It does **not** implement `Deque`.
- Uses a binary heap internally.
- Default ordering gives min-heap behavior; a Comparator can create max-heap behavior.
- Allows duplicates but does not allow `null`.
- `peek()` returns the element with the highest priority under its ordering rule.
- Its iterator and printed representation are **not guaranteed to be sorted**.
- Not synchronized and not thread-safe.

## Internal Structure — Binary Heap

A PriorityQueue uses an array to represent a **complete binary heap**. In the default min-heap, each parent is less than or equal to its children, so the smallest element stays at the root.

```text
          10                 Root / head
         /  \
       20    30
      /  \
    40    50
```

The heap is not a fully sorted array. See [Heap.md](PriorityQueue/Heap.md) for insertion and removal dry runs.

## PriorityQueue Constructors

| Constructor | Purpose |
|-------------|---------|
| `PriorityQueue()` | Default initial capacity and natural ordering |
| `PriorityQueue(int initialCapacity)` | Sets initial capacity; uses natural ordering |
| `PriorityQueue(Comparator<? super E> comparator)` | Uses the supplied Comparator |
| `PriorityQueue(int initialCapacity, Comparator<? super E> comparator)` | Sets capacity and ordering |
| `PriorityQueue(Collection<? extends E> c)` | Creates a queue from a collection |
| `PriorityQueue(PriorityQueue<? extends E> c)` | Creates a queue from another PriorityQueue |
| `PriorityQueue(SortedSet<? extends E> c)` | Creates a queue from a SortedSet |

## Creating Min-Heap and Max-Heap

```java
// Default: smallest element has the highest priority
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

// Reverse order: largest element has the highest priority
PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Comparator.reverseOrder());

minHeap.offer(40);
minHeap.offer(10);
minHeap.offer(30);
System.out.println(minHeap.peek()); // 10
```

## Comparable and Comparator

- **Comparable:** Defines natural ordering inside a class using `compareTo()`.
- **Comparator:** Defines an external or custom ordering using `compare()`.

```java
record Task(String name, int priority) {}

Queue<Task> tasks = new PriorityQueue<>(
        Comparator.comparingInt(Task::priority).thenComparing(Task::name)
);
tasks.offer(new Task("Upload", 2));
tasks.offer(new Task("Backup", 2));
System.out.println(tasks.poll().name());  // Backup
```

Here `comparingInt` checks the priority first. When two values tie, `thenComparing` compares the names. A `PriorityQueue` can store both items even if the comparator returns zero. Ties without a secondary rule have no guaranteed removal order.

Use a Comparator when a different priority rule is needed without changing the element class.

## Important Operations and Complexity

| Method | Purpose | Complexity |
|--------|---------|------------|
| `offer()` / `add()` | Insert and restore heap order | O(log n) |
| `poll()` / `remove()` | Remove head and restore heap order | O(log n) |
| `peek()` / `element()` | Read the head | O(1) |
| `contains()` / `remove(Object)` | Search for a specific element | O(n) |

Use repeated `poll()` when you need priority order. Printing or iterating over the PriorityQueue does not guarantee sorted order.

> **Implementation:** See [PriorityQueue/Implementation.java](PriorityQueue/Implementation.java) for Min-Heap, Max-Heap, and Comparator examples. See [Heap.md](PriorityQueue/Heap.md) for internal working.

---

# Deque Interface

## What is Deque?

`Deque<E>` means **Double-Ended Queue**. It extends `Queue` and allows insertion and removal at both the front and rear.

```java
public interface Deque<E> extends Queue<E>, SequencedCollection<E>
```

The `SequencedCollection` relationship applies from Java 21 onward.

## Why Do We Need Deque?

A normal Queue focuses on insertion at the rear and removal from the front. Deque adds flexibility and can behave as either a FIFO Queue or a LIFO Stack.

```text
addFirst(e) → [10] [20] [30] [40] ← addLast(e)
               ↑              ↑
          removeFirst()   removeLast()
              FRONT          REAR
```

## Main Characteristics

- Supports insertion, removal, and examination at both ends.
- Can be used as a Queue (FIFO) or Stack (LIFO).
- Does not provide index-based access.
- Null support depends on the implementation; `ArrayDeque` does not allow null.
- Common implementations are `ArrayDeque` and `LinkedList`.

## Deque Interface Methods

| Purpose | Front | Rear |
|---------|-------|------|
| Insert / exception | `addFirst(e)` | `addLast(e)` |
| Insert / special value | `offerFirst(e)` | `offerLast(e)` |
| Remove / exception | `removeFirst()` | `removeLast()` |
| Remove / special value | `pollFirst()` | `pollLast()` |
| Examine / exception | `getFirst()` | `getLast()` |
| Examine / special value | `peekFirst()` | `peekLast()` |

Other useful methods:

- `push(e)` / `pop()` — Stack-style insert/remove at the front.
- `removeFirstOccurrence(o)` / `removeLastOccurrence(o)` — remove a matching element from the selected end.
- `descendingIterator()` — iterates from rear to front.
- `reversed()` — returns a reverse-order view in Java 21+. Changes through this view affect the original deque.

> **Practice** — [Deque/Implementation.java](Deque/Implementation.java) covers both ends, matching values, traversal, FIFO and LIFO.

## Deque Implementations — Quick Comparison

| Feature | **ArrayDeque** | **LinkedList** |
|---------|:--------------:|:--------------:|
| Internal structure | Resizable circular array | Doubly linked list |
| Add/remove at both ends | Amortized O(1) | O(1) |
| Null allowed | No | Yes |
| Index-based access | No | Yes, but O(n) |
| Memory overhead | Usually lower | Higher due to node links |
| Thread-safe | No | No |

---

# ArrayDeque

## Overview — What is ArrayDeque?

`ArrayDeque<E>` is a resizable-array implementation of `Deque`. It supports efficient insertion and removal at both ends and can be used as a Queue or Stack.

```java
Deque<Integer> deque = new ArrayDeque<>();
```

## Why Do We Need ArrayDeque?

It is an efficient general-purpose choice for Queue and Stack operations without creating a separate node object for each element. It is often preferred over LinkedList for simple Queue/Deque use and over the legacy Stack class for Stack use.

## Main Characteristics

- Uses a resizable circular array internally.
- Grows automatically when more capacity is required.
- Allows duplicates but does not allow `null`.
- End operations are amortized O(1).
- Does not support index-based access.
- Not thread-safe.

## Internal Structure — Circular Array

The array is treated as circular. When the head reaches the array boundary, it wraps around so free positions can be reused without shifting all elements. When the array becomes full, it grows and copies the elements.

> **Internal concept:** See [Circular_Array.md](Deque/ArrayDeque/Circular_Array.md) for the circular-array diagram and dry run.

## ArrayDeque Constructors

| Constructor | Purpose |
|-------------|---------|
| `ArrayDeque()` | Creates an empty deque with default capacity |
| `ArrayDeque(int numElements)` | Creates a deque sized for the expected number of elements |
| `ArrayDeque(Collection<? extends E> c)` | Creates a deque containing another collection's elements |

## Creating ArrayDeque

```java
Queue<Integer> queue = new ArrayDeque<>(); // FIFO through Queue
Deque<Integer> deque = new ArrayDeque<>(); // Operations at both ends
Deque<Integer> stack = new ArrayDeque<>(); // LIFO using push() / pop()
```

Prefer an interface reference (`Queue` or `Deque`) when only interface methods are needed.

## Important Operations and Performance

| Operation | Typical complexity |
|-----------|--------------------|
| Add at front/rear | Amortized O(1) |
| Remove at front/rear | Amortized O(1) |
| Peek at either end | O(1) |
| Search (`contains`) | O(n) |

Use ArrayDeque for ordinary FIFO Queue operations, Stack operations, and sliding-window/deque problems. Avoid it when null elements or blocking thread coordination are required.

> **Implementation:** See [ArrayDeque/Implementation.java](Deque/ArrayDeque/Implementation.java) for Queue, Deque, and Stack examples.

## LinkedList as Deque

LinkedList also implements `Deque`, so it supports `addFirst()`, `addLast()`, `pollFirst()`, `pollLast()`, `push()`, and `pop()`. Its Queue and Deque examples are together in [Implementation.java](Implementation.java) to avoid duplicate files.

---

# Choosing the Right Queue Implementation

| Requirement | Suitable choice | Reason |
|-------------|-----------------|--------|
| Simple FIFO Queue | `ArrayDeque` | Efficient operations at both ends |
| Need List and Queue/Deque features | `LinkedList` | Implements List and Deque |
| Smallest/largest item first | `PriorityQueue` | Heap-based priority ordering |
| Stack (LIFO) behavior | `ArrayDeque` | `push()` and `pop()` at the front |
| Producer-consumer with waiting | `BlockingQueue` implementation | `put()` / `take()` coordinate threads |
| Concurrent non-blocking FIFO | `ConcurrentLinkedQueue` | Thread-safe without blocking waits |

# Queue Applications in DSA

- **BFS:** A Queue processes graph or tree nodes level by level.
- **Level Order Traversal:** A Queue stores the next tree nodes to visit.
- **Sliding Window:** A Deque maintains useful elements at both ends.
- **Top K Elements:** A PriorityQueue helps keep the smallest or largest K values.
- **Scheduling:** Queue or PriorityQueue processes tasks by arrival or priority.

# Multithreading Learning Roadmap

1. **Before threads** — Practise `Queue`, `LinkedList`, `PriorityQueue`, heaps, comparators, `Deque` and `ArrayDeque`.
2. **After `Thread`, `Runnable` and synchronization** — Run the [producer–consumer example](Queue_Multithreading_Interfaces/A_BlockingQueue/Implementation.java). Try `put()`, `take()` and timed `offer()` / `poll()`. Compare `ArrayBlockingQueue` with `LinkedBlockingQueue`.
3. **Non-blocking access** — Compare `ConcurrentLinkedQueue` and `ConcurrentLinkedDeque`. Start with FIFO and then practise operations at both ends.
4. **Last priority** — Revisit `PriorityBlockingQueue` after heaps and `SynchronousQueue` with thread pools. Continue with `DelayQueue`, `BlockingDeque` / `LinkedBlockingDeque`, `TransferQueue` / `LinkedTransferQueue` and deeper concurrent internals when needed.

# Common Mistakes

- Assuming every Queue follows FIFO; PriorityQueue follows priority ordering.
- Assuming PriorityQueue iteration or printing displays sorted order.
- Using `remove()` or `element()` on an empty Queue without handling the exception.
- Assuming ArrayDeque permits null; it does not.
- Assuming LinkedList is only a List; it also implements Deque and can be used as Queue.
- Treating PriorityQueue as a Deque; it does not implement Deque.
- Assuming ordinary Queue implementations are thread-safe.

# Best Practices

- Prefer interface references such as `Queue<E>` and `Deque<E>` when possible.
- Use ArrayDeque as the default for ordinary FIFO Queue and Stack operations unless another behavior is required.
- Use PriorityQueue only when priority-based removal is required.
- Use `offer()`, `poll()`, and `peek()` when special-value behavior is useful.
- Choose blocking or concurrent implementations only when the application needs thread coordination.

# Quick Revision

```text
Queue          → Usually FIFO
Deque          → Insert/remove from both ends
LinkedList     → List + Deque; can be used as Queue
ArrayDeque     → Circular array; Queue + Stack use
PriorityQueue  → Binary heap; priority-based removal

Queue methods:
add() / offer()       → Insert
remove() / poll()     → Remove head
element() / peek()   → Examine head

Learn now: Queue → LinkedList → PriorityQueue → Deque → ArrayDeque
Learn later: BlockingQueue and concurrent implementations
```
