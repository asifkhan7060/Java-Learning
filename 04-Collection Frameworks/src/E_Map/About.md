# Java Map Interface — Complete Guide

> **Scope** — This document covers **Map Basics**, **HashMap**, **LinkedHashMap** and **TreeMap**. We will also Learn **SequencedMap**, **SortedMap** and **NavigableMap** alongside the classes that use them. 
> 
> The [learning roadmap](#learning-roadmap) separates multithreading and last-priority topics.

## What is Map?

In Java, **`Map<K, V>` is an interface that stores data in the form of key-value pairs, where each key is unique and maps to a single value.** It provides common operations to add, retrieve, update and remove mappings.

- `K` → Type of Key
- `V` → Type of Value
- Duplicate keys are not allowed, but duplicate values are allowed.

```java
// Code Example that how key & value represented

Map<Integer, String> students = new HashMap<>();
students.put(101, "Aman");
students.put(102, "Rahul");
students.put(103, "Aman");

System.out.println(students.get(102)); // Rahul
```

- `Integer` is the key type and `String` is the value type.
- The diamond operator `<>` lets Java infer the type arguments on the right.
- `Map` belongs to the Collections Framework and has its own hierarchy. It does **not** extend `Collection` or `Iterable`.

### Map Declaration

```java
public interface Map<K, V>
```

### Why Do We Need Map?

Sometimes, we need to store data in such a way that one value can be used to retrieve another related value.

For example, storing student names against their roll numbers.

```text
Key (Roll No.)      Value (Name)
     101       →       Asif
     102       →       Aarav
     103       →       Priya
```

Using a `Map`, we can directly retrieve a student's name using their roll number.

```java
students.get(102); // Aarav
```

## Map Hierarchy

```text
Map (interface)
├── AbstractMap (abstract class)
│   ├── HashMap (class)
│   │   └── LinkedHashMap (class)
│   ├── EnumMap (class)
│   ├── IdentityHashMap (class)
│   ├── WeakHashMap (class)
│   ├── TreeMap (class)
│   ├── ConcurrentHashMap (class)
│   └── ConcurrentSkipListMap (class)
│
├── Hashtable (class) — extends Dictionary
│   └── Properties (class)
│
├── SequencedMap (interface) — Java 21+
│   ├── LinkedHashMap (class)
│   └── SortedMap (interface)
│       └── NavigableMap (interface)
│           └── TreeMap (class)
│
└── ConcurrentMap (interface)
    ├── ConcurrentHashMap (class)
    └── ConcurrentNavigableMap (interface)
        └── ConcurrentSkipListMap (class)


ConcurrentNavigableMap — extends ConcurrentMap & NavigableMap
```

> **Note:** Some classes appear twice in the hierarchy because they extend a class and implement an interface simultaneously.

## Map Implementations — Quick Comparison

| Feature                   | **HashMap** |        **LinkedHashMap**        | **TreeMap** |
|---------------------------|:-----------:|:-------------------------------:|:-----------:|
| Internal structure        | Hash table | Hash table + doubly linked list | Red-black tree |
| Ordering                  | Unspecified |         Insertion Order         | Sorted by key |
| Duplicate keys            | ❌ |                ❌                | ❌ |
| Duplicate values          | ✅ |                ✅                | ✅ |
| `null` key                | One |               One               | ❌ with natural ordering |
| `null` values             | ✅ |                ✅                | ✅ |
| `get()` / `containsKey()` | O(1) average |          O(1) average           | O(log n) |
| `put()` / `remove()`      | O(1) average* |          O(1) average*          | O(log n) |
| Thread-safe               | ❌ |                ❌                | ❌ |

### Simple Memory Rule

- **HashMap** — Fast retrieval by key.
- **LinkedHashMap** — Maintains insertion order or access order.
- **TreeMap** — Maintains sorted order of keys.

# Core Map Methods

### Easy Memory Trick to Remember — PGUR5C

> **PGUR5C** → **Put → Get → Update → Remove → Check → Count → Clear → Convert → Compare**

| **Category** | **Methods** | **Purpose** |
|--------------|-------------|-------------|
| **P — Put** | `put()`, `putAll()`, `putIfAbsent()` | Insert mappings |
| **G — Get** | `get()`, `getOrDefault()` | Retrieve values |
| **U — Update** | `replace()`, `replaceAll()` | Replace existing values |
| | `compute()`, `computeIfAbsent()`, `computeIfPresent()` | Calculate values |
| | `merge()` | Insert or combine values |
| **R — Remove** | `remove(key)`, `remove(key, value)` | Remove mappings |
| **C — Check** | `containsKey()`, `containsValue()` | Check existence |
| **C — Count** | `size()`, `isEmpty()` | Check size or emptiness |
| **C — Clear** | `clear()` | Remove all mappings |
| **C — Convert** | `keySet()`, `values()`, `entrySet()` | Obtain collection views |
| **C — Compare** | `equals()`, `hashCode()` | Equality and hashing |

> **Note:** Convert is used as memory trick purpose...in real it doesn't convert any... it is just used to get a view

### Connection with AR5C

```text
Collection → A     R  C C C C C
Map        → P G U R  C C C C C
```

Simply replace **A (Add)** of Collection with **PGU (Put, Get, Update)** and retain the remaining **R5C**.

---

## Traversal Method

```java
forEach(BiConsumer)
```

Performs an action on each key-value pair.

## Map.Entry Methods

`Map.Entry<K, V>` is a nested interface that represents a single key-value pair.

### Instance Methods

| Method | Purpose |
|---|---|
| `getKey()` | Get the key of an entry |
| `getValue()` | Get the value of an entry |
| `setValue(V value)` | Update the value of an entry if supported |

### Static Methods

| Method | Purpose |
|---|---|
| `Map.Entry.comparingByKey()` | Compare entries by keys in natural order |
| `Map.Entry.comparingByKey(Comparator)` | Compare entries by keys in custom order |
| `Map.Entry.comparingByValue()` | Compare entries by values in natural order |
| `Map.Entry.comparingByValue(Comparator)` | Compare entries by values in custom order |
| `Map.Entry.copyOf(entry)` | Create an unmodifiable copy of a single entry |

---

## Static Factory Methods

| **Method** | **Purpose** |
|------------|-------------|
| `Map.of()` | Creates an unmodifiable Map with up to 10 pairs |
| `Map.entry()` | Creates a single unmodifiable entry |
| `Map.ofEntries()` | Creates an unmodifiable Map from multiple entries |
| `Map.copyOf()` | Creates an unmodifiable copy of another Map |

> **Note:** These factory methods do not allow `null` keys or values. `Map.of()` and `Map.ofEntries()` reject duplicate keys.

---

## SequencedMap — Java 21+

`SequencedMap` is an interface that extends `Map` and maintains a **defined order of key-value pairs** during traversal.

- LinkedHashMap & TreeMap are only implements SequencedMap
- `LinkedHashMap` → Insertion order or access order.
- `TreeMap` → Sorted order of keys.

| Method | Purpose |
|--------|---------|
| `firstEntry()` / `lastEntry()` | Get the first or last entry |
| `pollFirstEntry()` / `pollLastEntry()` | Remove and return the first or last entry |
| `putFirst(k, v)` / `putLast(k, v)` | Insert or move an entry to the beginning or end |
| `reversed()` | Return a reversed view of the Map |
| `sequencedKeySet()` | Get all keys in order |
| `sequencedValues()` | Get all values in order |
| `sequencedEntrySet()` | Get all key-value pairs in order |

> **Note:** `firstEntry()`, `lastEntry()`, `pollFirstEntry()` and `pollLastEntry()` return `null` if the Map is empty. `putFirst()` and `putLast()` work only when supported by the implementation.
>
> `TreeMap` does not support `putFirst()` and `putLast()` because its ordering is determined by keys.

---

## HashMap

### Overview

`HashMap<K, V>` is a **hash table-based implementation of the `Map` interface** that stores data in the form of key-value pairs, where keys are unique and values can be duplicated.

It extends `AbstractMap` and uses **hashing** to store and retrieve entries efficiently, providing **O(1) average time complexity** for insertion, retrieval and removal operations.

### Main Characteristics

- Uses a Hash Table internally.
- Stores unique keys and allows duplicate values.
- Allows one `null` key and multiple `null` values.
- Does not guarantee insertion order.
- Fast insertion, retrieval and deletion — **O(1) on average**.
- Automatically resizes when required.
- Not synchronized (not thread-safe).

### HashMap Constructors

| Constructor | Syntax                     | Purpose |
|-------------|----------------------------|---------|
| `HashMap()` | `new HashMap<>()`          | Empty map with default settings |
| `HashMap(int initialCapacity)` | `new HashMap<>(16)`        | Request an initial bucket capacity |
| `HashMap(int initialCapacity, float loadFactor)` | `new HashMap<>(16, 0.75f)` | Specify capacity and resize ratio |
| `HashMap(Map m)` | `new HashMap<>(other)`     | Shallow copy of mappings |

### Capacity vs Size vs Threshold

| Concept | Meaning | Example |
|---------|---------|---------|
| Capacity | Number of bucket slots | 16 |
| Size | Actual key-value mappings | 3 |
| Load factor | Ratio used to decide when to grow | 0.75 |
| Threshold | Usual resize boundary | 16 × 0.75 = 12 |

### Internal Working

Refer [Hash-Table.md](../C_Set/Hash-Table.md)

### HashMap-Specific Methods

`clone()` returns a **shallow copy**. The two maps have separate structures and share the key and value objects. A `Map` reference does not declare `clone()`. The copy constructor avoids a cast.

---

## LinkedHashMap

`LinkedHashMap<K, V>` is a **hash table and doubly linked list-based implementation of the `Map` interface** that stores data in the form of key-value pairs while maintaining **insertion order** by default.

It extends `HashMap` and implements `SequencedMap` (Java 21+). It uses **hashing** for fast retrieval and a **doubly linked list** to maintain the order of entries.

### Main Characteristics

- Uses a Hash Table and Doubly Linked List internally.
- Stores unique keys and allows duplicate values.
- Allows one `null` key and multiple `null` values.
- Maintains insertion order by default.
- Fast insertion, retrieval and deletion — **O(1) on average**.
- Automatically resizes when required.
- Requires extra memory to maintain order.
- Not synchronized (not thread-safe).

### LinkedHashMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `LinkedHashMap()` | `new LinkedHashMap<>()` | Default insertion order |
| `LinkedHashMap(int capacity)` | `new LinkedHashMap<>(32)` | Choose initial capacity |
| `LinkedHashMap(int capacity, float factor)` | `new LinkedHashMap<>(32, 0.75f)` | Set capacity and load factor |
| `LinkedHashMap(int capacity, float factor, boolean accessOrder)` | `new LinkedHashMap<>(16, 0.75f, true)` | Enable access order |
| `LinkedHashMap(Map m)` | `new LinkedHashMap<>(other)` | Copy in the source's iteration order |

### Insertion Order vs Access Order

Suppose you insert three keys `10`, `20`, `30` into a `LinkedHashMap`.

- **Insertion Order (`false`)** — Entries remain in the order you inserted them, even after accessing them.
- **Access Order (`true`)** — Whenever you access an entry using `get()`, it moves to the end.

| Operation | Insertion Order | Access Order |
|---|---|---|
| Insert `10, 20, 30` | `[10, 20, 30]` | `[10, 20, 30]` |
| `get(10)` | `[10, 20, 30]` | `[20, 30, 10]` |
| `get(20)` | `[10, 20, 30]` | `[30, 10, 20]` |

### LRU Cache (Least Recently Used)

Suppose you want to store **only 3 entries** and automatically remove the least recently used entry whenever a fourth entry is added.

| Operation | Order of Keys |
|---|---|
| Insert `10, 20, 30` | `[10, 20, 30]` |
| `get(10)` | `[20, 30, 10]` |
| Insert `40` | `[30, 10, 40]` |

Here, `20` is automatically removed because it was the least recently used entry.

**How to achieve this?**

- Enable Access Order (`true`) to move recently accessed entries to the end.
- Override `removeEldestEntry()` to return `size() > 3`, removing the first entry whenever the size exceeds 3.

Together, these implement an **LRU Cache**.

```java
Map<Integer, String> map = new LinkedHashMap<>(16, 0.75f, true) {

    @Override
    protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
        return size() > 3; // Maximum 3 entries
    }
};

map.put(10, "A");
map.put(20, "B");
map.put(30, "C");

System.out.println(map); // {10=A, 20=B, 30=C}

map.get(10); // Moves 10 to the end

System.out.println(map); // {20=B, 30=C, 10=A}

map.put(40, "D"); // Automatically removes 20

System.out.println(map); // {30=C, 10=A, 40=D}
```

- `true` → Enables Access Order.
- `size() > 3` → Removes the eldest entry when the size exceeds 3.
- `20` is removed because it is the **least recently used entry**.

---

## SortedMap

### Overview

`SortedMap<K, V>` is an interface that extends `SequencedMap` (Java 21+) and maintains its entries in **sorted order of keys**.

Keys are sorted using either:

- **Natural Ordering** — Default ordering using `Comparable`.
- **Custom Ordering** — User-defined ordering using `Comparator`.

### Main Characteristics

- Maintains sorted order of keys.
- Allows unique keys and duplicate values.
- Supports natural and custom ordering.
- Provides methods to retrieve the first and last keys.
- Supports range-based operations.
- Common implementation — `TreeMap`.

### SortedMap-Specific Methods

Assume the Map contains keys `[10, 20, 30, 40, 50]` in ascending order.

| Method | Purpose | Example | Result |
|--------|---------|---------|--------|
| `firstKey()` | Get the first key | `firstKey()` | `10` |
| `lastKey()` | Get the last key | `lastKey()` | `50` |
| `headMap(k)` | Get entries before the given key | `headMap(30)` | `[10, 20]` |
| `tailMap(k)` | Get entries from the given key onwards | `tailMap(30)` | `[30, 40, 50]` |
| `subMap(from, to)` | Get entries within a range | `subMap(20, 40)` | `[20, 30]` |
| `comparator()` | Get the Comparator used for sorting | `comparator()` | `null` (Natural Order) |

---

## NavigableMap

### Overview

`NavigableMap<K, V>` is an interface that extends `SortedMap` and provides additional methods to find the **nearest smaller or greater keys**, retrieve entries in reverse order and customize ranges.

### Main Characteristics

- Inherits all methods of `SortedMap`.
- Maintains sorted order of keys.
- Supports nearest-key searching.
- Supports ascending and descending traversal.
- Allows including or excluding range boundaries.
- Common implementation — `TreeMap`.

### NavigableMap-Specific Methods

| Method | Purpose | Typical Complexity (TreeMap) |
|--------|---------|------------------------------|
| `lowerKey(k)` | Greatest key `< k` | O(log n) |
| `floorKey(k)` | Greatest key `<= k` | O(log n) |
| `ceilingKey(k)` | Smallest key `>= k` | O(log n) |
| `higherKey(k)` | Smallest key `> k` | O(log n) |
| `lowerEntry(k)` | Entry with greatest key `< k` | O(log n) |
| `floorEntry(k)` | Entry with greatest key `<= k` | O(log n) |
| `ceilingEntry(k)` | Entry with smallest key `>= k` | O(log n) |
| `higherEntry(k)` | Entry with smallest key `> k` | O(log n) |
| `firstEntry()` | Return first entry | O(log n) |
| `lastEntry()` | Return last entry | O(log n) |
| `pollFirstEntry()` | Remove and return first entry | O(log n) |
| `pollLastEntry()` | Remove and return last entry | O(log n) |
| `descendingMap()` | Reverse-order Map view | O(1) view |
| `navigableKeySet()` | Sorted NavigableSet view of keys | O(1) view |
| `descendingKeySet()` | Reverse-order NavigableSet view of keys | O(1) view |
| `subMap(...)` | Range with boundary control | O(1) view |
| `headMap(...)` | Head range with boundary control | O(1) view |
| `tailMap(...)` | Tail range with boundary control | O(1) view |

### NavigableMap Visual Memory

```text
Keys   → 10 ── 20 ── 30 ── 40 ── 50 ── 60 ── 70
Values → A     B     C     D     E     F     G


Search around 40

lowerKey(40)     → 30        (<)
floorKey(40)     → 40        (<=)
ceilingKey(40)   → 40        (>=)
higherKey(40)    → 50        (>)


lowerEntry(40)   → 30=C      (<)
floorEntry(40)   → 40=D      (<=)
ceilingEntry(40) → 40=D      (>=)
higherEntry(40)  → 50=E      (>)


Views (Only keys shown)

headMap(40, true)          → [10,20,30,40]
tailMap(40, false)         → [50,60,70]
subMap(20, true, 60, false) → [20,30,40,50]


Others

firstEntry()      → 10=A
lastEntry()       → 70=G

pollFirstEntry()  → Remove and return 10=A
pollLastEntry()   → Remove and return 70=G

descendingMap()   → {70=G,60=F,50=E,40=D,30=C,20=B,10=A}

navigableKeySet() → [10,20,30,40,50,60,70]

descendingKeySet() → [70,60,50,40,30,20,10]
```

---

## TreeMap

### Overview

`TreeMap<K, V>` is a **Red-Black Tree-based implementation** of the `NavigableMap` interface that stores key-value pairs in sorted order of keys.

It extends `AbstractMap` and uses a **Self-Balancing Binary Search Tree** to maintain sorted order, providing **O(log n) time complexity** for insertion, retrieval and removal operations.

### Main Characteristics

- Uses a Red-Black Tree internally.
- Maintains sorted order of keys.
- Stores unique keys and allows duplicate values.
- Supports natural and custom ordering.
- Does not allow `null` keys by default.
- Allows multiple `null` values.
- Supports range-based and nearest-key operations.
- Insertion, retrieval and deletion — **O(log n)**.
- Automatically balances the tree when required.
- Not synchronized (not thread-safe).

> **Note:** A custom Comparator that supports `null` can allow a `null` key.

### TreeMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `TreeMap()` | `new TreeMap<>()` | Creates an empty Map with natural key ordering |
| `TreeMap(Comparator c)` | `new TreeMap<>(Comparator.reverseOrder())` | Creates a Map with custom key ordering |
| `TreeMap(Map m)` | `new TreeMap<>(other)` | Copies another Map using natural key ordering |
| `TreeMap(SortedMap m)` | `new TreeMap<>(sorted)` | Copies another SortedMap with the same ordering |

### TreeMap-Specific Methods

`TreeMap` provides all the commonly used methods of `Map`, `SequencedMap`, `SortedMap` and `NavigableMap`.

| Method | Purpose |
|--------|---------|
| `clone()` | Creates a shallow copy of the TreeMap |

> **Note:** `TreeMap` does not support `putFirst()` and `putLast()` because the position of entries is determined by key sorting.

### Internal Working — Red-Black Tree

> **Note:** Red-Black Tree rules, rotations and recoloring are already covered in `TreeSet`. Refer to that section for detailed internal working.

### Important Difference on an Empty TreeMap

| Method | Result |
|--------|--------|
| `firstKey()` / `lastKey()` | `NoSuchElementException` |
| `firstEntry()` / `lastEntry()` | `null` |
| `pollFirstEntry()` / `pollLastEntry()` | `null` |

---

### Common DSA Applications

| Problem | What to Store | Useful Method |
|---------|---------------|---------------|
| Frequency Counting | Element → Frequency | `getOrDefault()` |
| Two Sum | Number → Index | `containsKey()` |
| First Non-Repeating Character | Character → Frequency | `get()` |
| Group Words by Length | Length → List of Words | `computeIfAbsent()` |
| Finding Nearest Grade Cutoff | Minimum Marks → Grade | `floorEntry()` |

**Practice** — [HashMap/Implementation.java](HashMap/Implementation.java)

## Learning Roadmap

| When | What to study | Start here |
|------|---------------|------------|
| **Now** | Core methods, HashMap and simple DSA questions | [Map basics](Implementation.java) |
| **Next** | SequencedMap, LinkedHashMap, SortedMap, NavigableMap and TreeMap | [Ordered maps](LinkedHashMap/Implementation.java) |
| **During multithreading** | ConcurrentMap, ConcurrentHashMap and atomic updates | [ConcurrentMap/About.md](Z_ConcurrentMap/About.md) |
| **Last priority** | EnumMap, Hashtable, IdentityHashMap and WeakHashMap | [Z_Last_Priority/About.md](Z_Last_Priority/About.md) |

## Common Mistakes and Quick Revision

| Question | Answer |
|----------|--------|
| Can I loop over `map` directly? | Loop over a view such as `map.entrySet()` |
| Does `getOrDefault()` insert the default? | No. Use `putIfAbsent()` or `computeIfAbsent()` to store a value |
| Does matching `hashCode()` mean equal keys? | No. Different keys can collide |
| Why did a key disappear after I edited it? | The fields used for hashing or comparison changed. Prefer immutable keys |
| Does `LinkedHashMap` sort by key? | It tracks insertion or access order. Choose `TreeMap` for sorting |
| Can a `Map` reference call `firstEntry()`? | Use a `SequencedMap` reference or a more specific ordered type |
| Is `get()` followed by `put()` an atomic increment? | No. For shared counts, use `ConcurrentHashMap.merge()` |

> **Best practice** — Start with the simplest reference type that exposes the operations you need. Use **HashMap** for general lookup, **LinkedHashMap** for a predictable traversal order and **TreeMap** for sorted ranges.
