//Hierarchical Inheritance
package Classwork.Day4;
public class Shape {
    void describe(){
        System.out.println("I am a Shape");
    }
}

class Circle extends Shape{
    void drawCircle(){
        System.out.println("Drawing Circle");
    }
}

class Rectangle extends Shape {
    void drawRectangle(){
        System.out.println("Drawing rectangle");
    }
}
