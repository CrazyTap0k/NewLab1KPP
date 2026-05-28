package lab1;

import java.util.Scanner;

public class Task1 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        double x;

        System.out.print("Enter x: ");

        while (!scan.hasNextDouble()) {
            System.out.println("Error: enter a real number.");
            scan.next();
            System.out.print("Enter x: ");
        }

        x = scan.nextDouble();

        double y = Math.sin(x) + Math.cos(x);

        System.out.printf("Result y = %.4f%n", y);
    }
}