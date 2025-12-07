package inventory;

public class DiscountCalculator {

    // Inner class to hold discount result
    public static class DiscountResult {
        private double discountAmount;
        private String description;

        public DiscountResult(double discountAmount, String description) {
            this.discountAmount = discountAmount;
            this.description = description;
        }

        public double getDiscountAmount() {
            return discountAmount;
        }

        public String getDescription() {
            return description;
        }
    }

    // Main discount calculation method
    public static DiscountResult calculateDiscount(Product product, int quantity, String discountType) {

        double discountAmount = 0.0;
        String description = "No discount applied";

        switch (discountType.toUpperCase()) {

            case "STUDENT":
                if ("BOOK".equals(product.getType())) {
                    discountAmount = product.getPrice() * quantity * 0.10;
                    description = "Student discount: 10% off books";
                } else {
                    description = "Student discount only applies to books";
                }
                break;

            case "BULK":
                if (quantity >= 5) {
                    discountAmount = product.getPrice() * quantity * 0.15;
                    description = "Bulk discount: 15% off for 5+ items";
                } else {
                    description = "Bulk discount requires 5+ items";
                }
                break;

            case "NONE":
            default:
                // No discount
                break;
        }

        return new DiscountResult(discountAmount, description);
    }
}
