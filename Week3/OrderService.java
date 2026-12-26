
package CanteenQ;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    // Create a new order
    @Transactional
    public Order createOrder(List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Order items cannot be empty");
        }

        Map<Long, Integer> requiredStock = new HashMap<>();

        // Validate order items
        for (OrderItem item : items) {

            if (item.getProductId() == null || item.getQuantity() <= 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Invalid order item");
            }

            requiredStock.merge(
                    item.getProductId(),
                    item.getQuantity(),
                    Integer::sum
            );
        }

        // Check stock before reducing it
        Map<Long, Product> products = new HashMap<>();

        for (Map.Entry<Long, Integer> entry : requiredStock.entrySet()) {

            Product product = productRepository.findById(entry.getKey())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Product not found"));

            if (product.getStock() < entry.getValue()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Insufficient stock");
            }

            products.put(entry.getKey(), product);
        }

        double total = 0;

        // Reduce stock and calculate total
        for (OrderItem item : items) {

            Product product = products.get(item.getProductId());

            product.setStock(product.getStock() - item.getQuantity());

            item.setPrice(product.getPrice());

            total += product.getPrice() * item.getQuantity();
        }

        Order order = new Order();
        order.setItems(items);
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    // Get order by ID
    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found"));
    }
}
