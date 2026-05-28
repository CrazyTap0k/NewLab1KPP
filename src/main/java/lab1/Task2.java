package lab1;

import java.util.Scanner;

public class Task2 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        double a, b;

        System.out.print("Enter side a: ");
        while (!scan.hasNextDouble()) {
            System.out.println("Error: enter a real number.");
            scan.next();
            System.out.print("Enter side a: ");
        }
        a = scan.nextDouble();

        System.out.print("Enter side b: ");
        while (!scan.hasNextDouble()) {
            System.out.println("Error: enter a real number.");
            scan.next();
            System.out.print("Enter side b: ");
        }
        b = scan.nextDouble();

        if (a <= 0 || b <= 0) {
            System.out.println("Error: sides must be positive.");
            return;
        }

        double area = a * b;

        System.out.printf("Rectangle area = %.4f%n", area);
    }
}