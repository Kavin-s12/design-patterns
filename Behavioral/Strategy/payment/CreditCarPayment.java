package Behavioral.Strategy.payment;

public class CreditCarPayment implements PaymentStrategy{
    private final String cardNumber;
    private final String name;
    private final String expiryDate;
    private final String cvv;

    public CreditCarPayment(String cardNumber, String name, String expiryDate, String cvv){
        this.cardNumber = cardNumber;
        this.name = name;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}
