package dev.danvega;

import java.util.Scanner;

public class Application {
    private final Scanner scanner;
    private final VendingMachine vendingMachine;
    private boolean running;

    public Application() {
        this.scanner = new Scanner(System.in);
        this.vendingMachine = new VendingMachine();
        this.running = true;
    }

    public static void main(String[] args) {
        Application app = new Application();
        app.run();
    }

    public void run() {
        displayWelcomeBanner();
        mainMenuLoop();
        scanner.close();
    }

    private void displayWelcomeBanner() {
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║     WELCOME TO VENDING MACHINE        ║");
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println();
    }

    private void mainMenuLoop() {
        while (running) {
            displayMenu();
            int choice = getUserChoice();
            processMenuChoice(choice);
        }
    }

    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.getNumber() + ". " + option.getDescription());
        }
        System.out.print("\nEnter your choice: ");
    }

    private int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void processMenuChoice(int choice) {
        MenuOption option = MenuOption.fromNumber(choice);

        if (option == null) {
            System.out.println("Invalid choice. Please try again.");
            return;
        }

        switch (option) {
            case VIEW_PRODUCTS -> viewProducts();
            case INSERT_MONEY -> insertMoney();
            case PURCHASE -> System.out.println("Purchase - Not implemented yet");
            case CHECK_BALANCE -> checkBalance();
            case GET_CHANGE -> System.out.println("Get Change - Not implemented yet");
            case EXIT -> {
                System.out.println("Thank you for using the Vending Machine. Goodbye!");
                running = false;
            }
        }
    }

    private void viewProducts() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    AVAILABLE PRODUCTS                      ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-6s ║ %-20s ║ %-10s ║ %-10s ║%n", "Number", "Product", "Price", "Stock");
        System.out.println("╠════════════════════════════════════════════════════════════╣");

        var slots = vendingMachine.getSlots();
        for (int i = 0; i < slots.size(); i++) {
            Slot slot = slots.get(i);
            Product product = slot.getProduct();
            String stockStatus = slot.isInStock() ? "In Stock" : "Out of Stock";
            System.out.printf("║ %-6d ║ %-20s ║ $%-9.2f ║ %-10s ║%n",
                    (i + 1),
                    product.getDisplayName(),
                    product.getPrice(),
                    stockStatus);
        }

        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    private void insertMoney() {
        System.out.print("Enter amount to insert: $");
        String input = scanner.nextLine().trim();

        try {
            double amount = Double.parseDouble(input);
            if (amount <= 0) {
                System.out.println("Error: Amount must be greater than zero.");
                return;
            }
            vendingMachine.insertMoney(amount);
            System.out.printf("Successfully inserted $%.2f. Current balance: $%.2f%n",
                    amount, vendingMachine.getBalance());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid amount. Please enter a valid number.");
        }
    }

    private void checkBalance() {
        System.out.printf("Your current balance: $%.2f%n", vendingMachine.getBalance());
    }
}
