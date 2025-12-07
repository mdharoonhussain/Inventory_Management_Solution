package inventory;

import java.util.*;

public class InventoryManager {

    // Store products by ID
    private Map<String, Product> products;

    // Constructor
    public InventoryManager() {
        this.products = new HashMap<>();
    }

    // Add a product using the Factory pattern
    public void addProduct(String id, String name, String type, double price, int quantity) {
        try {
            Product product = ProductFactory.createProduct(id, name, type, price, quantity);
            products.put(id, product);
            System.out.println("Product added successfully: " + product);
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }

    // Sell a product with discount using Strategy pattern
    public void sellProduct(String id, int quantity, String discountType) {
        Product product = products.get(id);

        if (product == null) {
            System.out.println("Product not found: " + id);
            return;
        }

        if (!product.isInStock() || product.getQuantity() < quantity) {
            System.out.println("Insufficient stock for product: " + id);
            return;
        }

        // Calculate discount
        DiscountCalculator.DiscountResult discount =
                DiscountCalculator.calculateDiscount(product, quantity, discountType);

        // Calculate prices
        double originalTotal = product.getPrice() * quantity;
        double finalTotal = originalTotal - discount.getDiscountAmount();

        // Update inventory
        product.sell(quantity);

        // Display sale summary
        System.out.println("\nSale completed:");
        System.out.println("Product: " + product.getName());
        System.out.println("Quantity: " + quantity);
        System.out.printf("Original Price: $%.2f%n", originalTotal);
        System.out.printf("Discount: $%.2f (%s)%n", discount.getDiscountAmount(), discount.getDescription());
        System.out.printf("Final Price: $%.2f%n", finalTotal);
    }

    // Add stock to an existing product
    public void addStock(String id, int quantity) {
        Product product = products.get(id);

        if (product == null) {
            System.out.println("Product not found: " + id);
            return;
        }

        product.addStock(quantity);
        System.out.println("Stock updated. New quantity: " + product.getQuantity());
    }

    // Display all products in inventory
    public void viewInventory() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\nCurrent Inventory:");
        for (Product p : products.values()) {
            System.out.println(p);
        }
    }

    // Calculate total value of inventory
    public double getInventoryValue() {
        double total = 0.0;

        for (Product p : products.values()) {
            total += p.getPrice() * p.getQuantity();
        }

        return total;
    }

    // Return list of products with low stock
    public List<Product> getLowStockProducts(int threshold) {
        List<Product> lowStock = new ArrayList<>();

        for (Product p : products.values()) {
            if (p.getQuantity() <= threshold) {
                lowStock.add(p);
            }
        }

        return lowStock;
    }

    // View statistics summary
    public void viewStatistics() {
        System.out.println("\nInventory Statistics:");

        System.out.println("Total Products: " + products.size());
        System.out.printf("Total Inventory Value: $%.2f%n", getInventoryValue());

        List<Product> lowStock = getLowStockProducts(5);
        System.out.println("Low Stock Products (<=5):");

        if (lowStock.isEmpty()) {
            System.out.println("None");
        } else {
            for (Product p : lowStock) {
                System.out.println(p.getName() + " (Qty: " + p.getQuantity() + ")");
            }
        }
    }
}
