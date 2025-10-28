// File: PaymentGateway.java
public interface PaymentGateway {
    void pay(double amount);
    void refund(double amount);
}
