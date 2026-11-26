public class SearchElement {
    public static void main(String[] args) {
        //Search for a target value in an array using a loop print whether if it was found and its index if found
        int[] arr = {1, 2, 3, 4, 5};
        int target = 3;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Found value: " + target + " at index: " + i);
                return;
            }
        }
        System.out.println("Not found");
    }
}