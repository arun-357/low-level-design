import payment.PaymentStatus;
import payment.PaymentStrategy;

public class PaymentProcessor {
    private String id;
    private PaymentStatus paymentStatus;
    private PaymentStrategy paymentStrategy;

    public PaymentProcessor(String id, PaymentStrategy paymentStrategy) {
        this.id = id;
        this.paymentStrategy = paymentStrategy;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public void process(double amount) {
        try {
            paymentStrategy.pay(amount);
            this.paymentStatus = PaymentStatus.SUCCESS;
        } catch (Exception e) {
            this.paymentStatus = PaymentStatus.FAILURE;
        }
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
}
