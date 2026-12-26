# Java DelayQueue

## What is DelayQueue?

`DelayQueue<E>` is an unbounded blocking queue that stores elements implementing `Delayed`. An element can be removed only after its delay has expired.

## Why Do We Need DelayQueue?

Some tasks must not become available immediately. Examples include delayed retries, temporary session expiration, and scheduled expiration records.

## Main Characteristics

- Implements `BlockingQueue`.
- Elements must implement `Delayed`.
- The head is the element whose delay expires first.
- `take()` waits until an element's delay has expired.
- `poll()` returns an expired element if available; otherwise it returns `null`.
- It is unbounded and does not accept null elements.
- Not a general-purpose FIFO Queue; availability depends on delay.

## Required Delayed Methods

A custom element implements:

- `getDelay(TimeUnit unit)` — returns the remaining delay in the requested unit.
- `compareTo(Delayed other)` — determines ordering, normally by expiration time.

## Constructor

```java
DelayQueue<E> queue = new DelayQueue<>();
```

## When to Use?

Use it when consumers should receive an item only after its delay expires. For general scheduling of tasks, also compare this with `ScheduledExecutorService` before choosing.
