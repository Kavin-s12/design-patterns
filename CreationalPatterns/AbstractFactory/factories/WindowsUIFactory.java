package AbstractFactory.factories;

import AbstractFactory.components.windowsComponents.WindowsButton;
import AbstractFactory.components.windowsComponents.WindowsCheckBox;

public class WindowsUIFactory implements UserInterfaceFactory{
    @Override
    public WindowsButton createButton(String content) {
        return new WindowsButton(content);
    }

    @Override
    public WindowsCheckBox createCheckBox(String content) {
        return new WindowsCheckBox(content);
    }

}

