public class StringAnalysis {
    public static void main(String[] args) {
        //Given a string print its length,uppercase version,lowercase version and whether it contains the word " java"
        String word = "Hello Java World";
        System.out.println("Length: " + word.length());
        System.out.println("Uppercase: " + word.toUpperCase());
        System.out.println("Lowercase: " + word.toLowerCase());
        System.out.println("Contains 'java': " + word.contains("java"));
    }
}
