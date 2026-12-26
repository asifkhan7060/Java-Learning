# Java enum and Enumeration

> **Scope** — Learn `enum` for **EnumMap**. Read the `Enumeration` section when you reach **Hashtable**. Both examples use `java.util.*`.

## Quick Comparison

| Feature | **enum** | **Enumeration<E>** |
|---------|----------|--------------------|
| What it is | A Java keyword | An interface in `java.util` |
| Purpose | Define a fixed set of named constants | Read elements one at a time |
| Introduced | Java 5 | JDK 1.0 |
| Example | `Day.MONDAY` | `table.keys()` |
| Priority | Useful in everyday Java | Mainly legacy APIs |

## What is an enum?

An `enum` declares a type whose valid instances are its named constants. It helps prevent misspelled values and makes code easier to read.

```java
enum Day { MONDAY, TUESDAY, WEDNESDAY }

String text = "Mondy";   // The compiler accepts any string
Day day = Day.MONDAY;
// Day typo = Day.MONDY; // Compile-time error
System.out.println(day); // MONDAY
```

A role, traffic signal or order status is another good example. Use a different data structure when users must be able to add new options at runtime.

### Important Methods

| Method | Example | Result |
|--------|---------|--------|
| `values()` | `Day.values()` | Array of constants in declaration order |
| `valueOf(name)` | `Day.valueOf("TUESDAY")` | `Day.TUESDAY` |
| `name()` | `Day.MONDAY.name()` | `"MONDAY"` |
| `ordinal()` | `Day.WEDNESDAY.ordinal()` | `2` |
| `toString()` | `Day.MONDAY.toString()` | Default is the name, can be overridden |

`valueOf()` requires an exact name. `Day.valueOf("Monday")` throws `IllegalArgumentException`. Avoid saving `ordinal()` as a permanent database ID because reordering the constants changes their positions.

### Example — enum with switch

```java
enum Status { PLACED, SHIPPED, DELIVERED }
Status current = Status.SHIPPED;

String message = switch (current) {
    case PLACED -> "Preparing order";
    case SHIPPED -> "On the way";
    case DELIVERED -> "Order complete";
};
System.out.println(message); // On the way
```

### Fields, Constructors and Interfaces

An enum can store data, declare methods and implement interfaces. It already extends `java.lang.Enum`, so it cannot explicitly extend another class. Define its constants first and use a semicolon before additional members.

```java
interface Priced {
    int fee();
}

enum Delivery implements Priced {
    STANDARD(30), EXPRESS(70);

    private final int amount;

    Delivery(int amount) {
        this.amount = amount;
    }

    @Override
    public int fee() {
        return amount;
    }
}

System.out.println(Delivery.EXPRESS.fee()); // 70
```

Java creates each constant. You cannot call `new Delivery(70)`. Use `==` to compare constants of the same enum type.

### How EnumMap Uses the Type

```java
enum Day { MONDAY, TUESDAY, WEDNESDAY }
EnumMap<Day, String> schedule = new EnumMap<>(Day.class);
schedule.put(Day.WEDNESDAY, "Spring");
schedule.put(Day.MONDAY, "Java");

for (Day day : schedule.keySet()) {
    System.out.println(day + " -> " + schedule.get(day));
}
```

The output starts with Monday because the enum declares it first. Tuesday has no mapping, so it is skipped.

**Practice** — [EnumMap notes](About.md#enummap) · [EnumMap/Implementation.java](EnumMap/Implementation.java)

---

## What is Enumeration?

`Enumeration<E>` is a forward-only traversal interface from the early Java APIs. `Hashtable.keys()` returns keys and `Hashtable.elements()` returns values. `Vector.elements()` is another common source.

### Enumeration vs Iterator

| Operation | `Enumeration<E>` | `Iterator<E>` |
|-----------|------------------|---------------|
| Check for another item | `hasMoreElements()` | `hasNext()` |
| Read and advance | `nextElement()` | `next()` |
| Remove the last item read | ❌ | Optional `remove()` |
| Adapt to a modern iterator | `asIterator()` since Java 9 | Already an iterator |

### Example — Read Keys and Values

```java
Hashtable<Integer, String> students = new Hashtable<>();
students.put(101, "Aman");
students.put(102, "Rahul");

Enumeration<Integer> keys = students.keys();
while (keys.hasMoreElements()) {
    Integer id = keys.nextElement();
    System.out.println(id + " -> " + students.get(id));
}

Enumeration<String> names = students.elements();
names.asIterator().forEachRemaining(System.out::println);
```

The iteration order is unspecified. Each `nextElement()` consumes one item. Once all items are consumed, `hasMoreElements()` returns `false`. Calling `nextElement()` again throws `NoSuchElementException`.

`asIterator()` continues from the current position. It does not restart traversal and its `remove()` operation is unsupported.

> **Quick revision** — `enum` defines the choices. `Enumeration` reads the items. For modern map traversal, prefer `entrySet()` when you need both keys and values.

[Hashtable notes](About.md#hashtable) · [HashTable/Implementation.java](HashTable/Implementation.java)
