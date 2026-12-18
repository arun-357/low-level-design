public class PaymentProcessor {
    public boolean processPayment(Payment payment, int amountDue) {
        return payment.getAmount() >= amountDue;
    }

    public int calculateChange(Payment payment, int amountDue) {
        return payment.getAmount() - amountDue;
    }
}
