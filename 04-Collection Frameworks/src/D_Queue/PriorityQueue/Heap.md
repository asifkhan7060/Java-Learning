# PriorityQueue Internal Working — Binary Heap

## Important Note

`PriorityQueue` is backed by an array that represents a **complete binary heap**. It is not a fully sorted array.

- Default PriorityQueue → Min-Heap (natural ordering).
- `Comparator.reverseOrder()` → Max-Heap for naturally ordered values.
- The head always contains the element with the highest priority according to the selected ordering.

## Min-Heap Rule

In a min-heap, every parent is less than or equal to its children.

```text
             10
           /    \
         20      30
        /  \
       40  50

Array: [10, 20, 30, 40, 50]
```

The root is the smallest element. 

## Example — Insert Elements

Insert `40`, `20`, `10` and `30` into an empty min-heap.

### Step 1 — Insert 40

```text
40
```

The first element becomes the root.

### Step 2 — Insert 20

```text
  40                 20
 /       sift up    /
20      -------->  40
```

20 is smaller than its parent, so they are swapped.

### Step 3 — Insert 10

```text
    20                 10
   /  \               /  \
 40   10   ------>   40   20
```

10 moves upward until the min-heap rule is restored.

### Step 4 — Insert 30

The next open position is the left child of `40`. Since `30 < 40`, the new value moves up one level.

```text
        10                 10
       /  \               /  \
     40    20     →      30    20
    /                   /
   30                  40

Array after insertion → [10, 30, 20, 40]
```

## What Happens During `poll()`?

`poll()` removes `10` from the root. The last element, `40`, moves to the root. Compare it with **both** children and swap it with the smaller child, `20`. This downward movement is called **sift down**.

```text
Before poll()       Move 40 up        Sift 40 down

      10                 40                 20
     /  \               /  \               /  \
   30    20           30    20           30    40
  /
 40

[10, 30, 20, 40]    [40, 30, 20]       [20, 30, 40]
```
### Q. Why does 40 move to the root instead of 20 during `poll()`? or Why Does Printing Not Show Sorted Order?

Since 40 is the last element, it temporarily replaces 10 to maintain the **Complete Binary Tree** structure without leaving gaps. Then, **Sift Down** swaps 40 with the smaller child (20) to restore the Min-Heap property.

The new head is `20`. A different insertion order can produce a different valid heap.

This is the reason it's not compulsory that we get sorted result

## Max-Heap

Use reverse ordering to make the largest element the head:

```java
PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Comparator.reverseOrder());
```

For this queue, each parent has priority over its children according to the reversed comparator. Repeated `poll()` returns values from largest to smallest.

## Time Complexity

| Operation | Complexity | Reason |
|-----------|------------|--------|
| `peek()` | O(1) | Reads the root |
| `offer()` / `add()` | O(log n) | May move the new element up the heap |
| `poll()` / `remove()` | O(log n) | Moves the replacement element down |
| `contains()` | O(n) | May scan the array |
| `remove(Object)` | O(n) | Must locate the object first |

## Interview Points

- PriorityQueue is not a sorted list.
- Default PriorityQueue is a min-heap for natural ordering.
- Comparator changes the priority rule.
- Insertion and removal take O(log n); peek takes O(1).
- Use repeated `poll()` when priority order is required.
