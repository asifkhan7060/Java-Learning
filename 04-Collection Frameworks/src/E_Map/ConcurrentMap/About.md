# Java ConcurrentMap Interface

> **Scope** — Read this during multithreading, after `Thread`, `Runnable`, `join()` and synchronization. Learn the **ConcurrentMap** contract first, then the methods specific to **ConcurrentHashMap**.
>
> The examples use `java.util.*` and `java.util.concurrent.*`. Begin with [Implementation.java](Implementation.java) and continue with [ConcurrentHashMap/Implementation.java](ConcurrentHashMap/Implementation.java).

## What is ConcurrentMap?

`ConcurrentMap<K, V>` extends `Map<K, V>`. It adds thread-safety guarantees, including atomic updates that check and change a mapping in a single operation.

```java
ConcurrentMap<String, Integer> visits = new ConcurrentHashMap<>();
visits.put("home", 10);
visits.merge("home", 1, Integer::sum);
System.out.println(visits.get("home")); // 11
```

### Why Do We Need ConcurrentMap?

Suppose two workers count visits to the same page. Each performs `get("home")`, adds 1 and then calls `put()`.

| Step | Worker A | Worker B | Stored count |
|------|----------|----------|-------------:|
| 1 | Reads 10 | — | 10 |
| 2 | — | Reads 10 | 10 |
| 3 | Writes 11 | — | 11 |
| 4 | — | Writes 11 | 11 |

Two requests arrived, yet the count increased only once. Each call can be thread-safe while the **sequence of calls** still loses an update.

With `visits.merge("home", 1, Integer::sum)` on a `ConcurrentHashMap`, one update changes 10 to 11 and the other changes 11 to 12. The two-thread example in [Implementation.java](Implementation.java) applies the same idea 2,000 times.

### Hierarchy and Reference Type

| Reference | What the compiler exposes |
|-----------|----------------------------|
| `Map<K, V>` | Common methods including `putIfAbsent()`, `compute()` and `merge()` |
| `ConcurrentMap<K, V>` | Map operations with concurrency guarantees for conditional updates |
| `ConcurrentHashMap<K, V>` | Additional methods such as `mappingCount()`, `search()` and `reduce()` |

`ConcurrentHashMap` extends `AbstractMap` and implements `ConcurrentMap`. Changing the reference type does not change the runtime object. The interface you choose communicates which guarantees the caller requires.

## Important ConcurrentMap Methods

### Conditional Updates

| Method | When the change happens | Return value |
|--------|-------------------------|--------------|
| `putIfAbsent(k, v)` | No existing mapping in a ConcurrentHashMap | Existing value, or `null` on insertion |
| `remove(k, expected)` | The current value matches | `boolean` |
| `replace(k, v)` | The key exists | Old value, or `null` when absent |
| `replace(k, old, v)` | Both key and current value match | `boolean` |

```java
ConcurrentMap<Integer, String> status = new ConcurrentHashMap<>();
status.putIfAbsent(101, "Pending");
boolean claimed = status.replace(101, "Pending", "Running");
boolean again = status.replace(101, "Pending", "Running");
System.out.println(claimed); // true
System.out.println(again);   // false
```

If several workers try to claim the same pending job, only the first successful replacement changes that state.

### compute() vs computeIfAbsent() vs merge()

The following examples use a `ConcurrentHashMap<String, Integer>`. Each row starts independently.

| Operation | Key absent | Existing value 10 | Use |
|-----------|------------|-------------------|-----|
| `compute(k, (key, v) -> v == null ? 0 : v + 2)` | Store 0 | Store 12 | Handle both cases explicitly |
| `computeIfAbsent(k, key -> 5)` | Store 5 | Keep 10 | Initialize on first use |
| `computeIfPresent(k, (key, v) -> v * 2)` | Do nothing | Store 20 | Update an existing entry |
| `merge(k, 1, Integer::sum)` | Store 1 | Store 11 | Count or accumulate |

In `ConcurrentHashMap` these calls are atomic for the affected mapping. Keep callbacks short and avoid modifying the same map from inside them. Other `ConcurrentMap` implementations may retry a callback during contention.

### Other Inherited Methods

- `getOrDefault()` reads a fallback without storing it.
- `forEach()` visits mappings that may change during the traversal.
- `replaceAll()` updates entries individually. Other threads can observe partial progress.

> **Key Point** — A single atomic update cannot make two separate keys change as one transaction. For example, updating two account balances needs coordination beyond separate map calls.

## ConcurrentHashMap

### Overview and Characteristics

`ConcurrentHashMap` is a thread-safe hash table for shared key-value data.

