package Practice;

public class Main {
    static void processCheckout(PaymentMethod method, double amount) {
        System.out.println("Starting Checkout.......");
        method.pay(amount);
        System.out.println("Checkout complete/.");
    }

    public static void main(String[] args) {
        PaymentMethod upi = new UpiPayment("hello@1234");
        PaymentMethod card = new CardPayment("1341");

        processCheckout(upi, 100);
        processCheckout(card, 500);
    }
}
