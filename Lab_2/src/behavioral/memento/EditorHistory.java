package behavioral.memento;

import java.util.Stack;

public class EditorHistory {
    private Stack<SheetMemento> history = new Stack<>();

    public void save(SheetMusic sheet) { history.push(sheet.save()); }

    public void undo(SheetMusic sheet) {
        if (!history.isEmpty()) {
            sheet.restore(history.pop());
        }
    }
}
