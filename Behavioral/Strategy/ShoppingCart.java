package Behavioral.Strategy;

import Behavioral.Strategy.payment.PaymentStrategy;

public class ShoppingCart {

    public void checkout(double amount, PaymentStrategy paymentStrategy){
        paymentStrategy.pay(amount);
    }
}
