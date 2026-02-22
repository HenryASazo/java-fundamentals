// PaymentMethod Interface
public interface PaymentMethod {
    void authorizePayment(double amount); // Method to authorize payment

    void processPayment(double amount); // Method to process payment
}
