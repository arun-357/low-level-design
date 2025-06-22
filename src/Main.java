import payment.UPI;

public class Main {
    public static void main(String[] args) {
        User arun = new User("1", "Arun");
        Product laptop = new Product("1", "Laptop", 1000.0);

        OnlineShoppingService service = new OnlineShoppingService();
        service.registerUser(arun);
        service.addProducts(laptop);

        service.addToCart(arun, laptop, 2);

        System.out.println(arun.getCart().getItems());
        System.out.println(arun.getCart().cartValue());

        PaymentProcessor upi = new PaymentProcessor("1", new UPI("arun@upi"));

        Order arunOrder = service.placeOrder(arun, upi);
        System.out.println(arunOrder.getOrderStatus());
    }
}