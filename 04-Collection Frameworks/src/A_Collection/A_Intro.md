# Java Collection Framework

## What is a Collection?

In Java, **`Collection` is an interface that represents a group of objects as a single unit and provides common operations to work with them.**

### Example

**Without a Collection (Separate Objects):**

```java
String s1 = "Aarav"; // Object 1
String s2 = "Priya"; // Object 2
String s3 = "Rohan"; // Object 3
```

**With a Collection (Group of Objects):**

```java
Collection<String> students = new ArrayList<>();

students.add("Aarav");
students.add("Priya");
students.add("Rohan");
```

Now, we can manage all these objects together using common methods such as `add()`, `remove()`, `contains()` and `size()`.

Similarly, a collection can hold custom objects:

```java
Collection<Student> students = new ArrayList<>();
```

This collection can hold multiple `Student` objects.

> **Note:** `Collection` defines the common operations, while concrete classes such as `ArrayList`, `LinkedList` and `HashSet` provide their actual implementations.

---

# What is the Java Collection Framework?

The **Java Collection Framework (JCF)** is a set of **interfaces, classes, and utilities** that provides ready-made data structures and operations for storing and working with groups of objects.

It provides different collection types for different requirements.

For example:

```text
List
Set
Queue
Deque
```

Each type is designed for a different way of organizing data.

---

# Generics in Collection

**Generics** specify the type of objects that a collection is intended to store.

They provide **compile-time type safety**, preventing invalid types from being added.

```java
List<String> names = new ArrayList<>();

names.add("John");     // ✅ Allowed
names.add("Asif");     // ✅ Allowed
// names.add(10);      // ❌ Compile-time Error
```

Here:

```text
List<String>
    ↓
Collection is intended to store String objects
```

Other examples:

```java
List<String> names;
List<Integer> numbers;
List<Double> marks;
```

### Without Generics

A collection can be declared as a **Raw Type**:

```java
List names = new ArrayList<>();

names.add("John");
names.add(10);
names.add(true);
```

Different object types can be stored, but type safety is reduced.

For example:

```java
String store = names.get(1);
```

The actual object is an `Integer`, not a `String`, so the error occurs **at runtime**:

```text
ClassCastException
```

With Generics, the invalid type is caught **at compile time**:

```java
List<String> names = new ArrayList<>();

// names.add(10);   // ❌ Compile-time Error
```

> **Key Point:** Generics provide compile-time type safety, preventing many type-related errors that could otherwise occur at runtime.

---

# Why does a Collection store Objects? What happens with primitive datatypes

Java Collections only store objects because Java Generics only work with objects, not primitive data types.

Collections do not use primitive types directly.

For example:

```java
ArrayList<int> numbers = new ArrayList<>();   // ❌
```

Instead, we use the corresponding **wrapper class**:

```java
ArrayList<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
```

Here:

```text
int      → Integer
double   → Double
char     → Character
boolean  → Boolean
```

Java automatically converts the primitive value into its wrapper object when needed. This is called **Autoboxing**.

In:

```java
numbers.add(10);
```

the `10` you write is an **`int` primitive value**.

Because:

```java
ArrayList<Integer> numbers
```

expects an `Integer` object, Java automatically converts the `int` `10` into an `Integer` object.

```text
10 (int primitive)
      ↓
Autoboxing
      ↓
Integer object
```

### Note-
- **Non-primitive types** such as `String`, arrays and custom classes refer to objects.
- **Primitive types** such as `int`, `double` and `char` hold raw values, not objects.

---

# Why Do We Need Collection?

Java already provides **arrays** for storing multiple values.

However, arrays have a **fixed size** and provide only basic support for managing their elements.

Collection provide ready-made data structures and operations that make working with groups of data more flexible.

Common operations include:

```text
Add
Remove
Search
Traverse
Store
Organize
```

This is especially useful when the amount of data or the way it needs to be managed can change.

---

# Array vs Collection

| Feature             | Array                                  | Collection                              |
| ------------------- | -------------------------------------- | --------------------------------------- |
| Size                | Fixed                                  | Most implementations can grow or shrink |
| Stores              | Primitive values and object references | Objects                                 |
| Built-in operations | Limited                                | Many ready-made operations              |
| Data structures     | Array                                  | List, Set, Queue, Deque, etc.           |
| Flexibility         | Lower                                  | Higher                                  |

> **Key Point:** An array is a built-in Java language feature, while Collection are provided by the Java Collection Framework.

---

#  Collection vs Collections

