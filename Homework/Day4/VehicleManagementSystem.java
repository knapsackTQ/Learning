//Create Vehicle with brand and speed. 
// Derive Car with seats and Bike with engineCC.
//  Override displayDetails() in both child classes and display common and specialized details.
package Homework.Day4;
public class VehicleManagementSystem {
    public static void main(String[] args) {
        // Create a Vehicle
        Vehicle vehicle = new Vehicle("Toyota", 120);
        vehicle.displayDetails();

        // Create a Car
        Car car = new Car("Honda", 100, 5);
        car.displayDetails();

        // Create a Bike
        Bike bike = new Bike("Yamaha", 80, 150);
        bike.displayDetails();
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
        System.out.println("Brand: " + brand + ", Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    private int seats;

    public Car(String brand, int speed, int seats) {
        super(brand, speed);
        this.seats = seats;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Seats: " + seats);
    }
}

class Bike extends Vehicle {
    private int engineCC;

    public Bike(String brand, int speed, int engineCC) {
        super(brand, speed);
        this.engineCC = engineCC;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Engine CC: " + engineCC);
    }
}
