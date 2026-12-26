# HashMap Internal Working — Buckets, equals() and hashCode()

> **Scope** — Follow the employee and collision examples in [Implementation.java](Implementation.java). Start with the first three cases. The final section covers OpenJDK 21 implementation details for interviews.

## What is a Bucket?

A hash table has an array of slots called **buckets**. A bucket can be empty or hold entries. An entry keeps the key, its value and a hash used for lookup.

When you call `get(key)`, the map calculates which bucket to search. This avoids scanning every mapping. After locating a candidate with the matching hash, the map checks whether the key is the same object or equal according to `equals()`.

| Question | Answered by |
|----------|-------------|
| Where should the search start? | The key's hash and the current table capacity |
| Does the candidate represent this key? | Reference identity or `equals()` after the hash check |
| What if another key uses the same bucket? | Keep looking within that bucket |

## Case 1 — Two Objects With the Same Data

Suppose a class stores an employee ID and name but inherits both methods from `Object`.

```java
class PlainKey {
    final int id;
    final String name;

    PlainKey(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

PlainKey a = new PlainKey(101, "Rudra");
PlainKey b = new PlainKey(101, "Rudra");
Map<PlainKey, String> roles = new HashMap<>();
roles.put(a, "Developer");

System.out.println(a == b);       // false
System.out.println(a.equals(b));  // false
System.out.println(roles.get(a)); // Developer
System.out.println(roles.get(b)); // null
```

### Why Does get(b) Return null?

The objects contain the same fields, but the inherited `equals()` recognizes only the same instance. Different objects **can** have the same hash code. Even if these two land in the same bucket, their equality check still fails.

## Case 2 — Override Both Methods

Here the ID and name together identify an employee. Use exactly the same fields for hashing and equality.

```java
final class EmployeeKey {
    final int id;
    final String name;

    EmployeeKey(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof EmployeeKey other)) return false;
        return id == other.id && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

EmployeeKey employee1 = new EmployeeKey(101, "Rudra");
EmployeeKey employee2 = new EmployeeKey(101, "Rudra");
Map<EmployeeKey, String> roles = new HashMap<>();
roles.put(employee1, "Developer");
System.out.println(roles.get(employee2)); // Developer
```

### Dry Run

| Step | Test | Result |
|------|------|--------|
| 1 | `employee1 == employee2` | `false` because there are two objects |
| 2 | Same ID and name produce the same hash | Both searches start in the same bucket |
| 3 | `employee2.equals(employee1)` | `true` |
| 4 | `get(employee2)` | Returns `"Developer"` |
| 5 | `put(employee2, "Lead")` | Returns `"Developer"`, updates the value and keeps size 1 |

> **Rule** — Equal keys must produce equal hash codes. Equal hash codes alone cannot prove equality.

If the ID alone is the real identifier, use it alone in **both** methods. Avoid fields that may change while the object is a key. An immutable record such as `record EmployeeKey(int id, String name) {}` also supplies both methods for its components.

## Case 3 — Hash Collision

In the Java example, `CollisionKey.hashCode()` deliberately returns `1` for every object. Its `equals()` compares IDs. This makes a collision easy to reproduce.

| Operation | Entries with the same hash | Size |
|-----------|----------------------------|-----:|
| Insert ID 1, Java | `1=Java` | 1 |
| Insert ID 2, Python | `1=Java, 2=Python` | 2 |
| Insert ID 3, Spring | `1=Java, 2=Python, 3=Spring` | 3 |
| Insert ID 2, Go | `1=Java, 2=Go, 3=Spring` | 3 |

The table lists the mappings, without promising their iteration order. Searching for a fresh key with ID 2 returns `Go`. Searching for ID 4 returns `null`.

A constant hash is useful for this demonstration. In normal code, distribute keys across buckets to keep searches short.

## How OpenJDK 21 Selects a Bucket

For a non-null key, this simplified calculation matches the usual OpenJDK index calculation after the table exists.

```java
int capacity = 16;
int hash = Integer.hashCode(17);
int spread = hash ^ (hash >>> 16);
int index = (capacity - 1) & spread;
System.out.println(index); // 1
```

- `>>> 16` shifts the upper bits down, and `^` mixes them with the lower bits.
- Capacity is a power of two, so `capacity - 1` gives a mask for the index.
- A `null` key uses hash zero. Other keys can also occupy bucket zero.

### Why Can a Resize Separate Two Keys?

For small integer keys `1` and `17`, the spread hashes equal the numbers themselves.

| Key | Capacity 16, mask 15 | Capacity 32, mask 31 |
|-----|---------------------|---------------------|
| 1 | Bucket 1 | Bucket 1 |
| 17 | Bucket 1 | Bucket 17 |

At capacity 16 they collide. After doubling, the mask uses one more bit. Entries can stay at the old index or move forward by the old capacity. OpenJDK reuses each stored hash during redistribution.

## Resizing and Treeification

**Resizing** increases the number of buckets. **Treeification** changes the structure inside a crowded bucket. The two decisions use different thresholds.

| Detail | OpenJDK 21 behavior |
|--------|---------------------|
| Default capacity and load factor | 16 slots when first allocated, load factor 0.75 |
| Usual resize threshold | 16 × 0.75 = 12. A 13th distinct mapping normally triggers growth |
| `TREEIFY_THRESHOLD = 8` | On the ordinary `put` path, adding to a list already holding eight entries can request treeification |
| `MIN_TREEIFY_CAPACITY = 64` | Below 64 buckets, that request triggers resizing instead |
| `UNTREEIFY_THRESHOLD = 6` | During a resize split, a small tree partition of six or fewer can become a list again |

The default load factor of `0.75` balances unused space against longer searches in crowded buckets. A smaller load factor generally trades more space for fewer collisions.

These numbers describe OpenJDK internals. Avoid memorizing a rule that every eighth insert creates a tree or every sixth removal converts one back. Direct removal can also depend on the tree's shape.

### Performance

| Operation | Typical cost | Reason |
|-----------|--------------|--------|
| `get()` / `containsKey()` | O(1) average | Search a selected bucket |
| `put()` | Amortized O(1) average | Occasional growth redistributes entries |
| Search a long list of `m` collisions | O(m) | May scan the entire list |
| Search an ordered tree bin | O(log m) when comparisons direct the search | Balanced paths. Equal hashes with indistinguishable ordering can require more searching |
| Full traversal | O(capacity + size) | Visit the table and the entries |

## Fail-Fast Iteration

OpenJDK tracks structural changes using an internal modification count. An iterator can throw `ConcurrentModificationException` if you add or remove a mapping directly while iterating. This is a best-effort bug check, even on a single thread.

Use `iterator.remove()` after `next()` when supported, or write `map.entrySet().removeIf(e -> e.getValue() == null)` for a mutable map.

**Quick revision** — Hashing narrows the search. Equality identifies the key. A collision can add a new entry. A duplicate key updates the existing value.

[Back to Map](../About.md#hashmap) · [Run the examples](Implementation.java)
