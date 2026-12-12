# ABSTRACTION IN JAVA

## Abstract Classes and Interfaces

---

# 1. What is Abstraction?

Abstraction is one of the four pillars of Object-Oriented Programming (OOP).

> Abstraction is the process of hiding internal implementation details and showing only the essential functionality to the user.

```text
Abstraction
    ├── Shows WHAT is done
    └── Hides HOW it is done
```

## Real-Life Example — ATM Machine

| Visible Functionality | Hidden Implementation |
|---|---|
| Withdraw Money | Transaction Processing |
| Deposit Money | Database Operations |
| Check Balance | Server Communication |

The user performs operations without knowing their internal working.

## Why Abstraction / Advantages of Abstraction

- Reduces complexity.
- Improves code reusability.
- Improves maintainability.
- Provides a standard structure or contract.
- Supports loose coupling and flexibility.
- Allows different implementations of the same operation.

---

# 2. Ways to Achieve Abstraction

```text
                 Abstraction
                      │
          ┌───────────┴───────────┐
          ↓                       ↓
    Abstract Class             Interface
          ↓                       ↓
  Partial Abstraction      Full Abstraction
                            (Traditionally)
```

| Abstract Class | Interface |
|---|---|
| Common blueprint for related classes. | Common contract for implementing classes. |
| Can provide shared data and implementation. | Mainly defines required behavior. |
| Uses `abstract class` and `extends`. | Uses `interface` and `implements`. |

**Note:** Partial and full abstraction are traditional classifications.
Abstract classes can contain only abstract methods, and modern Java
interfaces can also provide method implementations.

---

# 3. Abstract Class

An abstract class is a class declared using the `abstract` keyword.

It acts as a blueprint or base class for related child classes.

## Abstract Method vs Concrete Method

| Abstract Method | Concrete Method |
|---|---|
| Declaration without implementation. | Declaration with implementation. |
| Uses the `abstract` keyword in a class. | Does not use the `abstract` keyword. |
| Ends with a semicolon. | Contains a method body. |
| Implementation is provided by a concrete subclass. | Implementation is already provided. |

```java
abstract void deposit(double amount); // Abstract Method

void showBalance() {                  // Concrete Method
    System.out.println("Balance shown");
}
```

## Complete Example

```java
abstract class BankAccount {

    // Instance Variables
    protected String accountNumber;
    protected double balance;

    // Constructor
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Concrete Method
    void showBalance() {
        System.out.println(balance);
    }

    // Abstract Method
    abstract void deposit(double amount);
}
```

### Child Class

```java
class SavingAccount extends BankAccount {

    SavingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void deposit(double amount) {
        balance += amount;
    }
}
```

### Understanding

```text
BankAccount
    │
    ├── Variables       → Common data
    ├── Constructor     → Initializes common data
    ├── showBalance()   → Common implementation
    └── deposit()       → Child-specific implementation
```

## Important Rules

- Declared using the `abstract` keyword.
- Cannot be instantiated directly (need to create child class).
- Can have constructors and instance variables.
- Can have static and final members.
- Can have abstract and concrete methods.
- Can have nested classes and interfaces.
- Can exist without any abstract methods.
- NOTE - An abstract method cannot be `private`, `static` or `final`.
- A class extends an abstract class using `extends`.

---

# 4. Interface

An interface is a Java reference type that defines a contract
that implementing classes must follow.

```text
Interface
    ↓
Defines WHAT must be done
    ↓
Implementing Class
    ↓
Defines HOW it is done
```

A class follows an interface contract using the `implements` keyword.

## Types of Interface Methods

| Method | Description | Java Version |
|---|---|---|
| Abstract | Declaration without implementation. | Java 1.0 |
| Default | Provides an implementation that can be overridden. | Java 8 |
| Static | Belongs to the interface itself. | Java 8 |
| Private | Used internally within the interface. | Java 9 |

## Complete Example

```java
interface CarControls {

    // Constant
    int MAX_SPEED = 200;
    
    // Compulsory need to assign value in interface
    String name; // Compilation Error: = expected

    // Abstract Method
    void turnLeft();

    // Default Method
    default void accelerate() {
        check();
        System.out.println("Car accelerating");
    }

    // Static Method
    static void info() {
        System.out.println("CarControls interface");
    }

    // Private Method
    private void check() {
        System.out.println("Checking car...");
    }

  /*
   * NOTE: Getters and setters are not needed for interface variables because:
   * 1. Interfaces do not have instance variables—all variables are implicitly public static final constants.
   * 2. Being 'public', they can already be read directly (CarControls.MAX_SPEED).
   * 3. Being 'final', their values cannot be modified anyway.
   */
}
```

### Implementing Class

```java
class ElectricCar implements CarControls {

    @Override
    public void turnLeft() {
        System.out.println("Electric Car turns left");
    }
}
```

### Main Class 

