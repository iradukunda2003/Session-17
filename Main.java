public class Main {
  public static void main(String[] args) {
    PaymentProcessor processor = new PaymentProcessor();

    processor.processPayment(100.0);

    processor.processPayment(150.0, "RWF");

    Bitcoin btc = new Bitcoin();
    processor.processPayment(btc);
  }
}