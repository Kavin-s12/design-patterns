package Structural.Composite;

public class Main {
    public static void main(String[] args){
        File file1 = new File("file1.txt");
        File file2 = new File("file2.txt");
        File file3 = new File("file3.txt");
        File file4 = new File("file4.txt");

        Folder folder1 = new Folder("folder1");
        Folder folder2 = new Folder("folder2");

        folder1.addComponent(file1);
        folder2.addComponent(file2);
        folder2.addComponent(file3);
        
        // Nesting: folder1 contains folder2
        folder1.addComponent(folder2);

        Folder root = new Folder("root");
        root.addComponent(folder1);
        root.addComponent(file4);

        // Start with an empty indent
        root.showDetails("");
    }
}
