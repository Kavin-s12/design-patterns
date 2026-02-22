package Behavioral.Memento;

public class TextEditorMemento {
    private final String savedContent;

    public TextEditorMemento(String content) {
        this.savedContent = content;
    }

    public String getSavedContent() {
        return savedContent;
    }
}
