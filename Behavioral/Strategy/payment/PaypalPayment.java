package Behavioral.Strategy.payment;

public class PaypalPayment implements PaymentStrategy{
    private final String email;
    private final String password;

    public PaypalPayment(String email, String password){
        this.email = email;
        this.password = password;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Paypal.");
    }

}
