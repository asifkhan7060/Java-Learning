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

The root is the smallest element. The left and right subtrees do not need to be fully sorted relative to each other.

## Example — Insert Elements

Insert `40`, `20`, and `10` into an empty min-heap.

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

## What Happens During `poll()`?

`poll()` removes the root (the smallest element). The last element is moved to the root and then moved downward until the heap rule is restored.

Continue from `[10, 40, 20]`. Insert `30` at index 3. It moves above `40`, giving `[10, 30, 20, 40]`.

```text
Before poll()        Move 40 to root       Sift down
      10                    40                 20
     /  \                  /  \               /  \
   30    20              30    20           30    40
  /
40
```

`poll()` returns `10`. Compare `40` with its two children. Swap with the smaller child, `20`. The remaining heap is `[20, 30, 40]`. Other insertion orders can produce other valid heaps.

## Why Does Printing Not Show Sorted Order?

The array only guarantees that each parent has priority over its children. It does not guarantee that every element is in globally sorted order.

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();
pq.add(40);
pq.add(10);
pq.add(30);

System.out.println(pq); // Heap layout; do not assume sorted output

while (!pq.isEmpty()) {
    System.out.println(pq.poll()); // 10, 30, 40
}
```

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
