package Homework.Day6;

// Create an enum for order status and print all values.
enum OrderStatus {
    PENDING,
    PROCESSING,
    SHIPPED,
    DELIVERED,
    CANCELLED
}

public class OrderStatusDemo {
    public static void main(String[] args) {
        System.out.println("All Available Order Statuses:");

        // values() returns an array of all enum constants
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println("- " + status);
        }
    }
}