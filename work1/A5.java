package work1;

import java.util.Scanner;

public class A5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of one side:");
        double side = sc.nextDouble();

        double area = side * side;

        System.out.println("Area of Square = " + area);

        sc.close();
    }
}