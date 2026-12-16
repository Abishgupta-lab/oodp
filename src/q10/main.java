
package q10;

interface Swimable {
    void swim();
}

interface Flyable {
    void fly();
}

class Duck implements Swimable, Flyable {

    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class main {
    public static void main(String[] args) {
        Duck d = new Duck();

        d.swim();
        d.fly();
    }
}
