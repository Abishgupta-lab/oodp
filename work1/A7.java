package work1;

import java.util.Scanner;

public class A7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Principal Amount:");
        double principal = sc.nextDouble();

        System.out.println("Enter Rate of Interest:");
        double rate = sc.nextDouble();

        System.out.println("Enter Time Period:");
        double time = sc.nextDouble();

        double interest = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + interest);

        sc.close();
    }
}