- Reads generally proceed without locking the entire table.
- Updates to different parts of the table can often proceed together.
- Iteration order is unspecified. Duplicate values are allowed.
- `null` keys and values are rejected. A `null` result from `get()` means the lookup found no mapping.
- `size()` can change while other threads are active. Avoid using it to decide which thread may claim work.

### ConcurrentHashMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `ConcurrentHashMap()` | `new ConcurrentHashMap<>()` | Empty map with default sizing |
| `ConcurrentHashMap(int initialCapacity)` | `new ConcurrentHashMap<>(100)` | Plan for an expected number of mappings |
| `ConcurrentHashMap(int capacity, float factor)` | `new ConcurrentHashMap<>(64, 0.75f)` | Supply an initial sizing ratio |
| `ConcurrentHashMap(int capacity, float factor, int concurrencyLevel)` | `new ConcurrentHashMap<>(64, 0.75f, 4)` | Add a sizing hint for concurrent updates |
| `ConcurrentHashMap(Map m)` | `new ConcurrentHashMap<>(source)` | Copy valid mappings |

The table grows when necessary. `new ConcurrentHashMap<>(20)` starts with zero mappings and permits more than twenty. In modern Java, `concurrencyLevel` is a sizing hint. It does not create or restrict worker threads.

### Internal Working

| Java 7 | OpenJDK 8 and later |
|--------|----------------------|
| Segments coordinated updates with separate locks | Updates coordinate around individual bins when needed |
| Bins used linked entries | Crowded bins may become balanced trees |

An insertion into an empty bin can use **compare-and-set (CAS)**. The update succeeds only if the observed state is still current. Updating a populated bin can involve synchronization. Reads usually proceed independently, and multiple threads may help during a resize.

### Weakly Consistent Iterators

An iterator can continue while the map changes. It may see some later updates and will not throw `ConcurrentModificationException` merely because of those updates. The traversal does not represent a single frozen moment.

## ConcurrentHashMap-Specific Methods

| Method | Purpose |
|--------|---------|
| `mappingCount()` | Estimate the number of mappings as a `long` |
| `newKeySet()` / `newKeySet(n)` | Create a separate concurrent set |
| `keySet(defaultValue)` | Get a backed key view that can add keys with the supplied value |
| `forEach(threshold, action)` | Visit mappings, possibly in parallel |
| `search(threshold, fn)` | Return one non-null result, or `null` if none matches |
| `reduce(threshold, transform, combine)` | Transform mappings and combine results |

```java
ConcurrentHashMap<String, Integer> scores = new ConcurrentHashMap<>();
Set<String> players = scores.keySet(100);
players.add("Haya");
players.add("Rudra");
System.out.println(scores.get("Haya")); // 100
System.out.println(scores.reduceValues(1L, Integer::sum)); // 200
```

`scores.keySet()` alone supports removal but cannot infer a value for a newly added key. The overload above supplies it.

### Parallel Operations — Learn Later

- `Long.MAX_VALUE` requests sequential execution. `1L` allows the greatest splitting, though a tiny map may see no benefit.
- The `Keys`, `Values` and `Entries` variants change what the callback receives. Primitive reductions end in `ToInt`, `ToLong` or `ToDouble`.
- Combine results using an associative, commutative operation such as addition. Use an identity value such as zero for a sum.
- A parallel search may return any matching result. Its outcome can vary when several keys match.

## HashMap vs Hashtable vs ConcurrentHashMap

| Feature | **HashMap** | **Hashtable** | **ConcurrentHashMap** |
|---------|:-----------:|:-------------:|:---------------------:|
| Thread-safe | ❌ | ✅ | ✅ |
| `null` keys / values | ✅ | ❌ | ❌ |
| Typical key lookup | O(1) average | O(1) average | O(1) average |
| Coordination | External if shared with writers | Synchronized methods | Fine-grained updates |
| Common use | Local data | Legacy programs | Shared caches and counters |

## Common Mistakes and Quick Revision

| Mistake | Better approach |
|---------|-----------------|
| `containsKey()` followed by `put()` to register once | `putIfAbsent()` |
| `get()` followed by `put()` to count requests | `merge(key, 1, Integer::sum)` |
| Assuming all values are thread-safe because the map is | Use immutable values or coordinate access to the value itself |
| Assuming `forEach()` sees a snapshot | Read the final result after workers finish when consistency matters |
| Performing an expensive operation inside `compute()` | Keep the update short to avoid delaying competing writers |

**Practice order** — [Conditional updates and two workers](Implementation.java) → [Constructors, concurrent sets and bulk methods](ConcurrentHashMap/Implementation.java) → [Specialized maps](../Z_Last_Priority/About.md).
