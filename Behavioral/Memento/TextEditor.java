package Behavioral.Memento;

public class TextEditor {
    private StringBuilder content;

    public TextEditor() {
        this.content = new StringBuilder();
    }

    public void type(String text) {
        content.append(text);
    }

    public String getContent() {
        return content.toString();
    }

    public TextEditorMemento save() {
        return new TextEditorMemento(content.toString());
    }

    public void restore(TextEditorMemento memento) {
        this.content = new StringBuilder(memento.getSavedContent());
    }

}
