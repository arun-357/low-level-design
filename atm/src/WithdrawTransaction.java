public class WithdrawTransaction extends Transaction {

    public WithdrawTransaction(Account account, double amount) {
        super(account, amount);
    }

    @Override
    public boolean process(){
        return account.debit(amount);
    }
}
