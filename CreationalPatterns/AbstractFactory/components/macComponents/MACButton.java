package AbstractFactory.components.macComponents;

import AbstractFactory.components.UserInterface;

public class MACButton implements UserInterface {
    private String content;

    public MACButton(String content) {
        this.content = content;
    }

    @Override
    public void paint() {
        System.out.println("Rendering a MAC button with content: " + content);
    }

}

