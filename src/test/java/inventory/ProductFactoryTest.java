package inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductFactoryTest {

    @Test
    void testCreateValidBook() {
        Product book = ProductFactory.createProduct("B001", "Java Book", "BOOK", 15.99, 5);

        assertNotNull(book);
        assertEquals("B001", book.getId());
        assertEquals("Java Book", book.getName());
        assertEquals("BOOK", book.getType());
        assertEquals(15.99, book.getPrice());
        assertEquals(5, book.getQuantity());
    }

    @Test
    void testCreateValidElectronics() {
        Product laptop = ProductFactory.createProduct("E001", "Laptop", "ELECTRONICS", 500.0, 2);

        assertNotNull(laptop);
        assertEquals("E001", laptop.getId());
        assertEquals("Laptop", laptop.getName());
        assertEquals("ELECTRONICS", laptop.getType());
        assertEquals(500.0, laptop.getPrice());
    }

    @Test
    void testBookMinimumPriceValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("B002", "Cheap Book", "BOOK", 3.99, 5);
        });

        assertTrue(exception.getMessage().contains("Books must have minimum price"));
    }

    @Test
    void testElectronicsMinimumPriceValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("E002", "Cheap Earphones", "ELECTRONICS", 5.00, 3);
        });

        assertTrue(exception.getMessage().contains("minimum price"));
    }

    @Test
    void testInvalidProductType() {
        assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("X001", "Invalid", "TOY", 20.0, 2);
        });
    }

    @Test
    void testBoundaryConditions() {
        Product book = ProductFactory.createProduct("B003", "Boundary Book", "BOOK", 5.00, 3);
        assertEquals(5.0, book.getPrice());

        Product electronics = ProductFactory.createProduct("E003", "Boundary Electronics", "ELECTRONICS", 10.00, 3);
        assertEquals(10.0, electronics.getPrice());
    }
}
