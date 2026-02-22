package Behavioral.Memento;

public class Main {
    public static void main(String[] args){
        TextEditor editor = new TextEditor();
        History history = new History();

        // 1. Type "Hello" and SAVE
        editor.type("Hello");
        history.push(editor.save());
        System.out.println("Current content: " + editor.getContent());

        // 2. Type ", World!" and SAVE
        editor.type(", World!");
        history.push(editor.save());
        System.out.println("Current content: " + editor.getContent());

        // 3. Type " mistake" (DO NOT SAVE)
        editor.type(" mistake");
        System.out.println("Current content: " + editor.getContent());

        // 4. Undo (Restore to last save: "Hello, World!")
        if (!history.isEmpty()) {
            editor.restore(history.pop());
            System.out.println("Restored content: " + editor.getContent());
        }

        // 5. Undo (Restore to previous save: "Hello")
        if (!history.isEmpty()) {
            editor.restore(history.pop());
            System.out.println("Restored content: " + editor.getContent());
        }
    }
}
