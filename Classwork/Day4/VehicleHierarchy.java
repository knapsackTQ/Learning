// Create a Vehicle parent class with brand and speed. Extend it with Car and Bike classes.
package Classwork.Day4;
public class VehicleHierarchy {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180);
        Bike bike = new Bike("Yamaha", 120);

        car.displayDetails();
        car.openTrunk();

        System.out.println();

        bike.displayDetails();
        bike.performWheelie();
    }
}

class Vehicle {
    private String brand;
    private int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    public Car(String brand, int speed) {
        super(brand, speed);
    }

    public void openTrunk() {
        System.out.println("The car trunk is open.");
    }
}

class Bike extends Vehicle {
    public Bike(String brand, int speed) {
        super(brand, speed);
    }

    public void performWheelie() {
        System.out.println("The bike performs a wheelie.");
    }
}
