package Products;

import Products.Product;

public class HouseholdProduct extends Product {

    public enum HouseholdType {
        GLASS(5),
        THERMOS(10),
        KNIFE(3),
        OTHER(8);

        private final int threshold;

        HouseholdType(int threshold) {
            this.threshold = threshold;
        }

        public int getThreshold() {
            return threshold;
        }
    }

    private HouseholdType type;

    public HouseholdProduct(String name, int quantity, String category, boolean fragile, HouseholdType type) {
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

    public HouseholdType getType() {
        return type;
    }

}
