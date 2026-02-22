package Behavioral.Visitor;

import Behavioral.Visitor.items.Book;
import Behavioral.Visitor.items.Fruit;

public class ShoppingCartVisitorImpl implements ShoppingCartVisitor{
    @Override
    public double visit(Book book) {
        double cost = book.getPrice();
        // Apply a discount logic: If book is expensive (>50), give $5 discount
        if(cost > 50){
            System.out.println("Applying $5 discount for book");
            cost = cost - 5;
        }
        System.out.println("Book ISBN::" + book.getIsbnNumber() + " cost =" + cost);
        return cost;
    }

    @Override
    public double visit(Fruit fruit) {
        double cost = fruit.getPricePerKg() * fruit.getWeight();
        System.out.println("Fruit cost = " + cost);
        return cost;
    }
}
