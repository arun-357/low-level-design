import java.util.ArrayList;
import java.util.List;

public class Order {
    private String id;
    private Customer customer;
    private Restaurant restaurant;
    private List<MenuItem> items;
    private OrderStatus status;
    private DeliveryAgent deliveryAgent;

    public Order(String id, Customer customer, Restaurant restaurant, List<MenuItem> items) {
        this.id = id;
        this.customer = customer;
        this.restaurant = restaurant;
        this.items = new ArrayList<>(items);
        this.status = OrderStatus.PLACED;
    }

    public DeliveryAgent getDeliveryAgent() {
        return deliveryAgent;
    }

    public void assignDeliveryAgent(DeliveryAgent agent) {
        this.deliveryAgent = agent;
        agent.assignOrders(this);
    }

    public void updateStatus(OrderStatus status) {
        this.status = status;
        if (status == OrderStatus.COMPLETED || deliveryAgent != null) {
            deliveryAgent.setAvailable(true);
        }
    }
}
