package Homework.Day6;

// Demonstrate static block, instance block and constructor execution order.
public class ExecutionOrderDemo {
    // 1. Runs first (only once when class loads)
    static {
        System.out.println("1. Static block executed");
    }

    // 2. Runs second (every time an object is created, before constructor)
    {
        System.out.println("2. Instance initializer block executed");
    }

    // 3. Runs third (every time an object is created)
    public ExecutionOrderDemo() {
        System.out.println("3. Constructor executed");
    }

    public static void main(String[] args) {
        System.out.println("--- Creating First Object ---");
        ExecutionOrderDemo obj1 = new ExecutionOrderDemo();

        System.out.println("\n--- Creating Second Object ---");
        ExecutionOrderDemo obj2 = new ExecutionOrderDemo();
    }
}