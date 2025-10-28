// File: CreditCardPayment.java
public class CreditCardPayment implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid via Credit Card: " + amount);
    }
    @Override
    public void refund(double amount) {
        System.out.println("Refund to Credit Card: " + amount);
    }
}