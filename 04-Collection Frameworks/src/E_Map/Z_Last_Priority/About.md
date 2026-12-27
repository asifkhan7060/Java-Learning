# Java Specialized and Legacy Maps

> **Scope** — Study **EnumMap**, **Hashtable**, **IdentityHashMap** and **WeakHashMap** after the [core maps](../About.md). Each class has its own runnable Java file. Use [Enum-Enumeration.md](Enum-Enumeration.md) for the difference between an enum type and a legacy traversal interface.

## Why Do We Need Other Maps?

For most key-value lookups, `HashMap` is sufficient. These four classes change what keys are allowed, how they are compared, how long they stay alive or how older applications access them.

| If the requirement is… | Start with | Example |
|------------------------|------------|---------|
| Keys come from a fixed enum | [EnumMap](#enummap) | Day → timetable |
| An older API expects a synchronized dictionary | [Hashtable](#hashtable) | Reading legacy configuration |
| Distinct objects must stay separate even when equal | [IdentityHashMap](#identityhashmap) | Tracking visited nodes in an object graph |
| The map should allow unused keys to be collected | [WeakHashMap](#weakhashmap) | Attaching metadata to a temporary object |

## Implementations — Quick Comparison

| Feature | **EnumMap** | **Hashtable** | **IdentityHashMap** | **WeakHashMap** |
|---------|:-----------:|:-------------:|:-------------------:|:---------------:|
| Key rule | One enum type | Logical equality | Reference identity | Logical equality |
| Structure | Array indexed by enum | Hash table | Linear probing | Weak-key hash table |
| Order | Enum declaration | Unspecified | Unspecified | Unspecified |
| `null` key | ❌ | ❌ | ✅ | ✅ |
| `null` values | ✅ | ❌ | ✅ | ✅ |
| Thread-safe | ❌ | ✅ | ❌ | ❌ |
| Key lookup | O(1) | O(1) average | O(1) average | O(1) average |
| Public `clone()` | ✅ | ✅ | ✅ | ❌ |

### Common Method Hierarchy

`EnumMap`, `IdentityHashMap` and `WeakHashMap` extend `AbstractMap`. `Hashtable` extends the legacy `Dictionary` class and implements `Map`. All four expose the usual [Map methods](../About.md#core-map-methods).

| Method group | Examples |
|--------------|----------|
| Insert and read | `put()`, `putAll()`, `putIfAbsent()`, `get()`, `getOrDefault()` |
| Search and remove | `containsKey()`, `containsValue()`, `remove()`, `clear()` |
| Update | `replace()`, `replaceAll()`, `compute()`, `computeIfAbsent()`, `computeIfPresent()`, `merge()` |
| Views and traversal | `keySet()`, `values()`, `entrySet()`, `forEach()` |
| State and comparison | `size()`, `isEmpty()`, `equals()`, `hashCode()` |

An implementation can override a method to suit its storage. You only need to learn the common signature once. Focus on the differences below.

## EnumMap

### Overview and Characteristics

`EnumMap<K extends Enum<K>, V>` uses one enum type as its key set. This is useful for a weekly timetable, order status or role permissions.

- Each enum constant corresponds to a possible slot. Its `ordinal()` reflects its declaration position, starting at zero.
- Iteration follows declaration order, regardless of insertion order.
- Capacity is tied to the number of enum constants. `size()` counts only actual mappings.
- Its iterators are weakly consistent. The class still needs external coordination for shared writes.

### EnumMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `EnumMap(Class<K> type)` | `new EnumMap<>(Day.class)` | Create an empty map for a known enum |
| `EnumMap(EnumMap m)` | `new EnumMap<>(schedule)` | Copy the key type and entries even if empty |
| `EnumMap(Map m)` | `new EnumMap<>(other)` | Infer the enum type from a nonempty ordinary map |

### Example

```java
enum Day { MONDAY, TUESDAY, WEDNESDAY }

EnumMap<Day, String> schedule = new EnumMap<>(Day.class);
schedule.put(Day.WEDNESDAY, "Spring");
schedule.put(Day.MONDAY, "Java");
System.out.println(schedule); // {MONDAY=Java, WEDNESDAY=Spring}
System.out.println(schedule.size()); // 2
```

`Day.class` provides the type even when there are no entries. An empty ordinary `HashMap<Day, String>` supplies no runtime key to inspect, so passing it to the map constructor throws `IllegalArgumentException`.

### Specific Method — clone()

`EnumMap<Day, String> copy = schedule.clone()` makes a shallow copy without a cast. Updating the copied map's structure leaves the original unchanged. A mutable object stored in both maps is still shared.

**Practice** — [EnumMap/Implementation.java](EnumMap/Implementation.java)

## Hashtable

### Overview and Characteristics

`Hashtable` is a legacy synchronized implementation. It predates the Collections Framework and supports both the older `Dictionary` operations and the `Map` API.

- Rejects `null` keys and values. Reusing a key updates the existing value.
- Uses a bucket array with linked entries for collisions. The default initial capacity is 11 and the default load factor is 0.75.
- Synchronized methods coordinate access on the table. Two calls such as `containsKey()` followed by `put()` can still interleave with other threads.
- For new shared maps, study [ConcurrentHashMap](../Z_ConcurrentMap/About.md).

### Hashtable Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `Hashtable()` | `new Hashtable<>()` | Empty table with defaults |
| `Hashtable(int capacity)` | `new Hashtable<>(20)` | Initial number of slots |
| `Hashtable(int capacity, float factor)` | `new Hashtable<>(20, 0.75f)` | Customize resize behavior |
| `Hashtable(Map m)` | `new Hashtable<>(other)` | Copy mappings with non-null keys and values |

### Legacy and Class-Specific Methods

| Method | Purpose |
|--------|---------|
| `keys()` / `elements()` | Return an `Enumeration` of keys / values |
| `contains(value)` | Legacy equivalent of `containsValue(value)` |
| `clone()` | Shallow copy of the table |
| `rehash()` | Protected growth method used internally |

```java
Hashtable<Integer, String> courses = new Hashtable<>();
courses.put(101, "Java");
System.out.println(courses.contains(101));     // false, checks values
System.out.println(courses.containsKey(101));  // true
System.out.println(courses.contains("Java"));  // true
```

The iterators of the collection views are fail-fast on a best-effort basis. Legacy enumerations do not provide that check. Their results are undefined if you structurally modify the table during enumeration.

**Practice** — [HashTable/Implementation.java](HashTable/Implementation.java). The Java class name is `Hashtable`, with a lowercase `t`.

## IdentityHashMap

### Overview and Characteristics

`IdentityHashMap` compares both keys and values using **reference identity** (`==`). Use it for object-graph traversal, serialization or deep copying when equal but distinct objects must remain distinct.

The implementation uses an identity hash to find a starting position and probes other positions after collisions. Two objects can share an identity hash. Only `==` confirms they are the same object.

### IdentityHashMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `IdentityHashMap()` | `new IdentityHashMap<>()` | Empty identity map |
| `IdentityHashMap(int expectedMaxSize)` | `new IdentityHashMap<>(50)` | Plan for about 50 mappings |
| `IdentityHashMap(Map m)` | `new IdentityHashMap<>(other)` | Copy existing references |

### Logical Equality vs Reference Identity

```java
String a = new String("Java");
String b = new String("Java");
Map<String, Integer> normal = new HashMap<>();
Map<String, Integer> identity = new IdentityHashMap<>();
normal.put(a, 1);
normal.put(b, 2);
identity.put(a, 1);
identity.put(b, 2);

System.out.println(normal.size());   // 1
System.out.println(identity.size()); // 2
```

| Expression | Result | Why |
|------------|--------|-----|
| `a.equals(b)` | `true` | Same characters |
| `a == b` | `false` | Two separate instances |
| `normal.get(a)` | `2` | Equal key replaced the first value |
| `identity.get(a)` | `1` | The second object is a different key |

String literals and small boxed integers may share instances. Use deliberately distinct objects for this demonstration. `clone()` preserves those object references. Identity-based equality differs from the ordinary `Map` contract, so avoid this class for general lookup.

**Practice** — [IdentityHashMap/Implementation.java](IdentityHashMap/Implementation.java)

## WeakHashMap

### Overview and Characteristics

`WeakHashMap` stores **weak references to keys**. A mapping can disappear when nothing else keeps its key strongly reachable and garbage collection clears the weak reference. Values are held strongly.

| State of the key | `HashMap` | `WeakHashMap` |
|------------------|-----------|---------------|
| Another object still holds the key | Retained | Retained |
| Only the map refers to the key and the value does not point back | Retained | Eligible for collection |
| Garbage collection requested | Still retained | Removal timing is uncertain |

### WeakHashMap Constructors

| Constructor | Syntax | Purpose |
|-------------|--------|---------|
| `WeakHashMap()` | `new WeakHashMap<>()` | Empty map with defaults |
| `WeakHashMap(int capacity)` | `new WeakHashMap<>(32)` | Initial capacity |
| `WeakHashMap(int capacity, float factor)` | `new WeakHashMap<>(32, 0.75f)` | Initial capacity and load factor |
| `WeakHashMap(Map m)` | `new WeakHashMap<>(other)` | Shallow copy of the current mappings |

### Example — Temporary Metadata

```java
Object document = new Object();
WeakHashMap<Object, String> labels = new WeakHashMap<>();
labels.put(document, "Draft");
System.out.println(labels.get(document)); // Draft

document = null; // No local strong reference remains
System.out.println(labels.size()); // May still be 1, or may become 0
```

The map can clean up cleared keys during later operations. `System.gc()` only requests collection. A delay or a specific number of calls cannot guarantee removal.

### Common Mistakes

- **Value points back to the key.** A strong path from the map through its value can keep the key alive.
- **Testing with a string literal or cached integer.** Another strong reference may already exist.
- **Calling `clone()`.** Use `new WeakHashMap<>(original)`. Copying does not create strong keys.
- **Expecting a timed cache.** Weak keys provide no expiration deadline or size limit.

**Practice** — [WeakHashMap/Implementation.java](WeakHashMap/Implementation.java) compares strong and weak references and demonstrates `WeakReference.get()`.

## Quick Revision

| Question | Answer |
|----------|--------|
| A fixed set of allowed key constants? | **EnumMap** |
| An old API returns `Enumeration`? | **Hashtable** or another legacy collection |
| Two logically equal objects must remain separate? | **IdentityHashMap** |
| A temporary key should be eligible for collection? | **WeakHashMap** |
| A shared counter updated by many workers? | **ConcurrentHashMap** |

[Return to the learning roadmap](../About.md#learning-roadmap)
