package inventory;

public class ProductFactory {

    // Product type constants
    public static final String BOOK_TYPE = "BOOK";
    public static final String ELECTRONICS_TYPE = "ELECTRONICS";

    // Factory method
    public static Product createProduct(String id, String name, String type, double price, int quantity) {

        // Validate product type
        if (!BOOK_TYPE.equals(type) && !ELECTRONICS_TYPE.equals(type)) {
            throw new IllegalArgumentException("Invalid product type: " + type);
        }

        // Apply business rules
        if (BOOK_TYPE.equals(type) && price < 5.0) {
            throw new IllegalArgumentException("Books must have minimum price of $5.00");
        }

        if (ELECTRONICS_TYPE.equals(type) && price < 10.0) {
            throw new IllegalArgumentException("Electronics must have minimum price of $10.00");
        }

        // Return new product instance
        return new Product(id, name, type, price, quantity);
    }
}
