
import java.util.ArrayList;
import java.util.List;

public class Inventory {

    List<Product> products = new ArrayList<>();

    // Add a new product
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added successfully!");
    }

    // Find a product using its ID
    public Product findById(int id) {
        for (Product product : products) {
            if (product.id == id) {
                return product;
            }
        }
        return null;
    }

    // Display all products
    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\n===== PRODUCT LIST =====");

        for (Product product : products) {
            System.out.println("ID: " + product.id);
            System.out.println("Name: " + product.name);
            System.out.println("Price: Rs." + product.price);
            System.out.println("Stock: " + product.stockQuantity);
            System.out.println("------------------------");
        }
    }
}
