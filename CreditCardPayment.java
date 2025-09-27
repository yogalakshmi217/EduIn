public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(float amount) {
        System.out.printf("Paid $%.2f using Credit Card.\n", amount);
    }
}
