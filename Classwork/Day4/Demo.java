package Classwork.Day4;
public class Demo {
    public static void main(String[] args) {
        int res = 0;
        Demo2 obj = new Demo2();
        res = obj.num3;
        Demo1 obj2 = new Demo1();
        int res2 = 0;
        res2 = obj2.num1;
    }
}

class Demo1{
    int num1 = 10;
    int num2 = 20;

    void display(){
        System.out.println("inside display");
    }

    void fun(){
        System.out.println("inside fun");
    }
}

class Demo2{
    int num3 = 10;
    int num2 = 20;
    
    void display(){
        System.out.println("inside display");
    }

    void fun(){
        System.out.println("inside fun");
    }
}
