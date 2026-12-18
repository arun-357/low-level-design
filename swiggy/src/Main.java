import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Customer arun = new Customer("1", "Arun");
        Restaurant seyon = new Restaurant("101", "Seyon");
        DeliveryAgent agent = new DeliveryAgent("201", "Harish");
        MenuItem BhelPuri = new MenuItem("1", "Bhel Puri", 50.0);
        MenuItem Coffee = new MenuItem("2", "Coffee", 35.0);

        FoodDeliveryService service = new FoodDeliveryService();
        service.registerCustomer(arun);
        service.addRestaurants(seyon);
        service.addMenuItem(seyon, BhelPuri);
        service.addMenuItem(seyon, Coffee);
        service.addDeliveryAgent(agent);

        List<MenuItem> items = Arrays.asList(BhelPuri, Coffee);
        Order order1 = service.placeOrder(arun, seyon, items);
        System.out.println("Order Placed, Delivery Agent: " + order1.getDeliveryAgent().getName());

        order1.updateStatus(OrderStatus.OUT_FOR_DELIVERY);
        order1.updateStatus(OrderStatus.COMPLETED);
    }
}