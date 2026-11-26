public class VowelAndConsonant {
    public static void main(String[] args) {
        //Count Vowels and Consonants in a String Ignore Spaces and non-letter characters
        String Word = "Tanishq";
        int Vowelcount = 0;
        int Consonantcount = 0;
        for (int i=0;i< Word.length();i++){
            char ch = Word.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
                Vowelcount++;
            }
            if (Character.isLetter(ch) && !(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')){
                Consonantcount++;
            }
        }
        System.out.println("VowelCount: " + Vowelcount + " ConsonantCount: " + Consonantcount);
    }
}
