public class MinMaxArray {
    public static void main(String[] args) {
        //Find and print smallest and largest elements in integer array
        int[] numbers = {10, 20, 5, 40, 15};
        int min = numbers[0];
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Smallest element: " + min);
        System.out.println("Largest element: " + max);
    }
}
