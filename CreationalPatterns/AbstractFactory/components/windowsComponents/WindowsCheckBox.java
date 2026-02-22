package AbstractFactory.components.windowsComponents;

import AbstractFactory.components.UserInterface;

public class WindowsCheckBox implements UserInterface {
    private String content;

    public WindowsCheckBox(String content) {
        this.content = content;
    }

    @Override
    public void paint() {
        System.out.println("Rendering a Windows check box with content: " + content);
    }

}
