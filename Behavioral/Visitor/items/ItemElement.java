package Behavioral.Visitor.items;

import Behavioral.Visitor.ShoppingCartVisitor;

public interface ItemElement {
    double accept(ShoppingCartVisitor visitor);

}

