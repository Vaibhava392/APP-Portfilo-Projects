// File: UPIPayment.java
public class UPIPayment implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Paid via UPI: " + amount);
    }
    @Override
    public void refund(double amount) {
        System.out.println("Refund to UPI: " + amount);
    }
}