> **Scope of This MD:**
> 
> This document covers the essential **Queue** and **Deque** concepts and the implementations :- **PriorityQueue and ArrayDeque**.
> - LinkedList was already Covered in List & Other Implementations comes under Multithreading Concept so it keeps as separately in [Queue_Multithreading_Interfaces](Queue_Multithreading_Interfaces) Folder

# Java Queue Interface

## What is Queue?

`Queue<E>` is a child interface of `Collection<E>` that stores elements waiting to be processed. 
- Most Queue implementations follow **FIFO (First In, First Out)**

```java
public interface Queue<E> extends Collection<E>
```

## Queue Hierarchy

```text
Iterable
   └── Collection
         └── Queue (interface)
               ├── ConcurrentLinkedQueue (class)
               ├── AbstractQueue(class) → PriorityQueue
               ├── Deque (interface)
               │     ├── ArrayDeque (class)
               │     ├── LinkedList (class)
               │     ├── ConcurrentLinkedDeque (class)
               │     └── BlockingDeque ── extends BlockingQueue and Deque
               │               └── LinkedBlockingDeque (class)
               └── BlockingQueue (interface)
                     ├── ArrayBlockingQueue
                     ├── LinkedBlockingQueue
                     ├── PriorityBlockingQueue
                     ├── DelayQueue
                     ├── SynchronousQueue
                     └── TransferQueue (interface)
                             └── LinkedTransferQueue
               

Deque ── extends Queue & SequencedCollection 
```

**Important relationships:**

- `PriorityQueue` extends `AbstractQueue`, which implements `Queue`. `PriorityQueue` does **not** implement `Deque`.
- `Deque` extends `Queue` and supports operations at both ends.
- `LinkedList` implements both `List` and `Deque`; it can be used through a `Queue`, `Deque`, or `List` reference.
- `BlockingQueue` extends `Queue`, and `TransferQueue` extends `BlockingQueue`.
- Since Java 21, `Deque` also extends `SequencedCollection`.

### FIFO

Elements are commonly inserted at the **rear (tail)** and removed from the **front (head)**.

```text
poll()                           offer()
   ↓                                ↓
  [10] ← [20] ← [30] ← [40]  ← new item
  Head                 Tail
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

## Queue Implementations — Quick Comparison

| Feature | **LinkedList** | **PriorityQueue** | **ArrayDeque** |
|---------|:--------------:|:-----------------:|:--------------:|
| Internal structure | Doubly linked list | Binary heap | Resizable circular array |
| Ordering | FIFO when used as Queue | Priority order | FIFO or LIFO |
| Allows `null` | ✅ | ❌ | ❌ |
| Duplicates | ✅ | ✅ | ✅ |
| Add / offer | O(1) at tail | O(log n) | Amortized O(1) at ends |
| Remove / poll | O(1) at head | O(log n) | Amortized O(1) at ends |
| Peek | O(1) | O(1) | O(1) |
| Thread-safe | ❌ | ❌ | ❌ |

> **Selection rule:** Use `ArrayDeque` for most ordinary Queue or Stack tasks, `PriorityQueue` when priority ordering is required, and `LinkedList` when its List/Deque capabilities are also useful.

## Core Queue Methods

Queue defines six important methods. Each operation has an exception-based version and a special-value version.

| Operation | Exception-based | Special-value method | Empty / unavailable behavior |
|-----------|-----------------|-----------------------|------------------------------|
| Insert | `add(e)` | `offer(e)` | If full, `add()` throws `IllegalStateException` and `offer()` returns `false` |
| Remove head | `remove()` | `poll()` | If empty, `remove()` throws `NoSuchElementException` and `poll()` returns `null` |
| Examine head | `element()` | `peek()` | If empty, `element()` throws `NoSuchElementException` and `peek()` returns `null` |

### Inherited from Collection

Queue also inherits general Collection methods; they are not Queue-specific:

```text
addAll()          remove(Object)       removeAll()
retainAll()       removeIf()           contains()
containsAll()     size()               isEmpty()
clear()           toArray()            iterator()
stream()          parallelStream()     spliterator()
```

> LinkedList as Queue,Deque all covered previous in List Folder...refer that for LinkedList detail

---

# PriorityQueue

## Overview — What is PriorityQueue?

`PriorityQueue<E>` is a class that extends `AbstractQueue<E>` and indirectly implements the `Queue<E>` interface.

It processes elements according to **priority**, rather than insertion order. By default, the smallest element according to natural ordering has the highest priority. A `Comparator` can customize this ordering.

## Why Do We Need PriorityQueue?

A normal FIFO Queue processes the earliest inserted item first. Some tasks need the smallest, largest, or otherwise highest-priority item first.

Examples: Top K element problems, priority-based scheduling, and Dijkstra's shortest-path algorithm.

## Main Characteristics

- Inherits the `Queue` contract through `AbstractQueue`. It has no `Deque` operations.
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

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `PriorityQueue()` | `new PriorityQueue<>()` | Default initial capacity and natural ordering |
| `PriorityQueue(int initialCapacity)` | `new PriorityQueue<>(20)` | Sets initial capacity; uses natural ordering |
| `PriorityQueue(Comparator<? super E> comparator)` | `new PriorityQueue<>(comparator)` | Uses the supplied Comparator |
| `PriorityQueue(int initialCapacity, Comparator<? super E> comparator)` | `new PriorityQueue<>(20, comparator)` | Sets capacity and ordering |
| `PriorityQueue(Collection<? extends E> c)` | `new PriorityQueue<>(items)` | Creates a queue from a collection |
| `PriorityQueue(PriorityQueue<? extends E> c)` | `new PriorityQueue<>(otherQueue)` | Creates a queue from another PriorityQueue |
| `PriorityQueue(SortedSet<? extends E> c)` | `new PriorityQueue<>(sortedSet)` | Creates a queue from a SortedSet |

## PriorityQueue-Specific Methods

`PriorityQueue` has only **one additional public method** 

### comparator()

Returns the Comparator used for ordering elements. Returns `null` if natural ordering is used.

```java
PriorityQueue<Integer> pq1 = new PriorityQueue<>();

