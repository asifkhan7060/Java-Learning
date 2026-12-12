package B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism.B_ChildClass;

import B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism.A_ParentClass.Vehicle;

public class Bike extends Vehicle {

    private boolean hasCarrier; // Child-specific property

    public Bike(String brand, int speed, boolean hasCarrier) {
        super(brand, speed); // 2nd preference
        this.hasCarrier = hasCarrier;

        // 1st preference
        System.out.println("First I Am Boss :- Bike -> Brand: " + getBrand() + ", Speed: " + getSpeed() + " km/hr, Carrier: " + hasCarrier);
    }

    // Overrides Vehicle.start()
    @Override
    public void start() {
        System.out.println("Starting Bike...");
    }

    public boolean isHasCarrier() {
        return hasCarrier;
    }

    public void setHasCarrier(boolean hasCarrier) {
        this.hasCarrier = hasCarrier;
    }
}
