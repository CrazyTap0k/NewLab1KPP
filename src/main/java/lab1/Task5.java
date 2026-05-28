package lab1;

import java.util.Scanner;

public class Task5 {
    public static void run() {
        Scanner scan = new Scanner(System.in);
        int n;

        System.out.print("Enter integer N: ");

        while (!scan.hasNextInt()) {
            System.out.println("Error: enter an integer.");
            scan.next();
            System.out.print("Enter integer N: ");
        }

        n = scan.nextInt();
        n = Math.abs(n);

        int max = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit > max) {
                max = digit;
            }

            n = n / 10;
        }

        System.out.println("Max digit = " + max);
    }
}