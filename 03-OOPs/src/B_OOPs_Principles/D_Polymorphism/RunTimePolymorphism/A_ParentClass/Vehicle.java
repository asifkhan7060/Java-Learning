package B_OOPs_Principles.D_Polymorphism.RunTimePolymorphism.A_ParentClass;

/**
 * Run-Time Polymorphism (Method Overriding):
 * Child classes provide their own implementation of a parent method
 * with the exact same name and parameter list (requires inheritance).
 * Java picks which version to run at runtime based on the actual object.
 */

public class Vehicle {

    private String brand;
    private int speed;

    // Child classes must call super(brand, speed) to initialize these fields
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    // Methods meant to be overridden by child classes
    public void display() {
        System.out.println("Vehicle -> Brand: " + brand + ", Speed: " + speed);
    }

    public void start() {
        System.out.println("Vehicle started...");
    }
}
