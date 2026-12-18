package payment;

public class UPI implements PaymentStartegy {
    private String upiId;

    public UPI(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Payment via " + upiId + "for amount " + amount);
        return true;
    }
}
