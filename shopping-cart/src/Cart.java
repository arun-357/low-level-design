import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cart {
    private Map<String, OrderItem> cart = new HashMap<>();

    public void addItem(Product product, Integer quantity) {
        OrderItem item = cart.get(product.getId());
        if (item != null) {
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            cart.put(product.getId(), new OrderItem(product, quantity));
        }
    }

    public void removeItem(Product product) {
        OrderItem item = cart.get(product.getId());
        if (item != null) {
            cart.remove(product.getId());
        } else {
            System.out.println("No such Item");
        }
    }

    public void updateQuantity(Product product, Integer quantity) {
        OrderItem item = cart.get(product.getId());
        if (item != null) {
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            System.out.println("Please add item in cart");
        }
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(cart.values());
    }

    public double cartValue() {
        return cart.values()
                .stream()
                .map(item -> item.getProduct().getPrice() * item.getQuantity())
                .mapToDouble(Double::doubleValue)
                .sum();
    }
}
