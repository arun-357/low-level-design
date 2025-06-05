import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BankingService {
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();
    private final Map<String, Card> cards = new ConcurrentHashMap<>();

    public void addAccount(Account account, Card card) {
        accounts.put(account.getAccountNumber(), account);
        cards.put(card.getCardNumber(), card);
    }

    public boolean validatePin(String cardNumber, String pin) {
        return cards.get(cardNumber).validatePin(pin);
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
}
