package Classwork.Day5;

public class TryCatchException {
    public static void main(String[] args) {
    try{    
        int result = 10/0;
        System.out.println(result);
    } catch (ArithmeticException e){
        System.out.println("Cannot divide by zero");
    }
    System.out.println("Program continues...");
    }
}


