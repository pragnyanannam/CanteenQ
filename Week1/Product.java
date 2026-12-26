
public class Product {

    int id;
    String name;
    double price;
    int stockQuantity;

    public Product(int id, String name, double price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void increaseStock(int amount) {
        if (amount > 0) {
            stockQuantity += amount;
            System.out.println("Stock increased successfully!");
        } else {
            System.out.println("Enter a valid amount.");
        }
    }

    public void decreaseStock(int amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
        } else if (amount > stockQuantity) {
            System.out.println("Error: Not enough stock!");
        } else {
            stockQuantity -= amount;
            System.out.println("Stock decreased successfully!");
        }
    }
}