| `Collection`                                                 | `Collections`                                                  |
| ------------------------------------------------------------ |----------------------------------------------------------------|
| **Interface**                                                | **Utility class**                                              |
| Represents a **group of objects**                            | Provides **utility operations** for collection(List, Set, etc) |
| Defines common operations like `add()`, `remove()`, `size()` | Provides methods like `sort()`, `reverse()`, `shuffle()`       |
| Part of the **collection hierarchy**                         | Not part of the collection hierarchy                           |
| Parent of `List`, `Set`, and `Queue`                         | Contains **static methods**                                    |
| Example: `Collection<String> c`                              | Example: `Collections.sort(list)`                              |

---

# Java Collection Framework Hierarchy

![Hierarchy.png](Hierarchy.png)
> **Note:** Java 21 introduced `SequencedCollection`, but there are **no&#x20;**`SequencedList`**&#x20;or&#x20;**`SequencedQueue`**&#x20;interfaces**. `List` extends `SequencedCollection` directly because Lists were already ordered collections, while `Queue` does not because not all queues have a defined order (ex-Priority Queue). The `SequencedSet` and `SequencedMap` provide sequencing for Sets and Maps.
> 
> **Note:** `Hashtable` directly implements the `Map` interface and extends the `Dictionary` abstract class. Its connecting arrow to `Map` is missing in the above diagram. It does not extend `AbstractMap`.

---

# Tight Coupling vs Loose Coupling

## Tight Coupling

```java
ArrayList<Integer> nums = new ArrayList<>();
```

The reference type is the specific implementation:

```text
ArrayList
```

So the code is directly coupled to `ArrayList`.

Changing the implementation requires changing the reference type:

```java
LinkedList<Integer> nums = new LinkedList<>();
```

---

## Loose Coupling

```java
List<Integer> nums = new ArrayList<>();
```

The reference type is an interface:

```text
List
```

Because the code depends on the interface, the implementation can be changed easily:

```java
List<Integer> nums = new LinkedList<>();
```

The reference type remains:

```text
List<Integer>
```

---

## Can We Create an Object of an Interface?

No, an interface **cannot be instantiated directly**.

```java
Collection<Integer> nums = new Collection<>(); // ❌ Not Allowed
```

The problem is:

```java
new Collection<>()
```

`new` is used to **create an object**, but `Collection` is an **interface**.

Therefore, Java requires us to create the object using a **concrete implementation class** of that interface.

```java
Collection<Integer> nums = new ArrayList<>();  // ✅
Collection<Integer> nums = new LinkedList<>(); // ✅
Collection<Integer> nums = new HashSet<>();    // ✅
```

Here:

```text
Collection<Integer> → Reference Type
ArrayList<Integer>  → Actual Object
```

### Rule

> **You cannot create an object directly from an interface, but you can use an interface as the reference type for an object of a class that implements it.**

---

# Which Reference Types Can Be Used?

The reference type must be a type that the concrete class **implements or extends**.

### ArrayList

```java
Collection<Integer> c = new ArrayList<>();
List<Integer>       l = new ArrayList<>();
Iterable<Integer>   i = new ArrayList<>();
```

### LinkedList

```java
Collection<Integer> c = new LinkedList<>();
List<Integer>       l = new LinkedList<>();
Queue<Integer>      q = new LinkedList<>();
Deque<Integer>      d = new LinkedList<>();
Iterable<Integer>   i = new LinkedList<>();
```

### HashSet

```java
Collection<Integer> c = new HashSet<>();
Set<Integer>        s = new HashSet<>();
Iterable<Integer>   i = new HashSet<>();
```

### Important Rule

> **Reference Type must be a superclass or interface that the actual class is compatible with.**

Example:

```java
List<Integer> nums = new ArrayList<>();  // ✅
Set<Integer> nums = new HashSet<>();     // ✅

Queue<Integer> nums = new HashSet<>();   // ❌
```

`HashSet` does not implement `Queue`.

---

# Choosing the Right Collection

The basic choice depends on **how you want to organize and access the data**.

| Requirement                                      | Use       |
| ------------------------------------------------ | --------- |
| Need ordered elements and duplicates are allowed | **List**  |
| Need unique elements                             | **Set**   |
| Need elements to wait for processing             | **Queue** |
| Need key-value lookup                            | **Map**   |

### Examples

| Problem                       | Suitable Collection | Reason                                           |
| ----------------------------- | ------------------- | ------------------------------------------------ |
| Songs in a playlist           | List                | Order can be maintained and duplicates can exist |
| Unique email IDs              | Set                 | Duplicate values are not allowed                 |
| Customers waiting for service | Queue               | Elements wait to be processed                    |
| Employee ID → Employee        | Map                 | Data can be accessed using a key                 |