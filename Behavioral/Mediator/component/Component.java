package Behavioral.Mediator.component;

import Behavioral.Mediator.Mediator;

public abstract class Component {
    protected Mediator mediator;

    public Component(Mediator mediator) {
        this.mediator = mediator;
    }

    public abstract void operation();
}
