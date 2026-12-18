public class Card {
    private final String cardNumber;
    private final String cardPin;

    public Card(String cardNumber, String cardPin) {
        this.cardNumber = cardNumber;
        this.cardPin = cardPin;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public boolean validatePin(String enteredPin) {
        return cardPin.equals(enteredPin);
    }
}
