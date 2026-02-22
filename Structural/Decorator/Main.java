package Structural.Decorator;

import Structural.Decorator.decorators.MilkDecorator;
import Structural.Decorator.decorators.SugarDecorator;

public class Main {
    public static void main(String[] args) {
        // Create a basic coffee
        Product coffee = new Coffee(2.5, "Simple Coffee");
        System.out.println("Description: " + coffee.getDescription() + ", Price: $" + coffee.getPrice());

        // Decorate with Milk
        Product milkCoffee = new MilkDecorator(coffee);
        System.out.println("Description: " + milkCoffee.getDescription() + ", Price: $" + milkCoffee.getPrice());

        // Decorate with Sugar
        Product sugarMilkCoffee = new SugarDecorator(milkCoffee);
        System.out.println("Description: " + sugarMilkCoffee.getDescription() + ", Price: $" + sugarMilkCoffee.getPrice());

        // Decorate a new coffee directly with Sugar
        Product simpleSugarCoffee = new SugarDecorator(new Coffee(2.0, "Espresso"));
        System.out.println("Description: " + simpleSugarCoffee.getDescription() + ", Price: $" + simpleSugarCoffee.getPrice());

        // Decorate a new coffee with Milk and then Sugar
        Product complexCoffee = new SugarDecorator(new MilkDecorator(new Coffee(3.0, "Latte Base")));
        System.out.println("Description: " + complexCoffee.getDescription() + ", Price: $" + complexCoffee.getPrice());
    }

}
