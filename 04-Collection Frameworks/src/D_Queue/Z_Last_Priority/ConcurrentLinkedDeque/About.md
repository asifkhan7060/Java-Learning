# Java ConcurrentLinkedDeque

## What is ConcurrentLinkedDeque?

`ConcurrentLinkedDeque<E>` is an unbounded, thread-safe, non-blocking implementation of `Deque`. Multiple threads can safely insert and remove elements at either end.

## Why Do We Need It?

A normal ArrayDeque or LinkedList is not safe for concurrent modification by multiple threads without external synchronization. ConcurrentLinkedDeque provides concurrent operations while retaining double-ended behavior.

## Main Characteristics

- Implements `Deque`.
- Supports insertion and removal at both ends.
- Uses a concurrent linked-node structure.
- Does not allow null elements.
- Non-blocking: methods do not wait for an element or free capacity.
- Iterators are weakly consistent.
- Unbounded; no fixed capacity or built-in producer back-pressure.

## Important Operations

`addFirst()`, `addLast()`, `offerFirst()`, `offerLast()`, `pollFirst()`, `pollLast()`, `peekFirst()`, `peekLast()`, `push()`, and `pop()`.

## ConcurrentLinkedDeque vs LinkedBlockingDeque

| ConcurrentLinkedDeque | LinkedBlockingDeque |
|-----------------------|---------------------|
| Non-blocking | Blocking operations available |
| Unbounded | Can be bounded |
| No `putFirst()` / `takeFirst()` | Supports blocking end operations |
| No waiting for data or capacity | Can wait when empty or full |

## When to Use?

Use it when multiple threads require safe, non-blocking operations at both ends. Use LinkedBlockingDeque when blocking or capacity control is needed.
