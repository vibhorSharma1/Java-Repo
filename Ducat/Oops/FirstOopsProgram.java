package Oops;

class A{
    void displayA() {
        System.out.println("Display method in class A");
    }
}
class B extends A {
    void displayB() {
        System.out.println("Display method in class B");
    }
}
class C extends B {
    void displayC() {
        System.out.println("Display method in class C");
    }
}

public class FirstOopsProgram {
    void sum(int a, int b) {
        System.out.println("Sum is: " + (a + b));
    }

    void sum(int a, int b, int c) {
        System.out.println("Sum is: " + (a + b + c));
    }
    public static void main(String[] args) {
        C c= new C();
        c.displayA();
        c.displayB();
        c.displayC();
    }
}
