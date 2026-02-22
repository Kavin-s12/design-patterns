package AbstractFactory.components.windowsComponents;

import AbstractFactory.components.UserInterface;

public class WindowsButton implements UserInterface {
    private String content;

    public WindowsButton(String content) {
        this.content = content;
    }

    @Override
    public void paint() {
        System.out.println("Rendering a Windows Button with content: " + content);
    }

}

