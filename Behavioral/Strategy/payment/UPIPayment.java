package Behavioral.Strategy.payment;

public class UPIPayment implements PaymentStrategy{
    private final String upiID;

    public UPIPayment(String upiID){
        this.upiID = upiID;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }

}
