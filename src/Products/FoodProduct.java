package Products;

import Products.Product;
import java.time.LocalDate;
import Interface.Expirable;
import Interface.ExpirationDate;

public class FoodProduct extends Product implements Expirable {

    public enum FoodType {
        MILK(5),
        EGG(10),
        HONEY(3),
        OTHER(8);

        private final int threshold;

        FoodType(int threshold) {
            this.threshold = threshold;
        }

        public int getThreshold() {
            return threshold;
        }
    }

    private ExpirationDate expirationDate;
    private FoodType type;

    
    public FoodProduct(String name,
            int quantity,
            String category,
            LocalDate expDate,
            boolean fragile,
            FoodType type) {

        super(name, quantity, category, fragile);
        this.expirationDate = (expDate == null) ? null : new ExpirationDate(expDate);
        this.type = type;
    }

    public FoodProduct(String name,
            int quantity,
            String category,
            boolean fragile,
            FoodType type) {

        super(name, quantity, category, fragile);
        this.expirationDate = null;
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
    public boolean isExpired(LocalDate today) {
    if (expirationDate == null) {
        return false;
    }
    return expirationDate.isExpired(today);
}

    @Override
    public LocalDate getExpirationDate() {
    return expirationDate == null ? null : expirationDate.getDate();
}

    @Override
    public String toString() {
        return super.toString() + " Type: " + type;
    }

    public FoodType getType() {
        return type;
    }
}
