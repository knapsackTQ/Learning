public class ConvertDistances {
    public static void main(String[] args) {
        //Write a program to convert kilometres into metres and centimetres
        float kilometres = 5;
        float metres = kilometres * 1000;       
        float centimetres = kilometres * 100000;
        System.out.println("Distance in metres: " + metres);
        System.out.println("Distance in centimetres: " + centimetres);
    }
    
}
