package Behavioral.Strategy;

import Behavioral.Strategy.payment.CreditCarPayment;
import Behavioral.Strategy.payment.UPIPayment;

public class Main {
    public static void main(String[] args){
        ShoppingCart cart = new ShoppingCart();
        
        // Strategy 1: Credit Card
        cart.checkout(100, new CreditCarPayment("1234567890", "John Doe","12/28","111"));

        // Strategy 2: UPI
        cart.checkout(200, new UPIPayment("upi123@bank.com"));
    }
}
