package payment;

public class UPI implements PaymentStrategy {
    private String upiId;

    public UPI(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Payment via " + upiId + "for amount " + amount);
        return true;
    }
}
