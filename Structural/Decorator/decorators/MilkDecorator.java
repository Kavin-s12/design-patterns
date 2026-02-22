package Structural.Decorator.decorators;

import Structural.Decorator.Product;

public class MilkDecorator extends ProductDecorator {

    public MilkDecorator(Product product) {
        super(product);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.5; // Adding price for milk
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", with Milk";
    }
}
