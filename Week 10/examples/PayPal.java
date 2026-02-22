// PayPal Class
public class PayPal implements PaymentMethod {
    @Override
    public void authorizePayment(double amount) {
        System.out.println("PayPal payment authorized for $" + amount);
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("PayPal payment of $" + amount + " processed.");
    }
}