```java
public class Main {
      public static void main(String[] args) {
          
          ElectricCar s1 = new ElectricCar(); // Ok
          CarControls s2 = new ElectricCar(); // Ok
          // CarControls s1 = new CarControls(); - Compile Error
      
          // 1. Cannot reassign! Compilation Error: cannot assign a value to final variable 'name'
          // s1.name = "Aarav"; 

          // Access way  
          System.out.println(s1.MAX_SPEED);
          System.out.println(CarControls.MAX_SPEED);
      }
}

```

## Understanding Interface Members

### 1. Constants

All interface fields are implicitly:

```java
public static final
```

Therefore:

```java
int MAX_SPEED = 200;
```

Is equivalent to:

```java
public static final int MAX_SPEED = 200;
```

### 2. Abstract Methods

Interface abstract methods are implicitly `public abstract`.

```java
void turnLeft();
```

Is equivalent to:

```java
public abstract void turnLeft();
```

The implementing class must provide a `public` implementation.

### 3. Default Methods

An implementing class can use the default implementation
or override it with its own implementation.

```java
CarControls car = new ElectricCar();
car.accelerate();
```

If the class does not override the method, the interface's
default implementation executes.

### 4. Static Methods

Static methods are called using the interface name.

```java
CarControls.info();
```

They are not inherited by implementing classes.

### 5. Private Methods

Private methods are used internally by other methods
of the same interface.

They cannot be accessed or overridden by implementing classes.

## Important Rules

- Declared using the `interface` keyword.
- Cannot be instantiated directly.
- Cannot have constructors or instance variables.
- All fields are implicitly `public static final`.
- Abstract methods are implicitly `public abstract`.
- Can contain abstract, default, static and private methods.
- Can contain nested classes and interfaces.
- A class implements an interface using `implements`.
- An interface inherits another interface using `extends`.

---

# 5. Common Rules of Abstract Classes and Interfaces

## Object Creation

Neither an abstract class nor an interface can be
instantiated directly.

```java
BankAccount account = new BankAccount(); // ❌

CarControls car = new CarControls();     // ❌
```

However, their references can refer to concrete objects.

```java
BankAccount account = new SavingAccount("123", 5000); // ✅

CarControls car = new ElectricCar();                   // ✅
```

## Implementation of Abstract Methods

In both cases, a concrete child or implementing class must
implement all required abstract methods.

Otherwise, the class must also be declared `abstract`.

---

# 6. Abstraction and Runtime Polymorphism

Both abstract classes and interfaces allow one common reference
to work with different object implementations.

## Using Abstract Class Reference

```java
BankAccount account = new SavingAccount("123", 5000);

account.deposit(900);

account = new CurrentAccount("456", 3000);

account.deposit(1200);
```

## Using Interface Reference

```java
CarControls car = new ElectricCar();

car.turnLeft();

car = new SportsCar();

car.turnLeft();
```

---

# 7. Inheritance in Abstract Classes and Interfaces

| Relationship | Keyword | Multiple Allowed? |
|---|---|---|
| Class extends Class | `extends` | ❌ No |
| Class implements Interface | `implements` | ✅ Yes |
| Interface extends Interface | `extends` | ✅ Yes |

## Interface Inheritance

An interface can extend one or multiple interfaces.

```java
interface Engine {
    void startEngine();
}

interface Wheels {
    void rotate();
}

interface Vehicle extends Engine, Wheels {
    void stop();
}
```

A concrete class implementing Vehicle must implement all
required abstract methods from the interface hierarchy.

## Implementing Multiple Interfaces

A class can implement multiple interfaces simultaneously.

```java
class Car implements Engine, Wheels {

    @Override
    public void startEngine() {
        System.out.println("Engine started");
    }

    @Override
    public void rotate() {
        System.out.println("Wheels rotating");
    }
}
```

```text
Engine ──┐
         ├──> Car
Wheels ──┘
```

A class can also extend one class and implement multiple
interfaces at the same time.

```java
class Child extends Parent implements InterfaceA, InterfaceB {
    // Required implementations
}
```

---

# 8. Multiple Inheritance and Diamond Problem

Java does not support multiple inheritance through classes.

```java
class C extends A, B {
}

// ❌ Not Allowed
```

## Diamond Problem

If multiple parent classes provide different implementations
of the same method, the child class may face ambiguity about
which implementation to inherit.

### Understand with Code

```java
// Grandparent class
class A {
    void start() {
        System.out.println("A starts");
    }
}

// Parent 1 changes start()
class B extends A {
    @Override
    void start() {
        System.out.println("B starts");
    }
}

// Parent 2 also changes start()
class C extends A {
    @Override
    void start() {
        System.out.println("C starts");
    }
}

// Child tries to extend BOTH B and C -> COMPILATION ERROR!
class D extends B, C { 
    // Java stops you right here because if you call d.start(),
    // Java doesn't know whether to print "B starts" or "C starts"!
}

public class Main {
  public static void main(String[] args) {
    D obj = new D();
    obj.start(); // CONFUSION: Should this run B's start() or C's start()?
  }
}

```

