
package q12;

interface A {
    default void show() {
        System.out.println("This is interface A.");
    }
}

interface B {
    default void show() {
        System.out.println("This is interface B.");
    }
}

class C implements A, B {

    public void show() {
        A.super.show();
        B.super.show();

        System.out.println("Conflict resolved in class C.");
    }
}

public class main {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}
