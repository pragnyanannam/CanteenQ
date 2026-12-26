
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {

    List<Order> orders = new ArrayList<>();
    int nextOrderId = 1;

    public Order placeOrder(List<OrderItem> items, Inventory inventory) {

        if (items == null || items.isEmpty()) {
            System.out.println("Order cannot be empty!");
            return null;
        }

        Map<Integer, Integer> requiredStock = new HashMap<>();

        // Check all requested quantities first
        for (OrderItem item : items) {

            if (item.quantity <= 0) {
                System.out.println("Invalid quantity!");
                return null;
            }

            Product product = inventory.findById(item.productId);

            if (product == null) {
                System.out.println("Product not found: " + item.productId);
                return null;
            }

            requiredStock.put(
                item.productId,
                requiredStock.getOrDefault(item.productId, 0) + item.quantity
            );
        }

        // Verify stock before changing anything
        for (Map.Entry<Integer, Integer> entry : requiredStock.entrySet()) {

            Product product = inventory.findById(entry.getKey());

            if (product.stockQuantity < entry.getValue()) {
                System.out.println("Order rejected! Insufficient stock for "
                        + product.name);
                return null;
            }
        }

        // Reduce stock only after every item passes
        for (Map.Entry<Integer, Integer> entry : requiredStock.entrySet()) {
            Product product = inventory.findById(entry.getKey());
            product.stockQuantity -= entry.getValue();
        }

        Order order = new Order(nextOrderId++, items);
        order.status = Order.Status.COMPLETED;
        orders.add(order);

        System.out.println("Order placed successfully!");
        return order;
    }

    public void viewOrderHistory() {

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        for (Order order : orders) {
            System.out.println("Order ID: " + order.orderId);
            System.out.println("Status: " + order.status);

            for (OrderItem item : order.items) {
                System.out.println("Product ID: " + item.productId
                        + ", Quantity: " + item.quantity
                        + ", Price: Rs." + item.priceAtPurchase);
            }

            System.out.println("--------------------");
        }
    }
}
