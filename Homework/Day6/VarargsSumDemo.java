package Homework.Day6;

// Write a varargs method that returns the sum of any number of integers.
public class VarargsSumDemo {
    // 'int... numbers' accepts 0, 1, or many int arguments as an array
    public static int calculateSum(int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Sum of 2 numbers: " + calculateSum(10, 20));
        System.out.println("Sum of 4 numbers: " + calculateSum(5, 15, 25, 35));
        System.out.println("Sum of 0 numbers: " + calculateSum());
    }
}