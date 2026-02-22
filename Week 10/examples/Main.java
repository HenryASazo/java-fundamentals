// Main Class
public class Main {
    public static void main(String[] args) {
        // Create instances of CreditCard and PayPal
        PaymentMethod myCreditCard = new CreditCard();
        PaymentMethod myPayPal = new PayPal();

        // Test CreditCard
        System.out.println("Processing Credit Card Payment:");
        myCreditCard.authorizePayment(100.50); // Authorize $100.50 payment
        myCreditCard.processPayment(100.50); // Process $100.50 payment

        System.out.println(); // Newline for separation

        // Test PayPal
        System.out.println("Processing PayPal Payment:");
        myPayPal.authorizePayment(75.25); // Authorize $75.25 payment
        myPayPal.processPayment(75.25); // Process $75.25 payment
    }
}
