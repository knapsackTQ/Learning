public class MenuUsingSwitch {
    public static void main(String[] args) {
        //Create a menu with options 1-4 for addition,subtraction,multiplication and division Use switch to perfoem selected operation
        int option = 2;
        int num1 = 10;  
        int num2 = 5;
        switch (option) {
            case 1:
                System.out.println("Addition: " + (num1 + num2));
                break;
            case 2:
                System.out.println("Subtraction: " + (num1 - num2));
                break;
            case 3:
                System.out.println("Multiplication: " + (num1 * num2));
                break;
            case 4:
                System.out.println("Division: " + (num1 / num2));
                break;
            default:
                System.out.println("Invalid Option");
                break;
        }
    }
}
