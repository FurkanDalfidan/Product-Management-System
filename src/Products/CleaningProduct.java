package Products;

import Products.Product;

public class CleaningProduct extends Product {

    public enum CleaningType {
        BLEACH(5),
        DEGREASER(10),
        LAUNDRY_DETERGENT(3),
        OTHER(8);

        private final int threshold;

        CleaningType(int threshold) {
            this.threshold = threshold;
        }

        public int getThreshold() {
            return threshold;
        }
    }

    private CleaningType type;

    public CleaningProduct(String name, int quantity, String category, boolean fragile, CleaningType type) {
        super(name, quantity, category, fragile);
        this.type = type;
    }

    @Override
    public boolean isLowStock() {
        return getQuantity() < type.getThreshold();
    }

    @Override
    public String getTypeString() {
        return type.toString();
    }

    @Override
    public String toString() {
        return super.toString() + " Type: " + type;
    }

    public CleaningType getType() {
        return type;
    }

}
