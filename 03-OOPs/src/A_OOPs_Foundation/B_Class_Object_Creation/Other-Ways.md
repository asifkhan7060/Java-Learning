# Other Class and Object Program Structures in Java

> `Way 1` to `Way 4` are already covered separately.
>
> This document focuses only on **additional program structures and situations that help you understand where `main()` belongs when classes, files, and packages change**.

---

# Way 5 — `main()` Class Contains the Object Class

The class containing `main()` can also contain the class that represents the object as a nested class.

```java
public class CarApp {

    static class Car {

        String brand;
        int speed;

        void drive() {
            System.out.println(brand + " is driving at " + speed);
        }
    }

    public static void main(String[] args) {

        Car car1 = new Car();

        car1.brand = "BMW";
        car1.speed = 100;

        car1.drive();
    }
}
```

### Usage

| Usage |
|---|
| 🟡 **Use selectively** |
| Suitable for small self-contained programs |
| Useful when the nested class is closely related to the outer class |
| ⚠️ Do not use this structure only for the purpose of moving `main()` somewhere else |
| For normal reusable classes, separate top-level classes are usually clearer |

The important idea is that the nested `Car` class belongs to `CarApp`.

---

# Way 6 — Class and `main()` Class in Different Packages

As the project grows, classes can also be organized into different packages.

### `model/Car.java`

```java
package model;

public class Car {

    public String brand;
    public int speed;

    public void drive() {
        System.out.println(brand + " is driving at " + speed);
    }
}
```

### `app/CarApp.java`

```java
package app;

import model.Car;

public class CarApp {

    public static void main(String[] args) {

        Car car = new Car();

        car.brand = "BMW";
        car.speed = 100;

        car.drive();
    }
}
```

### Usage

| Usage |
|---|
| ✅ **Recommended / Preferred** |
| Useful as the project grows |
| Keeps classes organized by responsibility |
| Common in larger applications |
| Helps separate application entry-point classes from model or business classes |

Example:

```text
model
    ↓
Contains application/domain classes

app
    ↓
Contains application-starting classes
```

---

# Multiple Classes Can Have `main()`

There is no rule that only one class in a project can contain `main()`.

Example:

```java
public class Main {

    public static void main(String[] args) {
        System.out.println("Main");
    }
}
```

Another class can also contain `main()`:

```java
class Car {

    public static void main(String[] args) {
        System.out.println("Car");
    }
}
```

After compilation:

```text
Main.class
Car.class
```

You can choose which class to launch:

```bash
java Main
```

or:

```bash
java Car
```

The important concept is:

> **The class you launch determines which `main()` is executed.**

---

# What If There Is No `public` Class?

A file can contain only non-public top-level classes.

Example:

```java
class Car {

    public static void main(String[] args) {
        System.out.println("Car");
    }
}

class Bike {

    void ride() {
        System.out.println("Bike");
    }
}
```

The file does not need to be named after `Car` or `Bike`.

For example:

```text
Example.java
```

Compile:

```bash
javac Example.java
```

Run:

```bash
java Car
```

---

# Quick Mental Model

When you are starting a Java program, think in this order:

```text
1. What classes do I need?
        ↓
2. Which class represents each object?
        ↓
3. Where should the object state and behavior be defined?
        ↓
4. Which class should start the application?
        ↓
5. Put main() in that launch class
        ↓
6. main() creates and uses the required objects
```

Example:

```text
Application
    ↓
main()
    ↓
new Car()
    ↓
Car Object
    ↓
Car State + Behavior
```