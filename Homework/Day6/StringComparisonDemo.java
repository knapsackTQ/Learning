package Homework.Day6;

// Compare two String objects using == and equals() and explain the difference.
public class StringComparisonDemo {
    public static void main(String[] args) {
        String s1 = new String("Java");
        String s2 = new String("Java");

        // '==' compares memory addresses (references)
        System.out.println("Using == : " + (s1 == s2)); // false (two separate objects in heap)

        // 'equals()' compares actual text content
        System.out.println("Using equals() : " + s1.equals(s2)); // true (both contain "Java")

        /*
         * Difference:
         * 1. '==' checks if both reference variables point to the exact same object in memory.
         * 2. 'equals()' checks if the characters inside both String objects are identical.
         */
    }
}