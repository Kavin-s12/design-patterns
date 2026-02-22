package AbstractFactory.factories;

import AbstractFactory.components.macComponents.*;

public class MACUIFactory implements UserInterfaceFactory{
    @Override
    public MACButton createButton(String content) {
        return new MACButton(content);
    }

    @Override
    public MACCheckBox createCheckBox(String content) {
        return new MACCheckBox(content);
    }

}
