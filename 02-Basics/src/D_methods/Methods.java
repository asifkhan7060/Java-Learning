package D_methods;

/**
 ====================================================
 What is METHODS IN JAVA
 ====================================================

 A method is a reusable block of code designed to
 perform a specific task whenever it is called.

 It helps keep your program organized and prevents you
 from writing the same code repeatedly.

 Interview Q - If we have a Loop then why need for method

 -> Loops repeat a task consecutively in one single spot,
 while methods let you reuse a task at different times and places across your entire program.

 ====================================================
 Why Methods Are Needed
 ====================================================

 Without methods, the same code may be written multiple times.

 Example:

 System.out.println("Hello");
 System.out.println("Welcome to Skywards");

 If the same code appears 10 times, maintaining it becomes difficult.

 Methods solve this problem by keeping the code
 in one place and reusing it whenever required.

 ====================================================
 Method Creation and Calling Syntax
 ====================================================

 accessModifier static (if req) returnType methodName() {
 // code
 }

 Example:
 private static void sayHello() {
 System.out.println("Hello");
 }

 methodName(); // Calling syntax

 Example:
 sayHello();

 ====================================================
 Method Reusability
 ====================================================

 A method can be called multiple times.

 Example:

 sayHello();
 sayHello();
 sayHello();

 This executes the same code three times
 without rewriting it.

 ====================================================
 Method Parameters
 ====================================================

 Parameters are variables that receive values when a method is called.

 Syntax:

 returnType methodName(dataType parameterName)

 Example:

 private static void sayHello(String name)

 Here:

 String → Data Type
 name → Parameter


 ====================================================
 Method Arguments
 ====================================================

 Arguments are actual values passed to parameters.

 Example:

 sayHello("John");

 Here:

 "John" → Argument

 ====================================================
 Method with parameter and Returning Value
 ====================================================

 int add(int a, int b) {
 System.out.println(a+b);
 return a + b;
 }

 Method Call:

 store = add(10, 20);

 Output: 30 <-(store value)

 */

public class Methods {

    public static void main(String[] args) {

        // ==================================================
        // Example 1 : Calling Simple Method
        // ==================================================

        sayHello();

        System.out.println();

        // ==================================================
        // Example 2 : Calling Same Method Multiple Times
        // Demonstrates Reusability
        // ==================================================

        sayHello();
        sayHello();
        sayHello();

        System.out.println();

        // ==================================================
        // Example 3 : Method With Arguments
        // Different values passed to same method
        // ==================================================

        sayHello2("John");
        sayHello2("Michael");

        System.out.println();

        // ==================================================
        // Example 4 : Method Returning Value
        // ==================================================

        int result = add(10, 20); //arguments

        System.out.println("Addition = " + result);
    }

    // ==================================================
    // Simple Method
    // No Parameters
    // No Return Value
    // ==================================================

    private static void sayHello() {  // private is used so other class cant get this method and static used becuz we using method without object creation
        System.out.println("Hello");
        System.out.println("Welcome to Skywards");
    }

    // ==================================================
    // Method With Parameter
    // Receives name from caller
    // ==================================================

    private static void sayHello2(String name) {

        System.out.println("Hello, " + name);
        System.out.println("Welcome to Skywards");
    }

    // ==================================================
    // Method Returning Value
    // Takes two numbers and returns sum
    // ==================================================

    private static int add(int a, int b) { //parameters

        return a + b;
    }
}
