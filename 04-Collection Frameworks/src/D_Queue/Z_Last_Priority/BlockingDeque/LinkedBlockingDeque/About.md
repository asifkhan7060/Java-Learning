# LinkedBlockingDeque — Blocking Double-Ended Queue

## What is BlockingDeque?

`BlockingDeque<E>` extends both `BlockingQueue<E>` and `Deque<E>`. It combines blocking producer-consumer operations with double-ended insertion and removal.

`LinkedBlockingDeque<E>` is a linked-node implementation of this interface.

## Why Do We Need LinkedBlockingDeque?

A normal BlockingQueue has a head-removal / tail-insertion model. A BlockingDeque is useful when threads must safely add or take work from either end and may need to wait when the deque is full or empty.

## Main Characteristics

- Supports operations at both ends.
- Provides blocking methods such as `putFirst`, `putLast`, `takeFirst`, and `takeLast`.
- Can be bounded by supplying a capacity; without one, its capacity is effectively very large.
- Allows FIFO and LIFO processing patterns.
- Does not allow null elements.
- Thread-safe; useful for work-stealing-style designs when the application requires both-end access.

## Constructors

| Constructor | Purpose |
|-------------|---------|
| `LinkedBlockingDeque()` | Creates an effectively unbounded deque |
| `LinkedBlockingDeque(int capacity)` | Creates a deque with the given capacity |
| `LinkedBlockingDeque(Collection<? extends E> c)` | Creates a deque containing a collection's elements |

## Important Operations

| Method | Behavior |
|--------|----------|
| `putFirst(e)` / `putLast(e)` | Waits for space, then inserts at the selected end |
| `takeFirst()` / `takeLast()` | Waits for an element, then removes from the selected end |
| `offerFirst(e)` / `offerLast(e)` | Immediate insertion attempt |
| `pollFirst()` / `pollLast()` | Immediate removal attempt |
| `peekFirst()` / `peekLast()` | Reads an end without removing |

## When to Use It?

Use LinkedBlockingDeque when multiple threads need a bounded or unbounded, thread-safe deque with blocking behavior at both ends. For ordinary single-threaded Queue/Stack tasks, use ArrayDeque instead.
