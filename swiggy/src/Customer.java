import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String id;
    private String name;
    private List<Order> orders;

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.orders = new ArrayList<>();
    }

    public void addOrders(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }
}
