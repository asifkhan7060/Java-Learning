# Java Collections Framework - Declarations (Who Extends & Who Implements)

> **Java 21+** · Checked against Java SE 27. The snippets show direct declarations. Method bodies and implicit `extends Object` are omitted.

---

# Iterable Hierarchy

```java
public interface Iterable<T> {
    Iterator<T> iterator();

    default void forEach(Consumer<? super T> action) { /* ... */ }

    default Spliterator<T> spliterator() { /* ... */ }
}
```

```java
public interface Iterator<E> {
}
```

```java
public interface ListIterator<E>
        extends Iterator<E> {
}
```

```java
public interface Spliterator<T> {
}
```

---

# Collection Hierarchy

```java
public interface Collection<E> extends Iterable<E> {
}
```

```java
public abstract class AbstractCollection<E>
        implements Collection<E> {
}
```

---

# List Hierarchy

```java
// Before Java 21
public interface List<E> extends Collection<E> {
}

// Java 21 onwards
public interface List<E> extends SequencedCollection<E> {
}
```

```java
public abstract class AbstractList<E>
        extends AbstractCollection<E>
        implements List<E> {
}
```

```java
public abstract class AbstractSequentialList<E>
        extends AbstractList<E> {
}
```

```java
public class ArrayList<E>
        extends AbstractList<E>
        implements List<E>, RandomAccess, Cloneable, Serializable {
}
```

**Marker interfaces** — `RandomAccess`, `Cloneable` and `Serializable`. See [Marker-Interfaces.md](Marker-Interfaces.md).

```java
public class LinkedList<E>
        extends AbstractSequentialList<E>
        implements List<E>, Deque<E>, Cloneable, Serializable {
}
```

```java
public class Vector<E>
        extends AbstractList<E>
        implements List<E>, RandomAccess, Cloneable, Serializable {
}
```

```java
public class Stack<E> extends Vector<E> {
}
```

---

# Set Hierarchy

```java
public interface Set<E> extends Collection<E> {
}
```

```java
public interface SortedSet<E>
        extends Set<E>, SequencedSet<E> {
}
```

```java
public interface NavigableSet<E>
        extends SortedSet<E> {
}
```

```java
public abstract class AbstractSet<E>
        extends AbstractCollection<E>
        implements Set<E> {
}
```

```java
public class HashSet<E>
        extends AbstractSet<E>
        implements Set<E>, Cloneable, Serializable {
}
```

```java
public class LinkedHashSet<E>
        extends HashSet<E>
        implements SequencedSet<E>, Cloneable, Serializable {
}
```

```java
public class TreeSet<E>
        extends AbstractSet<E>
        implements NavigableSet<E>, Cloneable, Serializable {
}
```

---

# Queue Hierarchy

```java
public interface Queue<E> extends Collection<E> {
}
```

```java
public abstract class AbstractQueue<E>
        extends AbstractCollection<E>
        implements Queue<E> {
}
```

```java
public class PriorityQueue<E>
        extends AbstractQueue<E>
        implements Serializable {
}
```

```java
public class ConcurrentLinkedQueue<E>
        extends AbstractQueue<E>
        implements Queue<E>, Serializable {
}
```

```java
public interface Deque<E>
        extends Queue<E>, SequencedCollection<E> {
}
```

```java
public class ArrayDeque<E>
        extends AbstractCollection<E>
        implements Deque<E>, Cloneable, Serializable {
}
```

```java
public class ConcurrentLinkedDeque<E>
        extends AbstractCollection<E>
        implements Deque<E>, Serializable {
}
```

> **Note:** `LinkedList` implements both `List` and `Deque`. Since `Deque` extends `Queue`, `LinkedList` belongs to both the **List** and **Queue** hierarchies.

---

# Blocking Queue Hierarchy

```java
public interface BlockingQueue<E> extends Queue<E> {
}
```

```java
public interface TransferQueue<E>
        extends BlockingQueue<E> {
}
```

```java
public interface BlockingDeque<E>
        extends BlockingQueue<E>, Deque<E> {
}
```

## BlockingQueue Implementations

