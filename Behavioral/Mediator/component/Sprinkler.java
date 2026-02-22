package Behavioral.Mediator.component;

import Behavioral.Mediator.Mediator;

public class Sprinkler extends Component{
    public Sprinkler(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void operation() {

    }

    public void turnOn(){
        System.out.println("Sprinkler is turning on.");
    }

    public void turnOff(){
        System.out.println("Sprinkler is turning off.");
    }

}
