public class LegacyPaymentAdapter implements PaymentProcessor {
    private LegacyPaymentSystem legacySystem = new LegacyPaymentSystem();

    @Override
    public void pay(double amount) {
        legacySystem.processPayment(amount);
    }
}
