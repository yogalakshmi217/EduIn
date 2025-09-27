public class Pay {
    public static void main(String[] args) {
        PaymentProcessor processor = new LegacyPaymentAdapter();
        processor.pay(100.00);
    }
}
