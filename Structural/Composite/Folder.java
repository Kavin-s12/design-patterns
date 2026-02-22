package Structural.Composite;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemComponent{
    private final String name;
    private final List<FileSystemComponent> components;

    public Folder(String name){
        this.name = name;
        this.components = new ArrayList<>();
    }

    public void addComponent(FileSystemComponent component){
        components.add(component);
    }

    public void removeComponent(FileSystemComponent component){
        components.remove(component);
    }

    @Override
    public void showDetails(String indent) {
        System.out.println(indent + "Folder: " + name);
        for (FileSystemComponent component : components) {
            component.showDetails(indent + "    ");
        }
    }
}
