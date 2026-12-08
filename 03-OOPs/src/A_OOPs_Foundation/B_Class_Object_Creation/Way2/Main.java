package A_OOPs_Foundation.B_Class_Object_Creation.Way2;

// Way 2 - Multiple top-level classes in a single Java file (🟡 Use selectively - for Small demos, coding practice, closely related simple classes)

// Class 1
public class Main {

    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
    }
}

// Class 2
class Car {

    void drive() {
        System.out.println("BMW is driving");
    }
}

// or - You can also have the main() in the non-public class (but above approach is recommended)

/**
public class Main {
}

class Car {

     void drive() {
     System.out.println("BMW is driving");
     }

     public static void main(String[] args) {
     Car car = new Car();
     car.drive();
     }
}

 The file is: Main.java
 Compile:
 javac Main.java (cant compile the class which is unpublic)
 This compiles both Main and Car and produces: Main.class & Car.class

 Run:
 java Car
 Output: Printed

 NOTE - running java Main will give an error because Main has no main method
 */