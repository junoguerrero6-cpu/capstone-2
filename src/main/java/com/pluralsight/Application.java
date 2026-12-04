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
                    System.out.println("Thank you for using TAKE A BYTE. Goodbye!");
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
        System.out.println("""
                =============Creating Sandwich============
                Select your bread:
                [1] - White      [3] - Rye
                [2] - Wheat      [4] - Wrap
                Enter your choice:
                """);
        Bread bread = switch (readChoice(1, 4)) {
            case 1 -> Bread.WHITE;
            case 2 -> Bread.WHEAT;
            case 3 -> Bread.RYE;
            default -> Bread.WRAP;
        };

        System.out.println("""
                ======== Select your sandwich size =======
                [1] - 4 inch
                [2] - 8 inch
                [3] - 12 inch
                Enter your choice:
                """);
        Sandwich customizedSandwich = new Sandwich(bread);
        customizedSandwich.setSandwichSize(switch (readChoice(1, 3)) {
            case 1 -> SandwichSize.FOUR_IN;
            case 2 -> SandwichSize.EIGHT_IN;
            default -> SandwichSize.TWELVE_IN;
        });

        System.out.println(toppingMenu);
        System.out.println("Select toppings (separate with comma, e.g., Lettuce, Extra meat, Provolone): ");
        String toppingsInput = scanner.nextLine();

        for (String topping : toppingsInput.split(",")) {
            Topping t = isToppingValid(topping.trim());
            if (t != null) {
                customizedSandwich.addTopping(t);
            }
        }

        System.out.println("Would you like your sandwich toasted? (yes/no)");
        System.out.print("Enter your choice: ");
        customizedSandwich.setToasted(scanner.nextLine().trim().equalsIgnoreCase("yes"));

        order.addSandwich(customizedSandwich);
        System.out.println("The sandwich below has been added to your order:\n" + customizedSandwich);
    }

    private int readChoice(int min, int max) {
        while (true) {
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue; // skips a leftover Enter

            try {
                int choice = Integer.parseInt(input);
                if (choice >= min && choice <= max) return choice;
            } catch (NumberFormatException e) {
                // not a number, so fall through to the message
            }
            System.out.println("Please enter a number from " + min + " to " + max + ":");
        }
    }

    private void addDrink(Order order) {
        DrinksMenu.runDrinkMenu(order);

        System.out.println("Drink added.");
    }

    private void addChip(Order order) {
        System.out.println("Add Chips");
        System.out.println("=========");
        scanner.nextLine();

        System.out.println("Choose chips: Regular, Kettle, Tortilla");
        String name = scanner.nextLine();

        Chip chip = new Chip(name); //New chip object

        order.addChip(chip); //Add chip to order

        System.out.println("Chips added.");
    }

    private void checkoutOrder(Order order) {
        System.out.println("Checkout");
        System.out.println("========");

        OrderFileManager OFM = new OrderFileManager();

        int option;
        do {
            OFM.generateReceipt(order); //Generate receipt
            System.out.println("[1] - Confirm");
            System.out.println("[2] - Cancel");
            System.out.print("Enter your option: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    OFM.createReceipt(); //Create receipt
                    System.out.println("Order confirmed.");
                    return;
                case 2:
                    System.out.println("Order cancelled.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        } while (option != 2);

    }

    String toppingMenu = """
            
               ---------------Meats------------------
                - Steak             - Chicken
                - Ham               - Bacon
                - Salami            - Extra Meat
                - Roast Beef
               ---------------Cheese------------------
                - American          - Swiss
                - Provolone         - Extra Cheese
                - Cheddar
                -----------Other Toppings-------------
                - Lettuce           - Cucumbers
                - Peppers           - Pickles
                - Onion             - Guacamole
                - Tomatoes          - Mushrooms
                - Jalapenos
                --------------Sauces------------------
                - Mayo              - Ranch
                - Mustard           - Thousand Islands
                - Ketchup           - Vinaigrette
                ---------------Sides------------------
                - Au Jus            - Sauce
            
            """;

    private Topping isToppingValid(String toppingName) {
        // checks if the toppings entered match the topping options if it does it returns the selected topping
        Topping topping = null;
        List<Topping> toppings = Topping.initializeToppings();
        for (Topping t : toppings) {
            if (t.getName().equalsIgnoreCase(toppingName)) {
                topping = t;
            }
        }
        return topping;
    }
}