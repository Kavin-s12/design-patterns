package Structural.Decorator.decorators;

import Structural.Decorator.Product;

public class SugarDecorator extends ProductDecorator {

    public SugarDecorator(Product product) {
        super(product);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.2; // Adding price for sugar
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", with Sugar";
    }
}
