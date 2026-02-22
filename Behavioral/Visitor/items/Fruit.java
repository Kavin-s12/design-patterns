package Behavioral.Visitor.items;

import Behavioral.Visitor.ShoppingCartVisitor;

public class Fruit implements ItemElement{
    private double pricePerKg;
    private double weight;

    public Fruit(double pricePerKg, double weight) {
        this.pricePerKg = pricePerKg;
        this.weight = weight;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public double accept(ShoppingCartVisitor visitor) {
        return visitor.visit(this);
    }



}
