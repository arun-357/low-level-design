package payment;

public class Cash implements PaymentStartegy {
    @Override
    public boolean processPayment(double amount){
        System.out.println("Processing cash payment of $" + amount);
        return true;
    }
}
