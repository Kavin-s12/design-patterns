package Behavioral.Mediator;

import Behavioral.Mediator.component.Component;

public interface Mediator {
    void notify(Component sender, String event);
}
