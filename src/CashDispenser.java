public class CashDispenser {
    private double bank;

    public CashDispenser(double initialCash) {
        this.bank = initialCash;
    }

    public synchronized void dispense(double amount) {
        if (amount > bank) {
            System.out.println("Insufficient cash available in the ATM.");
            return;
        }

        bank -= amount;
        System.out.println("Cash dispensed: " + amount);
    }

    public void refill(double amount) {
        bank += amount;
    }

    public double getBank () {
        return bank;
    }
}
