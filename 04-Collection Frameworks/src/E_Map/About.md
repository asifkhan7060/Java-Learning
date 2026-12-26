# Java Map Interface — Complete Guide

> **Scope** — Start with **Map**, **HashMap**, **LinkedHashMap** and **TreeMap**. Learn **SequencedMap**, **SortedMap** and **NavigableMap** alongside the classes that use them. The [learning roadmap](#learning-roadmap) separates multithreading and last-priority topics.
>
> Use **JDK 21 or later** for all examples. The snippets use `java.util.*`. Each linked `Implementation.java` has its own `main()`.

## What is Map?

`Map<K, V>` stores **key-value pairs**. A key identifies a mapping, and its value is the data you want to retrieve. Each key can have one current value. Different keys can share the same value.

| Roll number `K` | Student name `V` |
|-----------------|------------------|
| 101 | Aman |
| 102 | Rahul |
| 103 | Aman |

```java
Map<Integer, String> students = new HashMap<>();
students.put(101, "Aman");
students.put(102, "Rahul");
students.put(103, "Aman");

System.out.println(students.get(102)); // Rahul
```

- `Integer` is the key type and `String` is the value type.
- The diamond operator `<>` lets Java infer the type arguments on the right.
- `Map` belongs to the Collections Framework and has its own hierarchy. It does **not** extend `Collection` or `Iterable`.

### Why Do We Need Map?

If names and roll numbers are in separate lists, you first search for the roll number and then read the name at the matching index. With a map, use the roll number directly. Names alone would be poor keys here because two students are named Aman.

| You need to store | Choose | Example |
|-------------------|--------|---------|
| Items by position | **List** | Third name in a class list |
| Distinct items | **Set** | Roll numbers already registered |
| A value for each key | **Map** | Student name for roll number 102 |

### Map Hierarchy

| Interface relationship | Implementation | What it adds |
|------------------------|----------------|--------------|
| `Map` | `HashMap` | Fast lookup by key |
| `Map → SequencedMap` | `LinkedHashMap` | A defined first and last entry |
| `Map → SequencedMap → SortedMap → NavigableMap` | `TreeMap` | Sorted keys, ranges and nearest keys |
| `Map → ConcurrentMap` | `ConcurrentHashMap` | Thread-safe updates |

`LinkedHashMap` also **extends the class** `HashMap`. The table shows the interfaces you can use as reference types. `SequencedMap` joined this hierarchy in **Java 21**.

## Map Implementations — Quick Comparison

| Feature | **HashMap** | **LinkedHashMap** | **TreeMap** |
|---------|:-----------:|:-----------------:|:-----------:|
| Internal structure | Hash table | Hash table + doubly linked list | Red-black tree |
| Iteration order | Unspecified | Insertion or access order | Sorted by key |
| Same key determined by | `equals()` with compatible hash | Same as HashMap | Comparison returns `0` |
| Duplicate keys | ❌ | ❌ | ❌ |
| Duplicate values | ✅ | ✅ | ✅ |
| `null` key | One | One | ❌ with natural ordering |
| `null` values | ✅ | ✅ | ✅ |
| `get()` / `containsKey()` | O(1) average | O(1) average | O(log n) |
| `put()` / `remove()` | O(1) average* | O(1) average* | O(log n) |
| Full traversal | O(capacity + n) | O(n) | O(n) |
| Thread-safe | ❌ | ❌ | ❌ |

> *Hash-based insertion is amortized. An occasional resize can move many entries. All three may need to scan entries for `containsValue()`.*

### Simple Memory Rule

- **HashMap** — find a value by its key.
- **LinkedHashMap** — remember the order in which keys arrived or were used.
- **TreeMap** — answer questions such as “Which score is closest to 75 without exceeding it?”

## Core Map Methods

### Insert, Read and Remove

Assume `map` is a mutable `Map<Integer, String>`. Read each row as a separate example.

| Method | Example | Purpose |
|--------|---------|---------|
| `put(k, v)` | `map.put(1, "Java")` | Insert or replace and return the old value |
| `putAll(m)` | `map.putAll(other)` | Copy mappings, replacing matching keys |
| `putIfAbsent(k, v)` | `map.putIfAbsent(1, "Go")` | Write if absent or currently mapped to `null` |
| `get(k)` | `map.get(1)` | Return the value, or `null` if absent |
| `getOrDefault(k, d)` | `map.getOrDefault(2, "NA")` | Return the fallback only if the key is absent |
| `containsKey(k)` | `map.containsKey(1)` | Check whether a mapping exists |
| `containsValue(v)` | `map.containsValue("Java")` | Search the values |
| `remove(k)` | `map.remove(1)` | Remove and return the old value |
| `remove(k, v)` | `map.remove(1, "Go")` | Remove only a matching pair and return success |
| `size()` / `isEmpty()` | `map.size()` | Count mappings or check for an empty map |
| `clear()` | `map.clear()` | Remove every mapping |

### Duplicate Keys and Null Values

```java
Map<Integer, String> map = new HashMap<>();
System.out.println(map.put(1, "Java"));   // null
System.out.println(map.put(1, "Spring")); // Java
System.out.println(map.size());           // 1
map.put(2, null);
```

| Expression | Key 1 | Key 2 | Key 3 |
|------------|-------|-------|-------|
| `get(key)` | `"Spring"` | `null` | `null` |
| `containsKey(key)` | `true` | `true` | `false` |
| `getOrDefault(key, "NA")` | `"Spring"` | `null` | `"NA"` |

> **Key Point** — A `null` result from `get()` or `put()` can mean the previous value was `null`. Use `containsKey()` when absence matters.

### Update Methods

| Method | When does it run? | Example |
|--------|--------------------|---------|
| `replace(k, v)` | Key exists | `map.replace(1, "Go")` |
| `replace(k, old, v)` | Current value matches `old` | `map.replace(1, "Go", "Java")` |
| `replaceAll(fn)` | Each mapping | `map.replaceAll((k, v) -> "Item " + k)` |
| `compute(k, fn)` | Always, with `null` for a missing value | `map.compute(1, (k, v) -> v == null ? "A" : v + "!")` |
| `computeIfAbsent(k, fn)` | Absent or mapped to `null` | `map.computeIfAbsent(2, k -> "New")` |
| `computeIfPresent(k, fn)` | Existing non-null value | `map.computeIfPresent(1, (k, v) -> v + "!")` |
| `merge(k, v, fn)` | Insert `v` if absent or null, otherwise combine | `map.merge(1, "!", String::concat)` |

If the function passed to `compute()`, `computeIfPresent()` or `merge()` returns `null`, an existing mapping is removed. With `computeIfAbsent()` a `null` result leaves the map unchanged. Supply a non-null value to `merge()`.

### Traversing a Map

| View | Return type | Use when you need |
|------|-------------|-------------------|
| `keySet()` | `Set<K>` | Unique keys |
| `values()` | `Collection<V>` | Values, including repeats |
| `entrySet()` | `Set<Map.Entry<K, V>>` | Both key and value |

```java
Map<Integer, String> students = new LinkedHashMap<>();
students.put(101, "Aman");
students.put(102, "Rahul");

for (Map.Entry<Integer, String> entry : students.entrySet()) {
    System.out.println(entry.getKey() + " = " + entry.getValue());
}
students.forEach((id, name) -> System.out.println(id + " = " + name));
```

These are **backed views**. Removing a key from `students.keySet()` also removes its mapping. When you need both parts, `entrySet()` saves an extra lookup. For removal during traversal, use a supported iterator's `remove()` after `next()`.

### Map.Entry and a Single Pair

The nested interface `Map.Entry<K, V>` represents **one** mapping. Use `entry.getKey()` and `entry.getValue()` to read it. When the iterator supplies a writable entry, `entry.setValue(v)` updates that mapping. Entries returned by `Map.entry()` and navigation methods such as `floorEntry()` do not support this update.

### Creating Unmodifiable Maps

| Method | Example | Purpose |
|--------|---------|---------|
| `Map.of()` | `Map.of(1, "A", 2, "B")` | Up to ten pairs |
| `Map.entry()` | `Map.entry(1, "A")` | One unmodifiable entry |
| `Map.ofEntries()` | `Map.ofEntries(Map.entry(1, "A"))` | Build from entries, including more than ten |
| `Map.copyOf()` | `Map.copyOf(students)` | Unmodifiable snapshot of the mappings |

These factories reject `null` keys and values. Repeated keys in `of()` or `ofEntries()` throw `IllegalArgumentException`. The contained objects can still be mutable. Use `new HashMap<>(source)` for an editable copy.

**Practice** — [Implementation.java](Implementation.java) covers the interface methods, traversal, views and factories.

---

## HashMap

### Overview

`HashMap` extends `AbstractMap` and implements `Map`. It stores entries in **buckets** so a lookup can usually examine a small part of the table. Use it for roll numbers, phone contacts, configuration and frequency counts.

### Main Characteristics

- Fast average lookup, insertion and deletion with well-distributed hashes.
- One `null` key, multiple `null` values and no guaranteed iteration order.
- Grows automatically. Ordinary iterators are fail-fast on a best-effort basis.

### HashMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `HashMap()` | `new HashMap<>()` | Empty map with default settings |
| `HashMap(int initialCapacity)` | `new HashMap<>(32)` | Request an initial bucket capacity |
| `HashMap(int initialCapacity, float loadFactor)` | `new HashMap<>(32, 0.75f)` | Specify capacity and resize ratio |
| `HashMap(Map m)` | `new HashMap<>(other)` | Shallow copy of mappings |

### Capacity vs Size vs Threshold

| Concept | Meaning | Example |
|---------|---------|---------|
| Capacity | Number of bucket slots | 16 |
| Size | Actual key-value mappings | 3 |
| Load factor | Ratio used to decide when to grow | 0.75 |
| Threshold | Usual resize boundary | 16 × 0.75 = 12 |

In OpenJDK 21 a default map allocates its table when the first mapping is inserted. With ordinary distribution, adding the 13th distinct key grows a 16-slot table. Updating an existing key keeps the same size.

> **Capacity is not a maximum.** To plan for 100 mappings, `HashMap.newHashMap(100)` calculates a suitable starting capacity. `new HashMap<>(100)` takes an initial capacity instead.

### Internal Working and Custom Keys

1. Compute a hash from the key and select a bucket.
2. Check matching candidates by identity or `equals()`. Equal keys must have equal hash codes.
3. Replace the value of an equal key. Different keys can share a bucket and still keep separate values.

Avoid changing fields used by `equals()` and `hashCode()` while a key is stored. A changed hash can send the next lookup to the wrong bucket.

### HashMap-Specific Methods

`clone()` returns a **shallow copy**. The two maps have separate structures and share the key and value objects. A `Map` reference does not declare `clone()`. The copy constructor avoids a cast.

**Study** — [Buckets-Class.md](HashMap/Buckets-Class.md) walks through the two employee keys, collisions and resizing. Run [HashMap/Implementation.java](HashMap/Implementation.java) alongside it.

---

## SequencedMap — Java 21+

`SequencedMap` extends `Map` and defines an **encounter order**, the order in which entries are visited. Both `LinkedHashMap` and `TreeMap` have one, for different reasons.

| Method | Purpose |
|--------|---------|
| `firstEntry()` / `lastEntry()` | Read an end entry, or `null` if empty |
| `pollFirstEntry()` / `pollLastEntry()` | Remove and return an end entry, or `null` if empty |
| `putFirst(k, v)` / `putLast(k, v)` | Insert or move an entry to an end if supported |
| `reversed()` | Get a live view in reverse order |
| `sequencedKeySet()` | Ordered key set |
| `sequencedValues()` | Ordered collection of values |
| `sequencedEntrySet()` | Ordered entry set |

```java
SequencedMap<Integer, String> courses = new LinkedHashMap<>();
courses.put(2, "Java");
courses.putFirst(1, "C");
courses.putLast(3, "SQL");

System.out.println(courses.firstEntry());        // 1=C
System.out.println(courses.reversed().keySet()); // [3, 2, 1]
System.out.println(courses.pollLastEntry());     // 3=SQL
```

The end-entry methods return snapshots. Use the map to update a mapping. A `TreeMap` determines position by comparison, so `putFirst()` and `putLast()` throw `UnsupportedOperationException`.

## LinkedHashMap

### Overview and Characteristics

`LinkedHashMap` extends `HashMap` and implements `SequencedMap`. The hash table supports lookup. A **doubly linked list** connects entries through `before` and `after` links to maintain order.

- The head holds the first entry. The tail holds the last.
- It follows the same rules for duplicates and `null` as `HashMap`.
- The extra links use memory, but full iteration visits just the entries.
- `LinkedHashSet` uses the same ordering idea for its elements.

### LinkedHashMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `LinkedHashMap()` | `new LinkedHashMap<>()` | Default insertion order |
| `LinkedHashMap(int capacity)` | `new LinkedHashMap<>(32)` | Choose initial capacity |
| `LinkedHashMap(int capacity, float factor)` | `new LinkedHashMap<>(32, 0.75f)` | Set capacity and load factor |
| `LinkedHashMap(int capacity, float factor, boolean accessOrder)` | `new LinkedHashMap<>(16, 0.75f, true)` | Enable access order |
| `LinkedHashMap(Map m)` | `new LinkedHashMap<>(other)` | Copy in the source's iteration order |

### Insertion Order vs Access Order

Insert keys `3`, `1` and `2` in that order, then read key `1`.

| Mode | Before `get(1)` | After `get(1)` |
|------|-----------------|----------------|
| Insertion order, default | `[3, 1, 2]` | `[3, 1, 2]` |
| Access order, `true` | `[3, 1, 2]` | `[3, 2, 1]` |

In access order, reading an existing entry moves it to the end. Even `get()` can therefore change iteration order. Traverse `entrySet()` directly.

### LinkedHashMap-Specific Features

- `LinkedHashMap.newLinkedHashMap(n)` plans for an expected number of mappings.
- `clone()` is inherited from `HashMap` and makes a shallow copy.
- Override the protected `removeEldestEntry(eldest)` hook to limit size after insertion.

**LRU cache** — With a limit of three, insert `1, 2, 3`. Access `1`, so the order becomes `2, 3, 1`. Insert `4`. The least recently used key, `2`, is evicted. The cache now holds `3, 1, 4`.

**Practice** — [LinkedHashMap/Implementation.java](LinkedHashMap/Implementation.java)

---

## SortedMap

`SortedMap` extends `SequencedMap`. Entries follow **key order**, determined by natural ordering or a comparator. The next two tables use keys `10, 20, 30, 40, 50` in ascending order.

| Method | Result | Meaning |
|--------|--------|---------|
| `firstKey()` / `lastKey()` | `10` / `50` | First and last keys |
| `headMap(30)` | `[10, 20]` | Exclude the upper bound |
| `tailMap(30)` | `[30, 40, 50]` | Include the lower bound |
| `subMap(20, 40)` | `[20, 30]` | Include 20, exclude 40 |
| `comparator()` | `null` | Natural order in this example |

Range methods return **backed map views**. The table shows just their keys. Removing an entry from the view changes the original map. Inserting a key outside the range throws `IllegalArgumentException`.

## NavigableMap

`NavigableMap` extends `SortedMap`. It answers nearest-key questions and gives you explicit control over range boundaries.

| Method | Rule | Query 30 | Query 25 |
|--------|------|:--------:|:--------:|
| `lowerKey(k)` | Strictly smaller | 20 | 20 |
| `floorKey(k)` | Smaller or equal | 30 | 20 |
| `ceilingKey(k)` | Greater or equal | 30 | 30 |
| `higherKey(k)` | Strictly greater | 40 | 30 |

If no matching key exists, these queries return `null`. Use `lowerEntry()`, `floorEntry()`, `ceilingEntry()` and `higherEntry()` with the same argument for the corresponding key-value pairs.

| Method | Result shown as keys |
|--------|----------------------|
| `headMap(30, true)` | `[10, 20, 30]` |
| `tailMap(30, false)` | `[40, 50]` |
| `subMap(20, true, 40, true)` | `[20, 30, 40]` |
| `navigableKeySet()` | `[10, 20, 30, 40, 50]` |
| `descendingKeySet()` / `descendingMap().keySet()` | `[50, 40, 30, 20, 10]` |

## TreeMap

### Overview and Characteristics

`TreeMap` implements `NavigableMap` using a **red-black tree**. Each comparison directs the search left or right. Rebalancing prevents a long chain after sorted insertions. Lookup, insertion, removal and nearest-key queries take **O(log n)**.

- `Comparable.compareTo()` defines natural order. `Comparator.compare()` supplies a custom order.
- A comparison result of `0` means the same key to the tree. Keep the ordering consistent with `equals()`.
- Natural ordering rejects a `null` key. A comparator can explicitly allow it. Values may be `null`.
- `clone()` makes a shallow copy. On an empty tree, `firstKey()` throws `NoSuchElementException` while `firstEntry()` returns `null`.

### Internal Working — Red-Black Tree

The same balancing rules you studied for `TreeSet` apply here. A `TreeMap` node holds a key and its associated value.

- Each node is red or black. The root and missing child leaves are black.
- A red node cannot have a red child.
- All paths from a node to its descendant leaves have the same number of black nodes.

After a structural change, recoloring and rotations restore these rules. For example, inserting keys `10, 20, 30` in ascending order can produce a balanced tree with `20` at the root, `10` on the left and `30` on the right. The traversal order remains `10, 20, 30`.

### TreeMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `TreeMap()` | `new TreeMap<>()` | Natural key order |
| `TreeMap(Comparator c)` | `new TreeMap<>(Comparator.reverseOrder())` | Custom order |
| `TreeMap(Map m)` | `new TreeMap<>(other)` | Copy and apply natural ordering |
| `TreeMap(SortedMap m)` | `new TreeMap<>(sorted)` | Preserve the source's ordering |

### Example — Grade Cutoffs

```java
NavigableMap<Integer, String> grades = new TreeMap<>();
grades.put(0, "F");
grades.put(40, "Pass");
grades.put(60, "First");
grades.put(75, "Distinction");

System.out.println(grades.floorEntry(72)); // 60=First
System.out.println(grades.floorEntry(75)); // 75=Distinction
```

A score of 75 qualifies for its own cutoff. `lowerEntry(75)` would skip that exact match.

**Practice** — [TreeMap/Implementation.java](SortedMap/NavigableMap/TreeMap/Implementation.java)

## Map Applications in DSA

### Frequency Counting

```java
Map<Character, Integer> count = new HashMap<>();
for (char ch : "level".toCharArray()) {
    count.put(ch, count.getOrDefault(ch, 0) + 1);
}
System.out.println(count.get('e')); // 2
```

The shorter update is `count.merge(ch, 1, Integer::sum)`. Use one form per loop. Both count each appearance once.

### Two Sum — Dry Run

For `[3, 2, 4]` and target `6`, store **number → earlier index**. Look up the complement before storing the current number.

| Index | Number | Need | Result |
|------:|-------:|-----:|--------|
| 0 | 3 | 3 | Missing. Store `3 → 0` |
| 1 | 2 | 4 | Missing. Store `2 → 1` |
| 2 | 4 | 2 | Found at index 1. Return `[1, 2]` |

Looking first prevents using index 0 twice. This also handles `[3, 3]` correctly. With a `HashMap` the expected time is **O(n)** and extra space is **O(n)**.

| Problem | Store | Useful operation |
|---------|-------|------------------|
| First non-repeating character | Character → frequency | Count, then scan the original input |
| Group words by length | Length → list of words | `computeIfAbsent()` |
| Find a nearby cutoff | Minimum score → grade | `floorEntry()` |

Run the [HashMap examples](HashMap/Implementation.java) for counting, grouping and Two Sum.

## Learning Roadmap

| When | What to study | Start here |
|------|---------------|------------|
| **Now** | Core methods, HashMap and simple DSA questions | [Map basics](Implementation.java) |
| **Next** | SequencedMap, LinkedHashMap, SortedMap, NavigableMap and TreeMap | [Ordered maps](LinkedHashMap/Implementation.java) |
| **During multithreading** | ConcurrentMap, ConcurrentHashMap and atomic updates | [ConcurrentMap/About.md](ConcurrentMap/About.md) |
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
