public class Main {
    public static void main(String[] args) {
        BankingService sbi = new BankingService();
        CashDispenser machine = new CashDispenser(1000);
        ATM sbiAtm = new ATM(sbi, machine);

        Account account = new Account("1234", 500);
        Card card = new Card("C1234", "1234");
        sbi.addAccount(account, card);

        sbiAtm.authenticate(card, "1234");
        System.out.println(sbiAtm.checkBalance(account.getAccountNumber()));
        sbiAtm.deposit(account.getAccountNumber(), 500);
        System.out.println(sbiAtm.checkBalance(account.getAccountNumber()));
        sbiAtm.withdraw(account.getAccountNumber(), 1000);
    }
}