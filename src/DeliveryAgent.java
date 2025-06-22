import java.util.ArrayList;
import java.util.List;

public class DeliveryAgent {
    private String id;
    private String name;
    private boolean isAvailable = true;
    private List<Order> orders;

    public DeliveryAgent(String id, String name) {
        this.id = id;
        this.name = name;
        this.orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void assignOrders(Order order) {
        orders.add(order);
        isAvailable = false;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
