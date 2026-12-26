
import java.util.ArrayList;
import java.util.List;

public class Order {

    enum Status {
        PENDING,
        COMPLETED,
        CANCELLED
    }

    int orderId;
    List<OrderItem> items;
    Status status;

    public Order(int orderId, List<OrderItem> items) {
        this.orderId = orderId;
        this.items = new ArrayList<>(items);
        this.status = Status.PENDING;
        
    }
}