```java
public class ArrayBlockingQueue<E>
        extends AbstractQueue<E>
        implements BlockingQueue<E>, Serializable {
}
```

```java
public class LinkedBlockingQueue<E>
        extends AbstractQueue<E>
        implements BlockingQueue<E>, Serializable {
}
```

```java
public class PriorityBlockingQueue<E>
        extends AbstractQueue<E>
        implements BlockingQueue<E>, Serializable {
}
```

```java
public interface Delayed
        extends Comparable<Delayed> {
}
```

```java
public class DelayQueue<E extends Delayed>
        extends AbstractQueue<E>
        implements BlockingQueue<E> {
}
```

```java
public class SynchronousQueue<E>
        extends AbstractQueue<E>
        implements BlockingQueue<E>, Serializable {
}
```

## TransferQueue Implementation

```java
public class LinkedTransferQueue<E>
        extends AbstractQueue<E>
        implements TransferQueue<E>, Serializable {
}
```

## BlockingDeque Implementation

```java
public class LinkedBlockingDeque<E>
        extends AbstractQueue<E>
        implements BlockingDeque<E>, Serializable {
}
```

---

# Map Hierarchy

```java
public interface Map<K, V> {
}
```

```java
public interface SortedMap<K, V>
        extends SequencedMap<K, V> {
}
```

```java
public interface NavigableMap<K, V>
        extends SortedMap<K, V> {
}
```

```java
public abstract class AbstractMap<K, V>
        implements Map<K, V> {
}
```

## Map Implementations

```java
public class HashMap<K, V>
        extends AbstractMap<K, V>
        implements Map<K, V>, Cloneable, Serializable {
}
```

```java
public class LinkedHashMap<K, V>
        extends HashMap<K, V>
        implements SequencedMap<K, V> {
}
```

```java
public class WeakHashMap<K, V>
        extends AbstractMap<K, V>
        implements Map<K, V> {
}
```

```java
public class IdentityHashMap<K, V>
        extends AbstractMap<K, V>
        implements Map<K, V>, Serializable, Cloneable {
}
```

```java
public class EnumMap<K extends Enum<K>, V>
        extends AbstractMap<K, V>
        implements Serializable, Cloneable {
}
```

```java
public class TreeMap<K, V>
        extends AbstractMap<K, V>
        implements NavigableMap<K, V>, Cloneable, Serializable {
}
```

## Hashtable and Properties

```java
public abstract class Dictionary<K, V> {
}
```

```java
public class Hashtable<K, V>
        extends Dictionary<K, V>
        implements Map<K, V>, Cloneable, Serializable {
}
```

```java
public class Properties
        extends Hashtable<Object, Object> {
}
```

> **Note:** `Hashtable` extends `Dictionary` and directly implements `Map`. The `Hashtable` → `Map` arrow is missing from the hierarchy diagram.

## Concurrent Map Hierarchy

```java
public interface ConcurrentMap<K, V>
        extends Map<K, V> {
}
```

```java
public interface ConcurrentNavigableMap<K, V>
        extends ConcurrentMap<K, V>, NavigableMap<K, V> {
}
```

```java
public class ConcurrentHashMap<K, V>
        extends AbstractMap<K, V>
        implements ConcurrentMap<K, V>, Serializable {
}
```

```java
public class ConcurrentSkipListMap<K, V>
        extends AbstractMap<K, V>
        implements ConcurrentNavigableMap<K, V>, Cloneable, Serializable {
}
```

---

# Java 21 Sequenced Collections

```java
public interface SequencedCollection<E>
        extends Collection<E> {
}
```

```java
public interface SequencedSet<E>
        extends SequencedCollection<E>, Set<E> {
}
```

```java
public interface SequencedMap<K, V>
        extends Map<K, V> {
}
```

---

**References** — [Java SE 27 API](https://docs.oracle.com/en/java/javase/27/docs/api/index.html) · [Java 20 List](https://docs.oracle.com/en/java/javase/20/docs/api/java.base/java/util/List.html) · [Java 21 SequencedCollection](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/SequencedCollection.html)