PriorityQueue<Integer> pq2 =
        new PriorityQueue<>(Comparator.reverseOrder());

System.out.println(pq1.comparator()); // null
System.out.println(pq2.comparator()); // Comparator object
```

> **Note:** `comparator()` returns the ordering rule used by the PriorityQueue. It does not sort or modify the elements.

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
addFirst()             addLast()
     ↓                    ↓
    [10] ⇄ [20] ⇄ [30] ⇄ [40]
     ↑                    ↑
removeFirst()        removeLast()
```

## Main Characteristics

- Supports insertion, removal, and examination at both ends.
- Can be used as a Queue (FIFO) or Stack (LIFO).
- Does not provide index-based access.
- Null support depends on the implementation; `ArrayDeque` does not allow null while LinkedList can have nulls.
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

---

# ArrayDeque

## Overview — What is ArrayDeque?

`ArrayDeque<E>` is a resizable-circular-array implementation of `Deque`. It supports efficient insertion and removal at both ends and can be used as a Queue or Stack.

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

> **Internal working** — See [Circular_Array.md](Deque/ArrayDeque/Circular_Array.md) for the wrap-around diagram and dry run.

## ArrayDeque Constructors

| Constructor                             | Syntax | Purpose |
|-----------------------------------------|--------|---------|
| `ArrayDeque()`                          | `new ArrayDeque<>()` | Creates an empty deque with default capacity |
| `ArrayDeque(int initialCapacity)`       | `new ArrayDeque<>(20)` | Creates an empty deque with an initial capacity of at least 20 elements. |
| `ArrayDeque(Collection<? extends E> c)` | `new ArrayDeque<>(items)` | Creates a deque containing another collection's elements |

## ArrayDeque Specific Methods

- ArrayDeque has only one additional public method beyond the Deque interface - clone()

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

| Learning stage | Topics | Where to study |
|----------------|--------|----------------|
| **Before Multithreading** | Queue methods, LinkedList, PriorityQueue, heap, Comparator, Deque and ArrayDeque | [Core Queue methods](#core-queue-methods) and the examples above |
| **During Multithreading** | Producer-consumer, `put()`, `take()`, timed `offer()` / `poll()`, ArrayBlockingQueue and LinkedBlockingQueue | [A_BlockingQueue](Queue_Multithreading_Interfaces/A_BlockingQueue/About.md) |
| **After the basics** | ConcurrentLinkedQueue and ConcurrentLinkedDeque, immediate operations and safe access by multiple workers | [B_NonBlockingQueue](Queue_Multithreading_Interfaces/B_NonBlockingQueue/About.md) |
| **Last priority** | BlockingDeque, LinkedBlockingDeque, DelayQueue, PriorityBlockingQueue, SynchronousQueue, TransferQueue and LinkedTransferQueue | [Z_Last_Priority](Queue_Multithreading_Interfaces/Z_Last_Priority/About.md) |

> **Current focus** — Complete the core Queue and Deque examples first. Start **A** after `Thread`, `Runnable` and synchronization. Continue with **B**, then use **Z** when you need a specialized queue.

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
