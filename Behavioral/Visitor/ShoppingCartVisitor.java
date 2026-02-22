package Behavioral.Visitor;

import Behavioral.Visitor.items.Book;
import Behavioral.Visitor.items.Fruit;

public interface ShoppingCartVisitor {
    double visit(Book book);
    double visit(Fruit fruit);
}
