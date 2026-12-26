
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileStorage {

    private final String DATA_FOLDER = "data";
    private final String PRODUCT_FILE = "data/products.txt";
    private final String ORDER_FILE = "data/orders.txt";

    // Create data folder
    private void createFolder() throws IOException {
        Files.createDirectories(Paths.get(DATA_FOLDER));
    }

    // Save products
    public void saveProducts(Inventory inventory) {
        try {
            createFolder();

            BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(PRODUCT_FILE)
            );

            for (Product p : inventory.products) {
                writer.write(p.id + "," + p.name + ","
                        + p.price + "," + p.stockQuantity);
                writer.newLine();
            }

            writer.close();
            System.out.println("Products saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving products: " + e.getMessage());
        }
    }

    // Load products
    public void loadProducts(Inventory inventory) {
        inventory.products.clear();

        Path path = Paths.get(PRODUCT_FILE);

        if (!Files.exists(path)) {
            System.out.println("No saved products found. Starting empty.");
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split(",", 4);

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    double price = Double.parseDouble(data[2]);
                    int stock = Integer.parseInt(data[3]);

                    inventory.addProduct(
                        new Product(id, name, price, stock)
                    );

                } catch (Exception e) {
                    System.out.println("Skipping invalid product record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load products. Starting empty.");
            inventory.products.clear();
        }
    }

    // Save orders
    public void saveOrders(OrderService service) {
        try {
            createFolder();

            BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(ORDER_FILE)
            );

            for (Order order : service.orders) {
                StringBuilder line = new StringBuilder();

                line.append(order.orderId).append(",");
                line.append(order.status.name());

                for (OrderItem item : order.items) {
                    line.append(";")
                        .append(item.productId).append(":")
                        .append(item.quantity).append(":")
                        .append(item.priceAtPurchase);
                }

                writer.write(line.toString());
                writer.newLine();
            }

            writer.close();
            System.out.println("Orders saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    // Load orders
    public void loadOrders(OrderService service) {
        service.orders.clear();
        service.nextOrderId = 1;

        Path path = Paths.get(ORDER_FILE);

        if (!Files.exists(path)) {
            System.out.println("No saved orders found.");
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int maxId = 0;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split(";", -1);
                    String[] header = data[0].split(",", 2);

                    int orderId = Integer.parseInt(header[0]);
                    Order.Status status =
                        Order.Status.valueOf(header[1]);

                    List<OrderItem> items = new ArrayList<>();

                    for (int i = 1; i < data.length; i++) {
                        String[] itemData = data[i].split(":");

                        items.add(new OrderItem(
                            Integer.parseInt(itemData[0]),
                            Integer.parseInt(itemData[1]),
                            Double.parseDouble(itemData[2])
                        ));
                    }

                    Order order = new Order(orderId, items);
                    order.status = status;

                    service.orders.add(order);
                    maxId = Math.max(maxId, orderId);

                } catch (Exception e) {
                    System.out.println("Skipping invalid order record.");
                }
            }

            service.nextOrderId = maxId + 1;

        } catch (IOException e) {
            System.out.println("Could not load orders. Starting empty.");
            service.orders.clear();
        }
    }
}
