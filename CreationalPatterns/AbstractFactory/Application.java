package AbstractFactory;

import AbstractFactory.components.UserInterface;
import AbstractFactory.factories.UserInterfaceFactory;

public class Application {
    private final UserInterfaceFactory uiFactory;

    public Application(UserInterfaceFactory uiFactory){
        this.uiFactory = uiFactory;
    }

    public void render() {
        // The Application doesn't know if it's creating a Windows or Mac button.
        // It just asks the factory.
        UserInterface button = uiFactory.createButton("Submit");
        UserInterface checkBox = uiFactory.createCheckBox("I agree to Terms");

        button.paint();
        checkBox.paint();
    }
}
