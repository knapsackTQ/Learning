public class CompareAges {
    //program that compares two ages and displays boolean results
    public static void main(String[] args) {
        int age1 = 25;
        int age2 = 30;

        boolean isAge1Greater = age1 > age2;
        boolean isAge1Less = age1 < age2;
        boolean isAge1Equal = age1 == age2;

        System.out.println("Is Age 1 greater than Age 2? " + isAge1Greater);
        System.out.println("Is Age 1 less than Age 2? " + isAge1Less);
        System.out.println("Is Age 1 equal to Age 2? " + isAge1Equal);
    }
    
}
