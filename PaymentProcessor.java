public class PaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("Processing payment of RWF" + amount);
    }

    public void processPayment(double amount, String currency) {
        System.out.println("Processing payment of " + amount + " " + currency);
    }

    public void processPayment(Bitcoin btc) {
        System.out.println("Processing Bitcoin payment");
    }
}
