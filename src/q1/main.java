
package q1;

class Vehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car started.");
    }
}

public class main {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.start();
    }
}
