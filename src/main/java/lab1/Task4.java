package lab1;

import java.util.Scanner;

public class Task4 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        double a;

        System.out.print("Enter a: ");

        while (!scan.hasNextDouble()) {
            System.out.println("Error: enter a real number.");
            scan.next();
            System.out.print("Enter a: ");
        }

        a = scan.nextDouble();

        double result = a * a * a * a * a * a * a * a;

        System.out.println("a^8 = " + result);
    }
}