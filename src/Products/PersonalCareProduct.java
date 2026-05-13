package Products;

import Products.Product;

public class PersonalCareProduct extends Product {

    public enum PersonalCareType {
        DEODORANT(5),
        SHAMPOO(10),
        MOISTURIZER(3),
        OTHER(8);

        private final int threshold;

        PersonalCareType(int threshold) {
            this.threshold = threshold;
        }

        public int getThreshold() {
            return threshold;
        }
    }

    private PersonalCareType type;

    public PersonalCareProduct(String name, int quantity, String category, boolean fragile, PersonalCareType type) {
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

    public PersonalCareType getType() {
        return type;
    }

}
