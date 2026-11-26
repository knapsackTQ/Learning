public class ForLoop {
    public static void main(String[] args) {
        //Write a Program to print number from 1 to 10 
        // for (int i=1 ; i<=10; i++){
        //     System.out.println(i);
        // }

        //Write a Program to print even and odd numbers from 1 to 1000
        for (int i=1; i<=1000 ; i++){
            if (i % 2 == 0){
                System.out.println("Even Numbers are : "+i);
            }
            else {
                System.out.println("Odd Numbers are :"+i);
            }
        }
    }
    
}
