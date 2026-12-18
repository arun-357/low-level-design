public class DepositTransaction extends Transaction {

    public DepositTransaction(Account account, double amount) {
        super(account, amount);
    }

    @Override
    public boolean process() {
        account.credit(amount);
        return true;
    }
}
