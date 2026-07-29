package main;

import controller.AdminController;
import controller.NGOController;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        NGOController ngoController = new NGOController();
        AdminController adminController = new AdminController();

        while (true) {

            System.out.println("\n==============================");
            System.out.println("      HOPE BRIDGE");
            System.out.println("==============================");
            System.out.println("1. Admin");
            System.out.println("2. NGO");
            System.out.println("3. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    adminController.adminMenu(sc);
                    break;

                case 2:
                    ngoController.ngoMenu(sc);
                    break;

                case 3:
                    System.out.println("Thank You!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}