package Homework.Day6;

// Use a static block to initialize a configuration message.
public class StaticBlockConfig {
    static String configMessage;

    // Runs once automatically when the class is loaded into memory
    static {
        configMessage = "System Configuration Loaded: Environment = PRODUCTION";
        System.out.println("Inside static block...");
    }

    public static void main(String[] args) {
        System.out.println("Inside main method...");
        System.out.println(configMessage);
    }
}