class A {
    public void meth1() {
    System.out.println("I am method 1 of Class A");
    }
}
class B extends A {
    public void meth1() {
        System.out.println("I am method 1 of Class B");
    }
}
public class override extends B {
    public static void main(String args[]) {
        A a = new A();
        a.meth1();

        B b = new B();
        // b.meth2();
        b.meth1();
    }
}