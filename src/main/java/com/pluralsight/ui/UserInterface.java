package com.pluralsight.ui;

import com.pluralsight.menu.*;
import com.pluralsight.order.Order;
import com.pluralsight.receipt.ReceiptManager;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private Order order;

    /**
     * Creates the user interface with a console scanner.
     */
    public UserInterface() {
       scanner = new Scanner(System.in);
        order = new Order();
    }
    /**
     * Starts the application Home Screen loop until the user exits.
     */
    public void start() {

        boolean running = true;

        while (running) {

            displayHomeMenu();
            int choice = readInt("Select: ");

            switch (choice) {
                case 1:
                    runOrderScreen();
                    break;
                case 0:
                    System.out.println("Thank you for visiting Bro's Pizza!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    /**
     * Displays the Home Screen menu.
     */
    private void displayHomeMenu() {
        System.out.println("\n===== Bro's Pizza =====");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
    }

    /**
     * Runs the Order Screen loop for a new customer order.
     */
    private void runOrderScreen() {

        order = new Order();
        boolean ordering = true;

        while (ordering) {

            displayOrderItems();
            displayOrderMenu();
            int choice = readInt("Select: ");

            switch (choice) {

                case 1:
                    order.addItem(createPizza());
                    break;

                case 2:
                    order.addItem(createDrink());
                    break;

                case 3:
                    order.addItem(createGarlicKnots());
                    break;

                case 4:
                    if (checkout()) {
                        ordering = false;
                    }
                    break;

                case 0:
                    System.out.println("Order canceled.");
                    ordering = false;
                    break;

                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    /**
     * Displays the Order Screen options.
     */
    private void displayOrderMenu() {

        System.out.println("\n===== ORDER SCREEN =====");
        System.out.println("1) Add Pizza");
        System.out.println("2) Add Drink");
        System.out.println("3) Add Garlic Knots");
        System.out.println("4) Checkout");
        System.out.println("0) Cancel Order");
    }

    /**
     * Displays current items in the order (most recently added last).
     */
    private void displayOrderItems() {

        System.out.println("\n----- Current Order -----");
        if (order.getItems().isEmpty()) {
            System.out.println("No items added yet.");
            return;
        }

        for (MenuItem item : order.getItems()) {
            System.out.printf("%s - $%.2f%n",
                    item.getDescription(),
                    item.getPrice());
        }
        System.out.printf("Total: $%.2f%n", order.calculateTotal());
    }

    /**
     * Walks the user through customizing a pizza.
     *
     * @return The created pizza.
     */
    private Pizza createPizza() {

        System.out.println("\nSelect your crust:");
        System.out.println("1) Thin");
        System.out.println("2) Regular");
        System.out.println("3) Thick");
        System.out.println("4) Cauliflower");

        int crustChoice = readInt("Select: ");
        CrustType crust;

        switch (crustChoice) {
            case 1:
                crust = CrustType.THIN;
                break;
            case 2:
                crust = CrustType.REGULAR;
                break;
            case 3:
                crust = CrustType.THICK;
                break;
            case 4:
                crust = CrustType.CAULIFLOWER;
                break;
            default:
                System.out.println("Invalid choice, defaulting to Regular.");
                crust = CrustType.REGULAR;
                break;
        }

        System.out.println("\nPizza size:");
        System.out.println("1) Personal 8\" ($8.50)");
        System.out.println("2) Medium 12\" ($12.00)");
        System.out.println("3) Large 16\" ($16.50)");

        int sizeChoice = readInt("Select: ");
        PizzaSize size;

        switch (sizeChoice) {
            case 1:
                size = PizzaSize.SMALL;
                break;
            case 2:
                size = PizzaSize.MEDIUM;
                break;
            case 3:
                size = PizzaSize.LARGE;
                break;
            default:
                System.out.println("Invalid choice, defaulting to Medium.");
                size = PizzaSize.MEDIUM;
                break;
        }

        System.out.print("\nWould you like the pizza with stuffed crust? (y/n): ");
        boolean stuffed = scanner.nextLine().trim().equalsIgnoreCase("y");

        Pizza pizza = new Pizza(size, crust, stuffed);

        addToppings(pizza, "Meat", ToppingCategory.MEAT,
                new String[]{"Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"});

        addToppings(pizza, "Cheese", ToppingCategory.CHEESE,
                new String[]{"Mozzarella", "Parmesan", "Ricotta", "Goat Cheese", "Feta"});

        addToppings(pizza, "Other Toppings", ToppingCategory.REGULAR,
                new String[]{"Onions", "Mushrooms", "Bell Peppers", "Olives", "Tomatoes", "Spinach", "Basil", "Pineapple", "Anchovies"});

        addExtras(pizza, "Select sauces",
                new String[]{"Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo", "Olive Oil"}, true);

        addExtras(pizza, "Select sides",
                new String[]{"Red Pepper", "Parmesan"}, false);

        return pizza;
    }

    /**
     * Prompts the user to add toppings and optional extra portions for a category.
     *
     * @param pizza The pizza being customized.
     * @param label Category title shown to the user.
     * @param category Topping category.
     * @param options Available topping names.
     */
    private void addToppings(Pizza pizza, String label, ToppingCategory category, String[] options) {

        boolean adding = true;
        while (adding) {
            System.out.println("\n" + label + ":");
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("0) Done");

            int choice = readInt("Select: ");
            if (choice == 0) {
                adding = false;
            } else if (choice >= 1 && choice <= options.length) {
                String name = options[choice - 1];
                pizza.addTopping(new Topping(name, category));

                System.out.print("Add extra " + name + "? (y/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                    pizza.addExtraTopping(new Topping(name, category));
                }
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    /**
     * Prompts the user to add sauces or sides to the pizza.
     *
     * @param pizza The pizza being customized.
     * @param label Menu title shown to the user.
     * @param options Available option names.
     * @param isSauce True for sauces, false for sides.
     */
    private void addExtras(Pizza pizza, String label, String[] options, boolean isSauce) {

        boolean adding = true;
        while (adding) {
            System.out.println("\n" + label + ":");
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("0) Done");

            int choice = readInt("Select: ");
            if (choice == 0) {
                adding = false;
            } else if (choice >= 1 && choice <= options.length) {
                if (isSauce) {
                    pizza.addSauce(options[choice - 1]);
                } else {
                    pizza.addSide(options[choice - 1]);
                }
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    /**
     * Prompts the user to create a drink.
     *
     * @return The created drink.
     */
    private Drink createDrink() {

        System.out.println("\nDrink Size");
        System.out.println("1) Small ($2.00)");
        System.out.println("2) Medium ($2.50)");
        System.out.println("3) Large ($3.00)");

        int choice = readInt("Select: ");
        DrinkSize size;

        switch (choice) {
            case 1:
                size = DrinkSize.SMALL;
                break;
            case 2:
                size = DrinkSize.MEDIUM;
                break;
            case 3:
                size = DrinkSize.LARGE;
                break;
            default:
                System.out.println("Invalid choice, defaulting to Medium.");
                size = DrinkSize.MEDIUM;
                break;
        }
        String flavor;
        while (true) {
            System.out.print("Enter flavor: ");
            flavor = scanner.nextLine().trim();
            if (!flavor.isBlank()) {
                break;
            }
            System.out.println("Flavor cannot be blank.");
        }
        return new Drink(size, flavor);
    }

    /**
     * Prompts the user to create a garlic knots item.
     *
     * @return The created garlic knots order.
     */
    private GarlicKnots createGarlicKnots() {

        int quantity = readInt("Quantity ($1.50 each): ");
        if (quantity <= 0) {
            System.out.println("Quantity must be at least 1, defaulting to 1.");
            quantity = 1;
        }
        return new GarlicKnots(quantity);
    }

    /**
     * Displays order details and handles checkout confirmation or cancellation.
     *
     * @return true if the order finishes and returns to the Home Screen, false otherwise.
     */
    private boolean checkout() {

        if (!order.isValidForCheckout()) {
            System.out.println("\nOrder must contain at least a pizza, drink, or garlic knots to checkout.");
            return false;
        }

        BigDecimal subtotal = order.calculateTotal().setScale(2, RoundingMode.HALF_UP);
        BigDecimal forty = new BigDecimal("40.00");
        BigDecimal sixty = new BigDecimal("60.00");

        order.setDiscount(total -> {
            BigDecimal base = total.setScale(2, RoundingMode.HALF_UP);
            if (base.compareTo(sixty) >= 0) {
                return base.multiply(new BigDecimal("0.85"))
                        .max(BigDecimal.ZERO)
                        .setScale(2, RoundingMode.HALF_UP);
            }
            if (base.compareTo(forty) > 0 && base.compareTo(sixty) < 0) {
                return base.multiply(new BigDecimal("0.90"))
                        .max(BigDecimal.ZERO)
                        .setScale(2, RoundingMode.HALF_UP);
            }
            return base;
        });

        if (subtotal.compareTo(sixty) >= 0) {
            System.out.println("\n15% discount applied (order $60.00 or more).");
        } else if (subtotal.compareTo(forty) > 0 && subtotal.compareTo(sixty) < 0) {
            System.out.println("\n10% discount applied (order between $40.00 and $60.00).");
        }

        System.out.println();
        System.out.println(order.getReceipt());
        System.out.println("\n1) Confirm");
        System.out.println("0) Cancel");

        int choice = readInt("Select: ");
        if (choice == 1) {
            ReceiptManager.saveReceipt(order);
            System.out.println("\nReceipt Saved.");
            return true;
        } else {
            System.out.println("Returning to order...");
            return false;
        }
    }

    /**
     * Safely reads an integer from console input.
     *
     * @param prompt Prompt shown to the user.
     * @return Parsed integer value.
     */
    private int readInt(String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
