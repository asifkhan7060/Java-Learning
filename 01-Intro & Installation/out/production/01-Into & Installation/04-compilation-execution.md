# Java Compilation, Execution & Portability

Java follows a **"Write Once, Run Anywhere" (WORA)** workflow by separating source code compilation from bytecode execution.

---

## 1. Create the Source Code
Write your Java code in a `.java` file. The file name must match the `public class` name.

**`HelloWorld.java`**
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

---

## 2. Compile and Run
Java programs require two steps in the terminal:

1. **Compile (`javac`)**: Translates human-readable `.java` source code into platform-independent bytecode (`.class` file).
2. **Execute (`java`)**: Runs the compiled bytecode using the Java Virtual Machine (JVM).

```bash
javac HelloWorld.java   # Generates HelloWorld.class
java HelloWorld         # Output: Hello, Java!
```

---

## 3. Recompiling After Code Changes
If you edit and save `HelloWorld.java`, running `java HelloWorld` immediately will still execute the **old** `.class` bytecode.

```java
// Updated HelloWorld.java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, Java - The Great!");
    }
}
```

You must run `javac` again to update the `.class` file before executing:

```bash
java HelloWorld         # Still outputs: Hello, Java!
javac HelloWorld.java   # Recompiles updated source code
java HelloWorld         # Output: Hello, Java - The Great!
```

---

## 4. Platform Independence (Portability)
Once compiled on one operating system (e.g., Windows), the generated `HelloWorld.class` bytecode can be transferred to another operating system (e.g., macOS or Linux) and executed directly without needing the original `.java` source file or recompilation—as long as a JVM is installed.

```bash
# On macOS / Linux (with only HelloWorld.class present)
java HelloWorld         # Output: Hello, Java - The Great!
```
