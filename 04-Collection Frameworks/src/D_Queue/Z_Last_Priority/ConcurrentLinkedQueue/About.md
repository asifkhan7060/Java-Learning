# Java ConcurrentLinkedQueue

## What is ConcurrentLinkedQueue?

`ConcurrentLinkedQueue<E>` is an unbounded, thread-safe, non-blocking FIFO Queue. It is designed for multiple threads to access a shared Queue without using a blocking wait when the queue is empty or full.

## Why Do We Need It?

When several threads need to add and remove work concurrently, a normal LinkedList or ArrayDeque is not safe for unsynchronized shared access. ConcurrentLinkedQueue provides thread-safe queue operations.

## Main Characteristics

- Implements `Queue`.
- Uses a linked-node, non-blocking concurrent structure.
- Follows FIFO ordering.
- Does not allow null elements.
- `offer()`, `poll()`, and `peek()` do not wait for another thread.
- Iterators are weakly consistent; they can reflect some concurrent changes without throwing `ConcurrentModificationException`.
- It is unbounded; it does not provide back-pressure through a fixed capacity.

## Important Methods

`offer(e)`, `poll()`, `peek()`, `add(e)`, `remove(o)`, `contains(o)`, `size()` and iteration.

## Concurrent vs Blocking Queue

| ConcurrentLinkedQueue | BlockingQueue |
|-----------------------|---------------|
| Non-blocking operations | Provides waiting operations |
| Unbounded | May be bounded or unbounded |
| No `put()` / `take()` | Has `put()` / `take()` |
| Does not wait when empty | `take()` waits when empty |

## When to Use?

Use it when multiple threads need a shared non-blocking FIFO Queue and waiting/back-pressure is not required. Use BlockingQueue when producers or consumers should wait for space or data.
