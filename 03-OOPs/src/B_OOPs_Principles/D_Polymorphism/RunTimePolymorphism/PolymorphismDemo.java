package B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism;

import B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism.A_ParentClass.Vehicle;
import B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism.B_ChildClass.A_Car;
import B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism.B_ChildClass.Bike;

public class PolymorphismDemo {
    public static void main(String[] args) {

        // 1. Child Reference -> Child Object (A_Car)
        A_Car c1 = new A_Car("Mercedes", 800, 5);
        c1.display(); // Runs A_Car's overridden display() (which also calls super.display())
        c1.start();   // Inherited from Vehicle (A_Car did not override start())
        System.out.println();

        // 2. Child Reference -> Child Object (Bike)
        Bike b1 = new Bike("Yamaha", 120, true);
        b1.display(); // Inherited from Vehicle (Bike did not override display())
        b1.start();   // Runs Bike's overridden start()
        System.out.println();

        // 3. Parent Reference -> Parent Object
        Vehicle v1 = new Vehicle("Maruti", 400);
        v1.display(); // Runs Vehicle.display()
        v1.start();   // Runs Vehicle.start()
        System.out.println();

        // 4. Runtime Polymorphism (Upcasting: Parent Reference -> Child Object)
        // JVM decides which method runs at RUNTIME based on the actual object!
        Vehicle v2 = new A_Car("Jaguar", 700, 6);
        v2.display(); // Runs A_Car's overridden display()
        v2.start();   // Runs Vehicle.start() because A_Car does not override start()
        System.out.println();

        Vehicle v3 = new Bike("Splendor", 700, false);
        v3.display(); // Runs Vehicle.display() because Bike does not override display()
        v3.start();   // Runs Bike's overridden start()
    }
}
