public class TypeConversion {
    // public static void main(String[] args) {
    //     int age=20;
    //     double number2=age;   // Widening Conversion 
    //     System.out.println(age);
    //     System.out.println(number2);

    //     double amount=9999.75;
    //     int amount2=(byte) amount;   // Narrowing Conversion
    //     System.out.println(amount2);   // Find Solution why 15 was printed 
    // }
    class Addition {
        int add(int a,int b){
            return a+b;
        }

        public void main(String[] args) {
            int sum=add(10,20);
            System.out.println(sum);
        }
    }

    //Convert 

    
}
