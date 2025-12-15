package com.reservation;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Online Reservation System =====");
        System.out.print("Enter Username: ");
        String user = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (Login.login(user, pass)) {
            System.out.println("✅ Login Successful!");

            int choice = 0;
            do {
                System.out.println("\n===== Menu =====");
                System.out.println("1. Reservation");
                System.out.println("2. Cancellation");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                if (sc.hasNextInt()) {
                    choice = sc.nextInt();
                    sc.nextLine(); // clear newline
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.nextLine();
                    continue;
                }

                switch (choice) {
                    case 1:
                        Reservation.reserveTicket(sc);
                        break;
                    case 2:
                        Cancellation.cancelTicket(sc);
                        break;
                    case 3:
                        System.out.println("Exiting... Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } while (choice != 3);
        } else {
            System.out.println("Login Failed. Exiting...");
        }

        sc.close();
    }
}

