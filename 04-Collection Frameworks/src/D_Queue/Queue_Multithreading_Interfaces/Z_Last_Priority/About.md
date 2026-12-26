# Java Specialized Blocking Queues

> **Scope** — Study these five implementations after [BlockingQueue](../A_BlockingQueue/About.md) and [non-blocking queues](../B_NonBlockingQueue/About.md). Start with the behavior you need, then open the matching Java example.
>
> The examples use `java.util.*` and `java.util.concurrent.*`. Snippets with waiting methods assume `main` declares `throws InterruptedException`.

## Why Do We Need Different Blocking Queues?

A basic FIFO buffer answers **which item arrived first?** Sometimes a worker needs an urgent item, a retry whose delay has expired, or a message handed directly to it.

### Quick Comparison

| Requirement | Implementation | Capacity | What can make a thread wait? |
|-------------|----------------|----------|------------------------------|
| [Work at either end](#blockingdeque-and-linkedblockingdeque) | **LinkedBlockingDeque** | Optional bound | Empty deque or full buffer |
| [Retry after a delay](#delayqueue) | **DelayQueue** | Unbounded | No item has expired |
| [Serve by priority](#priorityblockingqueue) | **PriorityBlockingQueue** | Unbounded | No item is available |
| [Hand over directly](#synchronousqueue) | **SynchronousQueue** | Zero | No matching producer or consumer |
| [Choose when to wait for receipt](#transferqueue-and-linkedtransferqueue) | **LinkedTransferQueue** | Unbounded | `transfer()` needs a receiver, `take()` needs an item |

All five are **thread-safe** and reject `null`. Unbounded queues can still run out of memory.

### Interface Hierarchy

```text
Queue → BlockingQueue
             ├── BlockingDeque → LinkedBlockingDeque
             ├── DelayQueue
             ├── PriorityBlockingQueue
             ├── SynchronousQueue
             └── TransferQueue → LinkedTransferQueue
```

`BlockingDeque` also extends `Deque`. Both `BlockingDeque` and `TransferQueue` are interfaces. The other five types shown below `BlockingQueue` are concrete classes.

## BlockingDeque and LinkedBlockingDeque

### Overview

`BlockingDeque<E>` combines the waiting methods of `BlockingQueue` with the two ends of `Deque`. Its linked-node implementation, `LinkedBlockingDeque`, is useful when a worker can return an urgent job to the front while new jobs join at the rear.

```java
BlockingDeque<Integer> jobs = new LinkedBlockingDeque<>(3);
jobs.putLast(10);
jobs.putLast(20);
jobs.putFirst(5);                    // [5, 10, 20]
System.out.println(jobs.takeFirst()); // 5
System.out.println(jobs.takeLast());  // 20
```

### LinkedBlockingDeque Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `LinkedBlockingDeque()` | `new LinkedBlockingDeque<>()` | Default limit of `Integer.MAX_VALUE` |
| `LinkedBlockingDeque(int capacity)` | `new LinkedBlockingDeque<>(3)` | Limit the number of waiting jobs |
| `LinkedBlockingDeque(Collection<? extends E> c)` | `new LinkedBlockingDeque<>(List.of(10, 20))` | Copy elements in iteration order |

### Important Methods

| Operation | Front | Rear |
|-----------|-------|------|
| Insert and wait for space | `putFirst(e)` | `putLast(e)` |
| Remove and wait for work | `takeFirst()` | `takeLast()` |
| Try to insert immediately | `offerFirst(e)` | `offerLast(e)` |
| Try to remove immediately | `pollFirst()` | `pollLast()` |
| Examine without removing | `peekFirst()` | `peekLast()` |

Use `putLast()` with `takeFirst()` for FIFO, or `putFirst()` with `takeFirst()` for LIFO. In a work-stealing design, one worker can take from the front and another can take from the rear.

**Practice** — [LinkedBlockingDeque/Implementation.java](BlockingDeque/LinkedBlockingDeque/Implementation.java)

## DelayQueue

### Overview

`DelayQueue<E extends Delayed>` holds tasks until they are due. The earliest deadline comes first. Use it for delayed retries, expiry records or session timeouts.

### DelayQueue Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `DelayQueue()` | `new DelayQueue<>()` | Empty queue of delayed items |
| `DelayQueue(Collection<? extends E> c)` | `new DelayQueue<>(tasks)` | Load tasks with existing deadlines |

### How Does a Task Become Available?

The element implements `Delayed`. Its `getDelay(TimeUnit unit)` returns the remaining time. Its `compareTo(Delayed other)` must order elements consistently with those delays.

Suppose the same two tasks start at time zero. The first is due at 700 ms and the second at 1,400 ms.

| Time | `size()` before polling | `peek()` | `poll()` |
|------|-------------------------|----------|----------|
| 0 ms | 2 | Short task | `null` |
| 700 ms | 2 | Short task | Short task |
| 900 ms | 1 | Long task | `null` |
| 1,400 ms | 1 | Long task | Long task |

> **Key Point** — `peek()` can show a future task while `poll()` returns `null`. Calling `take()` waits for the earliest task to become due.

A consumer still has to process the item. If you want Java to run a job on a schedule, consider `ScheduledExecutorService`.

**Practice** — [DelayQueue/Implementation.java](DelayQueue/Implementation.java) includes the `DelayedTask` class and both required methods.

## PriorityBlockingQueue

### Overview

`PriorityBlockingQueue<E>` is a thread-safe priority queue backed by a **binary heap**. It uses the same ordering rules as [PriorityQueue](../../PriorityQueue/Heap.md) and adds waiting retrieval.

- Natural ordering places the least element at the head.
- A `Comparator` can reverse the order or use a field such as urgency.
- `take()` waits when empty. `put()` does not wait for a free slot because the queue has no fixed bound.
- Equal priorities have no guaranteed FIFO order. Include a sequence number in the comparison if ties must follow arrival order.

### PriorityBlockingQueue Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `PriorityBlockingQueue()` | `new PriorityBlockingQueue<>()` | Natural ordering, initial capacity 11 |
| `PriorityBlockingQueue(int initialCapacity)` | `new PriorityBlockingQueue<>(20)` | Reserve initial storage |
| `PriorityBlockingQueue(int initialCapacity, Comparator<? super E> comparator)` | `new PriorityBlockingQueue<>(11, Comparator.reverseOrder())` | Custom priority order |
| `PriorityBlockingQueue(Collection<? extends E> c)` | `new PriorityBlockingQueue<>(items)` | Build from a collection |

### Example

```java
BlockingQueue<Integer> queue = new PriorityBlockingQueue<>();
queue.put(40);
queue.put(10);
queue.put(30);

System.out.println(queue.peek()); // 10
System.out.println(queue.take()); // 10
System.out.println(queue.take()); // 30
```

Initial capacity controls starting storage. It does not cap the number of tasks. Repeated removal gives priority order. Iteration has no such guarantee.

**Practice** — [PriorityBlockingQueue/Implementation.java](PriorityBlockingQueue/Implementation.java) compares natural and reverse ordering.

## SynchronousQueue

### Overview

`SynchronousQueue<E>` provides a **direct handoff** between two threads. It has **zero storage capacity**. Each successful insertion pairs with a removal.

### SynchronousQueue Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `SynchronousQueue()` | `new SynchronousQueue<>()` | Default access policy |
| `SynchronousQueue(boolean fair)` | `new SynchronousQueue<>(true)` | Serve waiting threads in FIFO order |

### How Does the Handoff Work?

| Producer | Consumer | Result |
|----------|----------|--------|
| `offer("Message")` | No one waiting | Returns `false`, nothing is saved |
| `put("Message")` | No one waiting yet | Producer waits |
| Still in `put()` | Calls `take()` | Consumer receives `Message` and the producer can resume |

A consumer that calls `take()` first waits for a producer. The queue reports `size() == 0` even when a producer is waiting to hand over an item.

**Practice** — [SynchronousQueue/Implementation.java](SynchronousQueue/Implementation.java) demonstrates both the failed immediate offer and a successful handoff.

## TransferQueue and LinkedTransferQueue

### Overview

`TransferQueue<E>` extends `BlockingQueue<E>`. Its implementation, `LinkedTransferQueue`, supports **ordinary FIFO buffering** and **waiting for receipt** in the same queue.

For example, log messages can wait in the queue. For an urgent message, the sender may need to know that a worker has received it before continuing.

### LinkedTransferQueue Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `LinkedTransferQueue()` | `new LinkedTransferQueue<>()` | Empty, unbounded linked queue |
| `LinkedTransferQueue(Collection<? extends E> c)` | `new LinkedTransferQueue<>(List.of("A", "B"))` | Copy items in iteration order |

### TransferQueue-Specific Methods

| Method | Purpose |
|--------|---------|
| `transfer(e)` | Wait until a consumer receives the element |
| `tryTransfer(e)` | Hand over immediately if a consumer is waiting. Otherwise return `false` without queuing the item |
| `tryTransfer(e, time, unit)` | Wait up to a limit for a receiver. On timeout, return `false` and leave no item behind |
| `hasWaitingConsumer()` | Check whether a consumer is currently waiting |
| `getWaitingConsumerCount()` | Estimate the number of waiting consumers |

> **Receipt vs completion** — When `transfer()` returns normally, a consumer has received the item. Processing may still be in progress. Use a separate completion signal if the producer needs the result.

**Practice** — [LinkedTransferQueue/Implementation.java](TransferQueue/LinkedTransferQueue/Implementation.java) compares buffered insertion, immediate transfer and waiting for a receiver.

## SynchronousQueue vs LinkedTransferQueue

Assume there is **no consumer waiting** when each operation starts.

| Operation | **SynchronousQueue** | **LinkedTransferQueue** |
|-----------|----------------------|-------------------------|
| `offer(e)` | Returns `false` | Stores the element |
| `put(e)` | Waits for a matching consumer | Stores the element |
| `transfer(e)` | Method unavailable | Waits for receipt |
| `tryTransfer(e)` | Method unavailable | Returns `false` without storing |

## Quick Revision

| Ask yourself | Choose |
|--------------|--------|
| Do workers need to wait at either end? | **LinkedBlockingDeque** |
| Must a task wait until a specific time? | **DelayQueue** |
| Which available item has the highest priority? | **PriorityBlockingQueue** |
| Must every item go directly to a receiver? | **SynchronousQueue** |
| Can some items be buffered while others require receipt? | **LinkedTransferQueue** |

For an ordinary FIFO producer-consumer buffer, start with [ArrayBlockingQueue or LinkedBlockingQueue](../A_BlockingQueue/About.md).
