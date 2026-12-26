# ArrayDeque Internal Working — Resizable Circular Array

## What is ArrayDeque?

`ArrayDeque` is a resizable-array implementation of `Deque`. Its backing array is treated as circular so that elements can be inserted and removed efficiently from both ends.

## Internal Representation

A simplified view uses an array and two positions:

- `head` points to the first element.
- `tail` identifies the next insertion position at the rear.

```text
Index       0    1    2    3    4    5
Slots      [  ] [  ] [10] [20] [30] [  ]
                      ↑              ↑
                     head           tail
```

The real implementation maintains its own internal indices and resizing logic. The diagram is a learning model, not a promise about private field names.

## Why Circular Array?

With a normal array, removing from the front and shifting every remaining element would take O(n). A circular arrangement lets the head move to the next position instead of shifting all elements.

## Wrap-Around Example

Assume a small circular array and that the head is near the final index:

```text
Index                 0    1    2    3    4     head   tail
Start                [  ] [  ] [30] [40] [50]     2      0
pollFirst() → 30     [  ] [  ] [  ] [40] [50]     3      0
offerLast(60)        [60] [  ] [  ] [40] [50]     3      1

Read from head, wrapping past index 4 → [40, 50, 60].
```

Conceptually, the next index can be calculated as:

```text
nextIndex = (currentIndex + 1) % capacity
```

The implementation may use optimized index arithmetic rather than this exact expression.

## Resizing

When the internal array becomes full, ArrayDeque allocates a larger array and copies the existing elements in logical deque order. This makes insertion at either end **amortized O(1)**: most operations are constant time, while occasional resizing costs O(n).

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
