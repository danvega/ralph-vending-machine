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
            case VIEW_PRODUCTS -> System.out.println("View Products - Not implemented yet");
            case INSERT_MONEY -> System.out.println("Insert Money - Not implemented yet");
            case PURCHASE -> System.out.println("Purchase - Not implemented yet");
            case CHECK_BALANCE -> System.out.println("Check Balance - Not implemented yet");
            case GET_CHANGE -> System.out.println("Get Change - Not implemented yet");
            case EXIT -> {
                System.out.println("Thank you for using the Vending Machine. Goodbye!");
                running = false;
            }
        }
    }
}
