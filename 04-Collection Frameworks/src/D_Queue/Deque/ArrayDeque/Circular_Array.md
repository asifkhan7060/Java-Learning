# ArrayDeque Internal Working — Resizable Circular Array

## What is ArrayDeque?

`ArrayDeque` is a resizable-array implementation of `Deque`. Its backing array is treated as circular so that elements can be inserted and removed efficiently from both ends.

## Internal Representation

A simplified view uses an array and two positions:

- `head` points to the first element.
- `tail` identifies the next insertion position at the rear.

```text
Index    0    1    2    3    4    5
        [ ]  [ ]  [10] [20] [30] [ ]
                    ↑              ↑
                   head           tail
```

The real implementation maintains its own internal indices and resizing logic. The diagram is a learning model, not a promise about private field names.

## Why Circular Array?

With a normal array, removing from the front and shifting every remaining element would take O(n). A circular arrangement lets the head move to the next position instead of shifting all elements.

## Wrap-Around Example

Use the same six slots. `tail` marks the **next free position** for a rear insertion. The dash represents an unused slot.

| Operation | 0 | 1 | 2 | 3 | 4 | 5 | `head` | `tail` |
|-----------|---|---|---|---|---|---|--------|--------|
| Start | — | — | 10 | 20 | 30 | — | 2 | 5 |
| `pollFirst()` returns 10 | — | — | — | 20 | 30 | — | 3 | 5 |
| `offerLast(40)` | — | — | — | 20 | 30 | 40 | 3 | 0 |
| `offerLast(50)` | 50 | — | — | 20 | 30 | 40 | 3 | 1 |

The **logical order** is `[20, 30, 40, 50]`. Read from index 3, continue to 4 and 5, then wrap to index 0. No existing item shifts during these operations.

Conceptually, the next index can be calculated as:

```text
nextIndex = (currentIndex + 1) % capacity
```

The implementation may use optimized index arithmetic rather than this exact expression.

## Resizing

When the internal array becomes full, ArrayDeque allocates a larger array and preserves the logical order of the elements. This makes insertion at either end **amortized O(1)**: most operations are constant time, while occasional resizing costs O(n).

## Supported Operations

| Operation | Typical complexity |
|-----------|--------------------|
| `addFirst()` / `offerFirst()` | Amortized O(1) |
| `addLast()` / `offerLast()` | Amortized O(1) |
| `removeFirst()` / `pollFirst()` | Amortized O(1) |
| `removeLast()` / `pollLast()` | Amortized O(1) |
| `peekFirst()` / `peekLast()` | O(1) |
| `contains()` | O(n) |

## Why No Index-Based Access?

Deque focuses on operations at the two ends. It does not provide `get(index)` like List. If frequent random access is required, use a List implementation instead.

## Advantages

- Efficient at both ends.
- Reuses array slots using circular movement.
- Usually less per-element memory overhead than a linked-node structure.
- Suitable for Queue, Stack, and sliding-window DSA problems.

## Interview Points

- ArrayDeque is backed by a resizable circular array.
- It does not allow null elements.
- It is not thread-safe.
- End operations are amortized O(1).
- It is commonly preferred over the legacy Stack class for stack operations.
