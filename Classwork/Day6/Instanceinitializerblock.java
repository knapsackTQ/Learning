package Classwork.Day6;
public class Instanceinitializerblock {
     public static void main(String[] args) {
        System.out.println("Main starts");
        new Demo();
    }
    
}

class Demo {
    static {
        System.out.println("1.Static block");
    }
    {
        System.out.println("1.Constructor");
    }

   
}
