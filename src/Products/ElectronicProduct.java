package Products;

import Products.Product;

public class ElectronicProduct extends Product {

    public enum ElectronicType {
        BATTERY(5),
        HEADPHONE(10),
        BULB(3),
        OTHER(8);

        private final int threshold;

        ElectronicType(int threshold) {
            this.threshold = threshold;
        }

        public int getThreshold() {
            return threshold;
        }
    }

    private ElectronicType type;

    public ElectronicProduct(String name,
            int quantity,
            String category,
            boolean fragile,
            ElectronicType type) {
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
        return super.toString() + "Type: " + type;
    }

    public ElectronicType getType() {
        return type;
    }

}
