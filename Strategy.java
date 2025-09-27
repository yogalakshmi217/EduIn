public class strategy {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.setStrategy(new CreditCardPayment());
        processor.processPayment(100.50f);
        processor.setStrategy(new PayPalPayment());
        processor.processPayment(75.25f);
    }
}
