package com.pluralsight.ui;

import java.util.Scanner;
import com.pluralsight.models.Order;
import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Chips;

public class UserInterface {
    private Scanner scanner;

    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== DELI-cious Custom Shop =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    startNewOrder();
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void startNewOrder() {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            System.out.println("\n===== 🧺 Order Menu =====");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addSandwichToOrder(order);
                    break;
                case "2":
                    addDrinkToOrder(order);
                    break;
                case "3":
                    addChipsToOrder(order);
                    break;
                case "4":
                    checkout(order);
                    ordering = false;
                    break;
                case "0":
                    System.out.println("Order canceled. Returning to home screen...");
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void addSandwichToOrder(Order order) {
        System.out.println("\n--- Build Your Sandwich ---");

        System.out.print("Choose bread type (white, wheat, rye, wrap): ");
        String bread = scanner.nextLine();

        System.out.print("Choose size (4, 8, 12 inches): ");
        int size;
        while (true) {
            String raw = scanner.nextLine().trim();
            try {
                size = Integer.parseInt(raw);
                if (size == 4 || size == 8 || size == 12) break;
                System.out.print("Please enter 4, 8, or 12: ");
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number (4, 8, or 12): ");
            }
        }

        System.out.print("Toasted? (yes/no): ");
        boolean toasted = scanner.nextLine().trim().equalsIgnoreCase("yes");

        Sandwich sandwich = new Sandwich(bread, size, toasted);

        // Meats
        System.out.println("Add meats (steak, ham, salami, roast beef, chicken, bacon). Type 'done' to stop.");
        while (true) {
            System.out.print("Meat: ");
            String meat = scanner.nextLine().trim();
            if (meat.equalsIgnoreCase("done")) break;
            System.out.print("Extra meat? (yes/no): ");
            boolean extra = scanner.nextLine().trim().equalsIgnoreCase("yes");
            sandwich.addMeat(meat, extra);
        }

        // Cheeses
        System.out.println("Add cheeses (american, provolone, cheddar, swiss). Type 'done' to stop.");
        while (true) {
            System.out.print("Cheese: ");
            String cheese = scanner.nextLine().trim();
            if (cheese.equalsIgnoreCase("done")) break;
            System.out.print("Extra cheese? (yes/no): ");
            boolean extra = scanner.nextLine().trim().equalsIgnoreCase("yes");
            sandwich.addCheese(cheese, extra);
        }

        // Regular toppings (included)
        System.out.println("Add regular toppings (lettuce, peppers, onions, tomatoes, jalapeños, cucumbers, pickles, guacamole, mushrooms). Type 'done' to stop.");
        while (true) {
            System.out.print("Topping: ");
            String topping = scanner.nextLine().trim();
            if (topping.equalsIgnoreCase("done")) break;
            sandwich.addRegularTopping(topping);
        }

        // Sauces (included)
        System.out.println("Add sauces (mayo, mustard, ketchup, ranch, thousand island, vinaigrette). Type 'done' to stop.");
        while (true) {
            System.out.print("Sauce: ");
            String sauce = scanner.nextLine().trim();
            if (sauce.equalsIgnoreCase("done")) break;
            sandwich.addSauce(sauce);
        }

        order.addSandwich(sandwich);
        System.out.println("✅ Sandwich added to order!");
    }


    private void addDrinkToOrder(Order order) {
        System.out.println("\n--- Add a Drink ---");
        System.out.print("Enter size (Small, Medium, Large): ");
        String size = scanner.nextLine();
        System.out.print("Enter flavor (e.g., Coke, Sprite): ");
        String flavor = scanner.nextLine();

        Drink drink = new Drink(size, flavor);
        order.addDrink(drink);
        System.out.println("✅ Drink added!");
    }

    private void addChipsToOrder(Order order) {
        System.out.println("\n--- Add Chips ---");
        System.out.print("Enter chip type (e.g., Doritos, Lays): ");
        String type = scanner.nextLine();

        Chips chips = new Chips(type);
        order.addChips(chips);
        System.out.println("✅ Chips added!");
    }

    private void checkout(Order order) {
        System.out.println("\n--- Checkout ---");
        System.out.println(order.getOrderSummary());
        System.out.print("Confirm order? (yes/no): ");

        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("yes")) {
            com.pluralsight.util.ReceiptWriter.saveReceipt(order);
        } else {
            System.out.println("Order not saved. Returning to menu...");
        }
    }
    // Reusable “pick from menu until done” helper
    private java.util.List<String> promptMultiChoice(String title, String[] options) {
        java.util.List<String> picks = new java.util.ArrayList<>();
        while (true) {
            System.out.println("\n" + title);
            for (int i = 0; i < options.length; i++) {
                System.out.printf("%d) %s%n", i + 1, options[i]);
            }
            System.out.println("0) Done");
            System.out.print("Choose a number: ");
            String raw = scanner.nextLine().trim();

            int choice;
            try {
                choice = Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            if (choice == 0) break;
            if (choice < 0 || choice > options.length) {
                System.out.println("Out of range. Try again.");
                continue;
            }

            String pick = options[choice - 1];
            picks.add(pick);
            System.out.println("Added: " + pick);
        }
        return picks;
    }

    private boolean yesNo(String prompt) {
        System.out.print(prompt + " (yes/no): ");
        String ans = scanner.nextLine().trim().toLowerCase();
        return ans.startsWith("y");
    }

}


