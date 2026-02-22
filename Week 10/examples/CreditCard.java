// CreditCard Class
public class CreditCard implements PaymentMethod {
    @Override
    public void authorizePayment(double amount) {
        System.out.println("Credit card payment authorized for $" + amount);
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Credit card payment of $" + amount + " processed.");
    }
}
