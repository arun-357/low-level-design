public class ATM {
    private final BankingService bank;
    private final CashDispenser atm;

    public ATM(BankingService bank, CashDispenser atm) {
        this.bank = bank;
        this.atm = atm;
    }

    public void authenticate(Card card, String pin) {
        boolean validate = bank.validatePin(card.getCardNumber(), pin);
        if (!validate) System.out.println("Incorrect");
        else System.out.println("Account Validated");
    }

    public double checkBalance(String accountNumber) {
        Account account = bank.getAccount(accountNumber);
        return account.getBalance();
    }

    public void withdraw(String accountNumber, double amount) {
        Account account = bank.getAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        if (atm.getBank() < amount) {
            System.out.println("Insufficient Cash to dispense");
            return;
        }

        new WithdrawTransaction(account, amount).process();
        atm.dispense(amount);
    }

    public void deposit(String accountNumber, double amount) {
        Account account = bank.getAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }
        new DepositTransaction(account, amount).process();
    }
}
