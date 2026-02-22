package Behavioral.Visitor;

import Behavioral.Visitor.items.Book;
import Behavioral.Visitor.items.Fruit;
import Behavioral.Visitor.items.ItemElement;

public class Main {
    public static void main(String[] args){
        ShoppingCartVisitor visitor = new ShoppingCartVisitorImpl();
        ItemElement[] items = new ItemElement[]{
                new Book(20, "1234"),
                new Book(100, "5678"),
                new Fruit(10, 2),
        };

        double total = 0;

        for(ItemElement item : items){
            total += item.accept(visitor);
        }

        System.out.println("Total cost = " + total);
    }
}
