package lab1;

import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n===== LAB 1 : Variant 7 =====");
            System.out.println("1 - Task 1");
            System.out.println("2 - Task 2");
            System.out.println("3 - Task 3");
            System.out.println("4 - Task 4");
            System.out.println("5 - Task 5");
            System.out.println("0 - Exit");
            System.out.print("Enter task number: ");

            if (!scan.hasNextInt()) {
                System.out.println("Error: enter an integer.");
                scan.next();
                continue;
            }

            choice = scan.nextInt();

            if (choice == 1) {
                Task1.run();
            } else if (choice == 2) {
                Task2.run();
            } else if (choice == 3) {
                Task3.run();
            } else if (choice == 4) {
                Task4.run();
            } else if (choice == 5) {
                Task5.run();
            } else if (choice == 0) {
                System.out.println("Program finished.");
                break;
            } else {
                System.out.println("Error: wrong task number.");
            }
        }
    }
}