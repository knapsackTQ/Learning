public class Factorial {
    public static void main(String[] args) {
        //Calculate Factorial of non negative integer using loop.Treat 0! as 1
        int num = 5;
        int factorial = 1;  
        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + num + " is: " + factorial);
    }
}
