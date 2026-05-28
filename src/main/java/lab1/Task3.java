package lab1;

import java.util.Scanner;

public class Task3 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        double x1, y1, x2, y2;

        System.out.print("Enter x1 y1 x2 y2: ");

        if (!scan.hasNextDouble()) {
            System.out.println("Error: enter real numbers.");
            scan.next();
            return;
        }
        x1 = scan.nextDouble();

        if (!scan.hasNextDouble()) {
            System.out.println("Error: enter real numbers.");
            scan.next();
            return;
        }
        y1 = scan.nextDouble();

        if (!scan.hasNextDouble()) {
            System.out.println("Error: enter real numbers.");
            scan.next();
            return;
        }
        x2 = scan.nextDouble();

        if (!scan.hasNextDouble()) {
            System.out.println("Error: enter real numbers.");
            scan.next();
            return;
        }
        y2 = scan.nextDouble();

        double d = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));

        System.out.printf("Distance AB = %.4f%n", d);
    }
}