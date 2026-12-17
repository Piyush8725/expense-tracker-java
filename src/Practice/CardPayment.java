package Practice;

public class CardPayment implements PaymentMethod {
    private final String lastFourDigit;

    public CardPayment(String lastFourDigit) {
        this.lastFourDigit = lastFourDigit;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " Via Card (" + lastFourDigit + ")");
    }
}
