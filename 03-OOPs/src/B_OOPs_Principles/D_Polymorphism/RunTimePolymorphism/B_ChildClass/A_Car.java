package B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism.B_ChildClass;

import B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism.A_ParentClass.Vehicle;

public class A_Car extends Vehicle {

    private final int doors; // Child-specific property

    public A_Car(String brand, int speed, int doors) {
        // Must call parent's parameterized constructor first (brand & speed are private in Vehicle)
        super(brand, speed);
        this.doors = doors;
    }

    // Overrides Vehicle.display() to provide Car-specific output
    // Note: private parent methods cannot be inherited, accessed, or overridden
    @Override
    public void display() {
        super.display(); // Calls parent's display() first
        System.out.println("Car -> Brand: " + getBrand() + ", Speed: " + getSpeed() + ", Doors: " + doors);
    }
}
