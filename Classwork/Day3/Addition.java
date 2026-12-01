package Classwork.Day3;
public class Addition {
    public static void main(String[] args) {
        int sum = 0;
        Arithmetic obj = new Arithmetic(30,40);
        sum = obj.addition(10,20);
        System.out.println("Addition of Two numbers is :"+sum);
    }
}   

class Arithmetic{
    int multiply=1;
    Arithmetic(){
        System.out.println("Inside Default Constructor");
    }
    Arithmetic(int x,int y){
        System.out.println("Inside parameterised constructor");
    }
    static int addition (int a, int b){
        return a+b;
    }
}

