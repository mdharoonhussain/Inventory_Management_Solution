package inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorTest {

    private Product book;
    private Product electronics;

    @BeforeEach
    void setUp() {
        book = ProductFactory.createProduct("B001", "Test Book", "BOOK", 20.0, 10);
        electronics = ProductFactory.createProduct("E001", "Test Electronics", "ELECTRONICS", 100.0, 10);
    }

    @Test
    void testStudentDiscountOnBooks() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 2, "STUDENT");

        assertEquals(4.0, result.getDiscountAmount()); // 20 * 2 * 10%
        assertTrue(result.getDescription().contains("Student discount"));
    }

    @Test
    void testStudentDiscountOnElectronics() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(electronics, 2, "STUDENT");

        assertEquals(0.0, result.getDiscountAmount());
        assertTrue(result.getDescription().contains("books"));
    }

    @Test
    void testBulkDiscountValid() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 5, "BULK");

        assertEquals(15.0, result.getDiscountAmount()); // 20 * 5 * 15%
        assertTrue(result.getDescription().contains("15%"));
    }

    @Test
    void testBulkDiscountInvalid() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 3, "BULK");

        assertEquals(0.0, result.getDiscountAmount());
        assertTrue(result.getDescription().contains("requires"));
    }

    @Test
    void testNoDiscount() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 2, "NONE");

        assertEquals(0.0, result.getDiscountAmount());
        assertTrue(result.getDescription().contains("No discount"));
    }

    @Test
    void testBoundaryConditions() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 5, "BULK");

        assertEquals(15.0, result.getDiscountAmount());
    }

    @Test
    void testDiscountCalculationAccuracy() {
        DiscountCalculator.DiscountResult s1 =
                DiscountCalculator.calculateDiscount(book, 2, "STUDENT");
        assertEquals(4.00, s1.getDiscountAmount()); // 20 * 2 * 10%

        DiscountCalculator.DiscountResult s2 =
                DiscountCalculator.calculateDiscount(electronics, 5, "BULK");
        assertEquals(75.0, s2.getDiscountAmount()); // 100 * 5 * 15%
    }
}
