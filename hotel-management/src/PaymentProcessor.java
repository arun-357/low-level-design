import payment.PaymentStartegy;
import payment.PaymentStatus;

public class PaymentProcessor {
    private String paymentId;
    private PaymentStartegy paymentStartegy;
    private PaymentStatus paymentStatus;

    public PaymentProcessor(String paymentId, PaymentStartegy paymentStartegy) {
        this.paymentId = paymentId;
        this.paymentStartegy = paymentStartegy;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public void process(double amount) {
        try {
            paymentStartegy.processPayment(amount);
            paymentStatus = PaymentStatus.COMPLETED;
        } catch (Exception e) {
            paymentStatus = PaymentStatus.FAILED;
        }
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
}
