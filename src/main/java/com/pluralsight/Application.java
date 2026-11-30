package com.pluralsight;

import java.util.List;
import java.util.Scanner;

public class Application {
    public Scanner scanner = new Scanner(System.in);

    public void homeScreen() {
        int option;

        do {
            //Display Home screen
            displayHomeScreen();
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    orderScreen();
                    break;
                case 0:
                    System.out.println("Thank you for using TAKE A BYTE Deli. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        } while (option != 0);

    }

    private void displayHomeScreen() { //Display Home screen options
        System.out.println(""" 
                                         ====================Menu Options=====================
                                                           [1] - New Order
                                                           [0] - Exit
                                                          Enter your option: 
                """);
    }
    private void orderScreen() {
        // Create new order object
        Order order = new Order();
        int option;

        do {
            //Display order screen options
            displayOrderScreen();
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    addSandwich(order);
                    break;
                case 2:
                    addDrink(order);
                    break;
                case 3:
                    addChip(order);
                    break;
                case 4:
                    checkoutOrder(order);
                    break;
                case 0:
                    System.out.println("Order cancelled.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        } while (option != 4);
    }
    private void displayOrderScreen() {
        System.out.println("""
                 
                                 ====================Order Screen=====================
                                                  [1] - Add Sandwich
                                                  [2] - Add Drink
                                                  [3] - Add Chip
                                                  [4] - Checkout
                                                  [0] - Cancel Order
                                                 Enter your option:
        """);
    }
















}