package Behavioral.Memento;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class History {
    private Deque<TextEditorMemento> stack;

    public History() {
        this.stack = new ArrayDeque<>();
    }

    public void push(TextEditorMemento memento) {
        stack.push(memento);
    }

    public TextEditorMemento pop() {
        return stack.pop();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }
}
