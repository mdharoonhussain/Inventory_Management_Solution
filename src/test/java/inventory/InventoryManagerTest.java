package inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class InventoryManagerTest {

    private InventoryManager manager;

    @BeforeEach
    void setUp() {
        manager = new InventoryManager();
    }

    @Test
    void testAddProduct() {
        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 10);

        double value = manager.getInventoryValue();
        assertEquals(200.0, value);
    }

    @Test
    void testAddInvalidProduct() {
        manager.addProduct("B002", "Cheap Book", "BOOK", 2.0, 10);

        assertEquals(0.0, manager.getInventoryValue());
    }

    @Test
    void testSellProduct() {
        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 10);

        manager.sellProduct("B001", 2, "NONE");

        assertEquals(8, manager.getLowStockProducts(100).get(0).getQuantity());
    }

    @Test
    void testSellInsufficientStock() {
        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 2);

        manager.sellProduct("B001", 5, "NONE");

        // Quantity should remain unchanged
        List<Product> lowStock = manager.getLowStockProducts(10);
        assertEquals(2, lowStock.get(0).getQuantity());
    }

    @Test
    void testAddStock() {
        manager.addProduct("B001", "Java Book", "BOOK", 20.0, 2);

        manager.addStock("B001", 3);

        assertEquals(5, manager.getLowStockProducts(10).get(0).getQuantity());
    }

    @Test
    void testInventoryValue() {
        manager.addProduct("B001", "A", "BOOK", 10.0, 2);
        manager.addProduct("E001", "B", "ELECTRONICS", 50.0, 1);

        assertEquals(70.0, manager.getInventoryValue());
    }

    @Test
    void testLowStockProducts() {
        manager.addProduct("B001", "A", "BOOK", 10.0, 2);
        manager.addProduct("E001", "B", "ELECTRONICS", 50.0, 10);

        List<Product> lowStock = manager.getLowStockProducts(3);
        assertEquals(1, lowStock.size());
        assertEquals("B001", lowStock.get(0).getId());
    }

    @Test
    void testNonExistentProduct() {
        manager.sellProduct("X999", 5, "NONE");
        manager.addStock("X888", 3);

        // nothing crashes = test passes
        assertTrue(true);
    }

    @Test
    void testCompleteWorkflow() {
        manager.addProduct("B001", "Book", "BOOK", 20.0, 10);
        manager.sellProduct("B001", 2, "STUDENT");
        manager.addStock("B001", 5);

        List<Product> lowStock = manager.getLowStockProducts(100);
        assertEquals(13, lowStock.get(0).getQuantity());
    }
}
