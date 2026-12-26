
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inventory = new Inventory();
        OrderService orderService = new OrderService();
        FileStorage storage = new FileStorage();

        // Load saved data when the program starts
        System.out.println("Loading saved data...");
        storage.loadProducts(inventory);
        storage.loadOrders(orderService);

        while (true) {

            System.out.println("\n===== CANTEENQ INVENTORY SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Place Order");
            System.out.println("6. View Order History");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    if (inventory.findById(id) != null) {
                        System.out.println("Product ID already exists!");
                        break;
                    }

                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock Quantity: ");
                    int stock = sc.nextInt();

                    if (price <= 0 || stock < 0) {
                        System.out.println("Invalid price or stock!");
                        break;
                    }

                    inventory.addProduct(
                        new Product(id, name, price, stock)
                    );
                    break;

                case 2:
                    inventory.listProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int increaseId = sc.nextInt();

                    Product increaseProduct =
                        inventory.findById(increaseId);

                    if (increaseProduct != null) {
                        System.out.print("Enter quantity to increase: ");
                        increaseProduct.increaseStock(sc.nextInt());
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int decreaseId = sc.nextInt();

                    Product decreaseProduct =
                        inventory.findById(decreaseId);

                    if (decreaseProduct != null) {
                        System.out.print("Enter quantity to decrease: ");
                        decreaseProduct.decreaseStock(sc.nextInt());
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 5:
                    System.out.print("How many different products in this order? ");
                    int count = sc.nextInt();

                    if (count <= 0) {
                        System.out.println("Invalid number of items!");
                        break;
                    }

                    List<OrderItem> items = new ArrayList<>();

                    for (int i = 1; i <= count; i++) {

                        System.out.println("Enter details for item " + i);

                        System.out.print("Product ID: ");
                        int productId = sc.nextInt();

                        System.out.print("Quantity: ");
                        int quantity = sc.nextInt();

                        Product product = inventory.findById(productId);

                        double purchasePrice =
                            product != null ? product.price : 0;

                        items.add(new OrderItem(
                            productId,
                            quantity,
                            purchasePrice
                        ));
                    }

                    Order newOrder =
                        orderService.placeOrder(items, inventory);

                    if (newOrder != null) {
                        storage.saveProducts(inventory);
                        storage.saveOrders(orderService);
                    }
                    break;

                case 6:
                    orderService.viewOrderHistory();
                    break;

                case 7:
                    storage.saveProducts(inventory);
                    storage.saveOrders(orderService);

                    System.out.println("Thank you for using CanteenQ!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
