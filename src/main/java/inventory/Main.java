package inventory;

import java.util.Scanner;

public class Main {

    private static InventoryManager manager;
    private static Scanner scanner;

    public static void main(String[] args) {

        manager = new InventoryManager();
        scanner = new Scanner(System.in);

        System.out.println("Welcome to Inventory Management System!");

        loadSampleData(); // Optional sample data

        boolean running = true;

        while (running) {
            showMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    manager.viewInventory();
                    break;
                case 3:
                    sellProduct();
                    break;
                case 4:
                    addStock();
                    break;
                case 5:
                    manager.viewStatistics();
                    break;
                case 6:
                    System.out.println("Exiting application. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    /**
     * Load sample data for quick testing
     */
    private static void loadSampleData() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 10);
        manager.addProduct("B002", "Design Patterns", "BOOK", 35.50, 8);
        manager.addProduct("E001", "Laptop", "ELECTRONICS", 999.99, 5);
        manager.addProduct("E002", "Mouse", "ELECTRONICS", 25.99, 15);

        System.out.println("Sample data loaded.\n");
    }

    /**
     * Show Menu Options
     */
    private static void showMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Add Product");
        System.out.println("2. View Inventory");
        System.out.println("3. Sell Product");
        System.out.println("4. Add Stock");
        System.out.println("5. View Statistics");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    /**
     * Get user choice with validation
     */
    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a number.");
            return 0;
        }
    }

    /**
     * Add a new product
     */
    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Product Type (BOOK/ELECTRONICS): ");
        String type = scanner.nextLine();

        System.out.print("Enter Price: ");
        double price = getDoubleInput();

        System.out.print("Enter Quantity: ");
        int quantity = getIntInput();

        manager.addProduct(id, name, type, price, quantity);
    }

    /**
     * Sell a product
     */
    private static void sellProduct() {
        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Quantity to Sell: ");
        int quantity = getIntInput();

        System.out.print("Enter Discount Type (STUDENT/BULK/NONE): ");
        String discountType = scanner.nextLine();

        manager.sellProduct(id, quantity, discountType);
    }

    /**
     * Add stock to a product
     */
    private static void addStock() {
        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Quantity to Add: ");
        int quantity = getIntInput();

        manager.addStock(id, quantity);
    }

    // Helper method for integer input
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }

    // Helper method for double input
    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }
}
