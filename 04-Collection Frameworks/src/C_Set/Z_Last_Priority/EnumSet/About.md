# Java EnumSet — Complete Guide

> **Scope:** This document covers EnumSet, its characteristics, factory methods, internal working, performance, and practical usage.

## What is EnumSet?

`EnumSet<E>` is a specialized Set implementation designed specifically for storing enum constants.

- It can store only enum values.
- All elements must belong to the same enum type.
- Duplicate elements are not allowed.
- It maintains elements in their natural enum declaration order.
- Internally, it uses a Bit Vector for efficient storage.

```java
public abstract class EnumSet<E extends Enum<E>>
    extends AbstractSet<E>
    implements Cloneable, Serializable
```

### EnumSet Hierarchy

```text
Iterable
    |
Collection
    |
Set
    |
AbstractSet
    |
EnumSet
```

## Why Do We Need EnumSet?

Suppose we have an enum representing days of the week.

```java
enum Day {
    MONDAY, TUESDAY, WEDNESDAY,
    THURSDAY, FRIDAY, SATURDAY, SUNDAY
}
```

If we want to store selected days, we can use EnumSet.

```java
EnumSet<Day> weekend =
    EnumSet.of(Day.SATURDAY, Day.SUNDAY);
```

EnumSet is useful when we need:
- Efficient storage of enum constants.
- Fast addition, removal, and searching.
- Automatic duplicate prevention.
- Natural ordering based on enum declaration.

## EnumSet Characteristics

| Feature | Description |
|---|---|
| Duplicates | Not Allowed |
| Null Values | Not Allowed |
| Ordering | Enum Declaration Order |
| Internal Structure | Bit Vector |
| Basic Operations | O(1) |
| Thread-Safe | No |
| Type | Specialized Set Implementation |

## EnumSet Factory Methods

EnumSet does not provide public constructors. Objects are created using static factory methods.

| Method | Description |
|---|---|
| `noneOf(Class<E>)` | Creates an empty EnumSet |
| `allOf(Class<E>)` | Creates a Set containing all enum constants |
| `of(E)` | Creates a Set containing one enum constant |
| `of(E, E...)` | Creates a Set containing multiple enum constants |
| `range(E, E)` | Creates a Set containing elements between two enum constants, including both |
| `complementOf(EnumSet<E>)` | Creates a Set containing all enum constants missing from the given Set |
| `copyOf(EnumSet<E>)` | Creates a copy of an existing EnumSet |
| `copyOf(Collection<E>)` | Creates an EnumSet from another Collection |

### Example

```java
EnumSet<Day> allDays =
    EnumSet.allOf(Day.class);

EnumSet<Day> emptyDays =
    EnumSet.noneOf(Day.class);

EnumSet<Day> weekdays =
    EnumSet.range(Day.MONDAY, Day.FRIDAY);

EnumSet<Day> weekend =
    EnumSet.of(Day.SATURDAY, Day.SUNDAY);
```

## EnumSet Internal Working

EnumSet uses a **Bit Vector** to store enum constants.

- Each enum constant is assigned a bit position.
- `1` means the element is present.
- `0` means the element is absent.
- Adding or removing elements updates the corresponding bit.

### Example

Consider:

```java
enum Color {
    RED, GREEN, BLUE
}
```

Suppose our EnumSet contains RED and BLUE.

```text
Enum Constants: RED  GREEN  BLUE

Bit Vector:      1     0      1
```

Here:
- RED = Present (1)
- GREEN = Absent (0)
- BLUE = Present (1)

This Bit Vector representation makes EnumSet compact and efficient.

## EnumSet Performance

| Operation | Time Complexity |
|---|---|
| `add()` | O(1) |
| `remove()` | O(1) |
| `contains()` | O(1) |
| `size()` | O(1) |
| `clear()` | O(1) |

> Basic operations execute in constant time. EnumSet operations are generally faster than their HashSet counterparts.

## EnumSet vs HashSet

| Feature | EnumSet | HashSet |
|---|---|---|
| Elements | Enum Only | Any Object |
| Internal Structure | Bit Vector | Hash Table |
| Ordering | Enum Declaration Order | No Guarantee |
| Null | Not Allowed | One Null Allowed |
| Performance | Generally Faster | O(1) Average |
| Memory | Very Low | Comparatively Higher |

## Real-World Use Cases

1. **Days of the Week:** Store selected working days.
2. **User Permissions:** Store permissions such as READ, WRITE, DELETE.
3. **Application Status:** Store selected statuses such as ACTIVE, PENDING, COMPLETED.
4. **Feature Management:** Store enabled application features.

## Best Practices

- Prefer EnumSet when working exclusively with enum constants.
- Use `noneOf()` when an empty EnumSet is required.
- Use `allOf()` when all enum constants are required.
- Use `range()` for selecting a range of enum constants.
- Avoid EnumSet when storing normal objects or different enum types.
- Remember that EnumSet is not thread-safe.