public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(float amount) {
        System.out.printf("Paid $%.2f using PayPal.\n", amount);
    }
}
