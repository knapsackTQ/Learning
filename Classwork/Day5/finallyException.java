package Classwork.Day5;

public class finallyException {
    public static void main(String[] args) {
        try{
            System.out.println("Opening Operation");
            int answer = 10/2;
            System.out.println(answer);
        } catch(ArithmeticException e){
            System.out.println("Calculate failed");
        } finally {
            System.out.println("Cleanup step");
        }
    }
}
