package Classwork.Day4;

public class Overriding {
    public static void main(String[] args) {
        OverrideDerived obj = new OverrideDerived();
        obj.display();
    }
}

class OverrideBase {
    void display() {
        System.out.println("Inside base display");
    }
}

class OverrideDerived extends OverrideBase {
    @Override
    void display() {
        System.out.println("inside derived display");
    }
}
