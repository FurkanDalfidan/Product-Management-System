package Products;

import Products.Product;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class ProductManager {

    private final List<Product> products;

    public ProductManager() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product newProduct) {

        for (Product existing : products) {

            if (!existing.getName().equalsIgnoreCase(newProduct.getName())) {
                continue;
            }

            LocalDate existingDate = getExpirationDate(existing);
            LocalDate newDate = getExpirationDate(newProduct);

            if ((existingDate == null && newDate == null)
                    || (existingDate != null && existingDate.equals(newDate))) {

                existing.increaseQuantity(newProduct.getQuantity());
                return;
            }
        }

        products.add(newProduct);
    }

    public Product searchById(int id) {
        return searchRecursive(id, 0);
    }

    private Product searchRecursive(int id, int index) {
        if (index >= products.size()) {
            return null;
        }

        Product current = products.get(index);
        if (current.getId() == id) {
            return current;
        }

        return searchRecursive(id, index + 1);
    }

    public boolean deleteById(int id) {
        Product target = searchById(id);
        if (target == null) {
            return false;
        }
        products.remove(target);
        return true;
    }

    public String displayAll() {
        StringBuilder builder = new StringBuilder();
        displayRecursive(0, builder);
        return builder.toString();
    }

    private void displayRecursive(int index, StringBuilder builder) {
        if (index >= products.size()) {
            return;
        }

        builder.append(products.get(index)).append("\n");
        displayRecursive(index + 1, builder);
    }

    private LocalDate getExpirationDate(Product product) {

        if (product instanceof FoodProduct) {
            FoodProduct food = (FoodProduct) product;
            if (food.getExpirationDate() != null) {
                return food.getExpirationDate();
            }
        }

        return null;
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

}
