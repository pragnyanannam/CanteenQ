
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();

        while (true) {

            System.out.println("\n===== CANTEENQ INVENTORY =====");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock Quantity: ");
                    int quantity = sc.nextInt();

                    if (id <= 0 || price < 0 || quantity < 0) {
                        System.out.println("Invalid product details!");
                    } else if (inventory.findById(id) != null) {
                        System.out.println("Product ID already exists!");
                    } else {
                        Product product = new Product(id, name, price, quantity);
                        inventory.addProduct(product);
                    }
                    break;

                case 2:
                    inventory.listProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    Product p1 = inventory.findById(id);

                    if (p1 != null) {
                        System.out.print("Enter quantity to add: ");
                        int amount = sc.nextInt();
                        p1.increaseStock(amount);
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    Product p2 = inventory.findById(id);

                    if (p2 != null) {
                        System.out.print("Enter quantity to remove: ");
                        int amount = sc.nextInt();
                        p2.decreaseStock(amount);
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using CanteenQ!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
