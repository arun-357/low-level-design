import payment.PaymentStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class OnlineShoppingService {
    private Map<String, User> users = new HashMap<>();
    private Map<String, Product> products = new HashMap<>();
    private Map<String, Order> orders =  new HashMap<>();

    public void registerUser(User user) {
        users.put(user.getId(), user);
    }

    public void addProducts(Product product) {
        products.put(product.getId(), product);
    }

    public void addToCart(User user, Product product, Integer quantity) {
        user.getCart().addItem(product, quantity);
    }

    // payment can be kept outside and order can be in pending state
    public Order placeOrder(User user, PaymentProcessor payment) {
        List<OrderItem> items = user.getCart().getItems();
        double cartValue = user.getCart().cartValue();
        payment.process(cartValue);
        if (payment.getPaymentStatus() == PaymentStatus.FAILURE) {
            System.out.println("Error");
        };
        Order order = new Order(UUID.randomUUID().toString(), user, items);
        order.addPayment(payment);
        orders.put(order.getOrderId(), order);
        user.getCart().getItems().clear();
        return order;
    }

    public void updateOrderStatus(Order order, OrderStatus status) {
        order.setOrderStatus(status);
    }
}
