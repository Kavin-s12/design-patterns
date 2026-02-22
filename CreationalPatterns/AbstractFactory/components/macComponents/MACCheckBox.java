package AbstractFactory.components.macComponents;

import AbstractFactory.components.UserInterface;

public class MACCheckBox implements UserInterface {
    private String content;

    public MACCheckBox(String content) {
        this.content = content;
    }

    @Override
    public void paint() {
        System.out.println("Rendering a MAC check box with content: " + content);
    }

}
