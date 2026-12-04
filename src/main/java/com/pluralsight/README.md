# TAKE-A-BYTE

## Description

This Java project allows the user to create an order from a Deli Shop called TAKE-A-BYTE Sandwiches.

Each order can contain the following options:

- Sandwiches
- Drinks
- Chips
- Checkout
- Cancel order

Each order receipt is saved into seperate files in a Receipts folder with the following file name:
- yyyyMMdd-hhmmss.txt -> 20230329-121523.txt

## Features

There are three (3) screens in the application:

- Home screen
- Order Screen
- Checkout Screen

## Home Screen

Will display the options below:
- Create a new order
- Exit the application

## Order Screen

The order screen will display multiple menu options for the user to add to their order.

### Add a Sandwich
- The user has to select option "1" it will prompt the user to create a sandwich of their chooising with multiple options.
    - Bread Selection :
        - White, Wheat, Rye, Wrap
    - Size Selection :
        - 4 inches, 8 inches, 12 inches
    - Topping selctions :
        -  meats, cheeses, and sauces.

### Add a Drink
- The user has to select option "3" it will prompt the user to select a drink of their choosing with multiple options with flavors included..
    - Drink Type :
        - Water, Soda, Juice
    - Size Selection :
        - Small, Medium, Large

### Add Chip
- The user has to select option "3" it will prompt the user to select a chip flavor of their chooising
    - Kettle, Tortilla, Regular

### Checkout
- Once the user is done ordering, option "4" will allow them to checkout.
  #### Checkout Screen
    - The user will have the option to confirm their order or cancel the order.
        - Confirming the order allows the user to see their order in detail and creates a receipt which is then saved to the Receipts folder.
        - Cancelling the order allows the user to return back to the home screen where they can create another order or exit the application.

## Future Improvements

The next phase of TAKE-A-BYTE will focus on reliability first, followed by new features.

### Reliability and Usability
- Validate input on all menus so that unexpected entries no longer crash the application
- Record the selected chip type on the receipt
- Accept drink names regardless of capitalization
- Notify users when a drink or topping cannot be found
- Format prices with two decimal places and list sides separately on receipts

### New Features
- Allow customers to edit or remove items before checkout
- Offer customizable signature sandwiches
- Replace the console menus with a graphical user interface

