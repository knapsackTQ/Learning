public class ReverseString {
    public static void main(String[] args) {
        //Reverse a String using a loop and character access.Do not use StringBuilder.reverse() for this exercise
        String Word = "Palindrome";
        String ReverseWord ="" ;
        for (int i = Word.length()-1 ; i>=0 ; i--){
            ReverseWord =  ReverseWord + Word.charAt(i);
        }
        System.out.println("Reverse of " + Word + " is " + ReverseWord);
    
    }
}
