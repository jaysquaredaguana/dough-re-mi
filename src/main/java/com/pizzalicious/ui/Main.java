package com.pizzalicious.ui;

import com.pizzalicious.util.ReceiptManager;

import java.util.Scanner;

public class Main {
    private static final Scanner read = new Scanner(System.in);
    private static final ReceiptManager receiptManager = new ReceiptManager();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== DOUGH-RE-MI Order Terminal ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");

            String choice = read.nextLine().trim();
            switch (choice) {
                case "1" -> startNewOrder();
                case "0" -> { // Continue running until the user chooses Exit option
                    System.out.println("Thank you for using DOUGH-RE-MI ordering service. Goodbye!");
                    running = false;
                }
                // Reject invalid input without crashing and continue looping home menu
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void startNewOrder() {

    }
}
