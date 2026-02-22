package Behavioral.Mediator.component;

import Behavioral.Mediator.Mediator;

public class CoffePot extends Component{

    public CoffePot(Mediator mediator){
        super(mediator);
    }

    @Override
    public void operation() {

    }

    public void startBrewing(){
        System.out.println("Brewing the coffee..");
    }

    public void stopBrewing(){
        System.out.println("Stopped brewing the coffee.");
    }
}
