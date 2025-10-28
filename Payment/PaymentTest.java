// File: PaymentTest.java
public class PaymentTest {
    public static void main(String[] args) {
        // PaymentGateway reference -> CreditCardPayment
        PaymentGateway creditCardPayment = new CreditCardPayment();
        creditCardPayment.pay(100.0);
        creditCardPayment.refund(50.0);

        // PaymentGateway reference -> UPIPayment
        PaymentGateway upiPayment = new UPIPayment();
        upiPayment.pay(200.0);
        upiPayment.refund(75.0);
    }
}