```text
                  class A
           start() -> "A starts"
                 ^       ^
        extends /         \ extends
               /           \
           class B       class C
 start() -> "B starts"   start() -> "C starts"
               ^           ^
        extends \         / extends  <-- Compilation Error: class D extends B, C
                 \       /
                  class D
                     │
                     ▼
                obj.start()
                     │
                     ▼
       Ambiguity: "B starts" or "C starts"?

```

Java avoids this type of ambiguity by allowing a class
to extend only one class.

---

## Multiple Inheritance Through Interfaces

Java supports multiple inheritance of type through interfaces.

If two interfaces declare the same compatible abstract method,
a single implementation can satisfy both interfaces.

```java
interface A {
    void start();
}

interface B {
    void start();
}

class C implements A, B {

    @Override
    public void start() {
        System.out.println("Started");
    }
}
```

**Note:** If two unrelated interfaces provide conflicting
default methods, the implementing class must override that
method to resolve the ambiguity (see below code)

```java 
interface B {
    default void start() { System.out.println("B"); }
}

interface C {
    default void start() { System.out.println("C"); }
}

class D implements B, C {
    @Override
    public void start() {
        B.super.start(); // Or C.super.start(), or custom code
    }
}
```

---

# 9. Marker Interface

A marker interface is an empty interface used to mark a class
with a special capability or meaning.

It does not declare methods or fields of its own.

```java
interface Marker {
}
```

## Common Marker Interfaces

| Marker Interface | Purpose |
|---|---|
| `Serializable` | Marks objects for serialization. |
| `Cloneable` | Indicates support for object cloning. |

## Normal Interface vs Marker Interface

| Normal Interface | Marker Interface |
|---|---|
| Defines a behavior contract. | Marks a special capability. |
| Can contain methods and constants. | Does not declare methods or fields. |
| Example: `CarControls` | Example: `Serializable` |

## Example

A class can implement normal and marker interfaces together.

```java
import java.io.Serializable;

class SportsCar implements CarControls, Serializable {

    @Override
    public void turnLeft() {
        System.out.println("Sports Car turns left");
    }
}
```

```text
CarControls  → Behavior Contract

Serializable → Special Capability
```

## Serialization and Deserialization

Serialization converts an object into a byte stream.

Deserialization reconstructs an object from a byte stream.

```text
Java Object
     │
     ↓ Serialization
     │
 Byte Stream
     │
     ↓ Deserialization
     │
Java Object
```

Byte streams can be stored in files or databases
or transferred over a network.

---

# 10. Normal Class vs Abstract Class vs Interface

## Master Comparison Table (Quick Revision)

| Parameter | Normal Class | Abstract Class | Interface |
|---|---|---|---|
| Keyword | `class` | `abstract class` | `interface` |
| Purpose | Object creation | Common base structure | Common contract |
| Direct Object Creation | ✅ Yes | ❌ No | ❌ No |
| Constructors | ✅ Yes | ✅ Yes | ❌ No |
| Instance Variables | ✅ Yes | ✅ Yes | ❌ No |
| Static Members | ✅ Yes | ✅ Yes | ✅ Yes |
| Fields | Normal variables | Normal variables | `public static final` |
| Abstract Methods | ❌ No | ✅ Yes | ✅ Yes |
| Methods with Body | ✅ Yes | ✅ Yes | ✅ Default, Static, Private |
| Access Modifiers | All applicable | All applicable | Public methods, private helpers |
| Class Inheritance Keyword | `extends` | `extends` | `implements` |
| Multiple Class Inheritance | ❌ No | ❌ No | ✅ Multiple interfaces |
| Instance State | ✅ Yes | ✅ Yes | ❌ No |
| Code Reusability | ✅ Yes | ✅ Yes | ✅ Default methods |
| Relationship | IS-A through inheritance | Commonly IS-A | Commonly CAN-DO |
| Best For | Creating objects | Shared data and behavior | Shared contract and capabilities |

---

# 11. When to Use Abstract Class or Interface?

## Abstract Class

Use when:

- Classes are related to each other.
- Common data or constructors are required.
- Common method implementations need to be reused.
- Some operations require different child implementations.

```text
              BankAccount
                   │
         ┌─────────┴─────────┐
         ↓                   ↓
   SavingAccount       CurrentAccount
```

## Interface

Use when:

- Different classes need to follow the same contract.
- Multiple capabilities are required.
- Common instance data is not required.
- Loose coupling and flexibility are required.

```text
                Flyable
                   │
         ┌─────────┼─────────┐
         ↓         ↓         ↓
        Bird     Drone     Plane
```

---

# Final Understanding

```text
Abstraction    → Hide HOW, expose WHAT

Abstract Class → Common State + Shared Behavior

Interface      → Common Contract + Different Implementations

Polymorphism   → One Reference + Different Object Behavior
```