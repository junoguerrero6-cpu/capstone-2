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
    private void addSandwich(Order order) {
        //displays the bread choices and allows the user to select an option
        System.out.println("""
                                     =============Creating Sandwich============
                                                 Select your bread:
                                     [1] - White                      [3] - Rye
                                     [2] - Wheat                      [4] - Wrap
        
                                                 Enter your choice: 
                     
        """);
        int breadChoice = scanner.nextInt();
        scanner.nextLine();

        Bread bread = null;
        switch (breadChoice) {
            case 1 -> bread = Bread.WHITE;
            case 2 -> bread = Bread.WHEAT;
            case 3 -> bread = Bread.RYE;
            case 4 -> bread = Bread.WRAP;
            default -> System.out.println("Invalid bread choice. Please try again");
        }

        //displays the sandwich size choices and allows the user to select an option
        System.out.println("""
                                             ======== Select your sandwich size =======
                                                           [1] - 4 inch
                                                           [2] - 8 inch
                                                           [3] - 12 inch
                     
                                                        Enter your choice: 
                """);
        int sandwichChoice = scanner.nextInt();
        scanner.nextLine();

        Sandwich customizedSandwich = new Sandwich(bread);
        switch (sandwichChoice) {
            case 1 -> customizedSandwich.setSandwichSize(SandwichSize.FOUR_IN);
            case 2 -> customizedSandwich.setSandwichSize(SandwichSize.EIGHT_IN);
            case 3 -> customizedSandwich.setSandwichSize(SandwichSize.TWELVE_IN);
            default -> System.out.println("Invalid bread choice. Please try again");
        }




}
















}