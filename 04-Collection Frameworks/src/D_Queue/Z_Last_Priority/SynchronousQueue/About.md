# Java SynchronousQueue

## What is SynchronousQueue?

`SynchronousQueue<E>` is a blocking queue with **zero capacity**. It does not store elements for later retrieval. Each insertion must rendezvous with a corresponding removal.

## Why Do We Need It?

It is useful when a producer should hand an item directly to a waiting consumer rather than placing it in a buffer.

## Main Characteristics

- Implements `BlockingQueue`.
- Has no internal element capacity; at most one handoff is matched at a time.
- `put(e)` waits until a consumer receives the element.
- `take()` waits until a producer supplies an element.
- Immediate `offer(e)` succeeds only when a consumer is ready to receive.
- Does not allow null.
- Supports optional fairness ordering for waiting threads.

## Constructors

| Constructor | Purpose |
|-------------|---------|
| `SynchronousQueue()` | Creates a non-fair handoff queue |
| `SynchronousQueue(boolean fair)` | Enables fair ordering when `true` |

## When to Use?

Use it for direct thread-to-thread handoff where buffering is not wanted. It is not suitable when producers must enqueue work for consumers to process later.
