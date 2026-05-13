package Products;

public abstract class Product {

    private static int counter = 100;
    private int id;
    private String name;
    private int quantity;
    private String category;
    private boolean fragility;

    public Product(String name, int quantity, String category, boolean fragility) {
        this.id = counter++;
        this.name = name;
        this.quantity = quantity;
        this.category = category;
        this.fragility = fragility;
    }

    public abstract boolean isLowStock();

    public String getTypeString() {
        return "N/A";
    }

    public boolean isExpired() {
        return false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public boolean getFragility() {
        return fragility;
    }

    
    public void increaseQuantity(int amount) {
    if (amount <= 0) {
        throw new IllegalArgumentException("Increase amount must be positive");
    }
    this.quantity += amount;
}

    @Override
    public String toString() {
        return "ID: " + id + ", Category: " + category + ", Name: " + name + ", Quantity: " + quantity + ", Fragility: " + fragility;
    }
}
