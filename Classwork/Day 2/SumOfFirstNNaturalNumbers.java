public class SumOfFirstNNaturalNumbers {
    public static void main(String[] args) {
        //Use a Loop to calculate sum from 1 to N
        int N = 10;
        int sum = 0;    
        for (int i = 1; i <= N; i++) {
            sum += i;
        }
        System.out.println("Sum of first " + N + " natural numbers is: " + sum);
    }
}
