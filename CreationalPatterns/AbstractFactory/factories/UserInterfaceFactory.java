package AbstractFactory.factories;

import AbstractFactory.components.UserInterface;

public interface UserInterfaceFactory {
    UserInterface createButton(String content);
    UserInterface createCheckBox(String content);
}
