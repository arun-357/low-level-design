import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FoodDeliveryService {
    private List<Customer> customers = new ArrayList<>();
    private List<Restaurant> restaurants = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();
    private List<DeliveryAgent> deliveryAgents = new ArrayList<>();

    public void registerCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addRestaurants(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    public void addDeliveryAgent(DeliveryAgent agent) {
        deliveryAgents.add(agent);
    }

    public void addMenuItem(Restaurant restaurant, MenuItem item) {
        restaurant.addItems(item);
    }

    public Order placeOrder(Customer customer, Restaurant restaurant, List<MenuItem> items) {
        Order order = new Order(UUID.randomUUID().toString(), customer, restaurant, items);
        assignAgent(order);
        orders.add(order);
        customer.addOrders(order);
        return order;
    }

    public void assignAgent(Order order) {
        for (DeliveryAgent agent: deliveryAgents) {
            if (agent.isAvailable()) {
                order.assignDeliveryAgent(agent);
                return;
            }
        }
    }

    public void updateOrderStatus(Order order, OrderStatus status) {
        order.updateStatus(status);
    }
}
