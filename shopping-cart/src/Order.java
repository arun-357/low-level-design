// This is immutable unlike shopping cart

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private User user;
    private OrderStatus orderStatus;

    private List<OrderItem> items;
    private PaymentProcessor paymentProcessor;

    public Order(String orderId, User user, List<OrderItem> items) {
        this.orderId = orderId;
        this.user = user;
        this.items = new ArrayList<>(items);
        this.orderStatus = OrderStatus.PLACED;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public void addPayment(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }
}
