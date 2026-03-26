package behavioral.iterator;

import java.util.ArrayList;
import java.util.List;

public class SheetMusicCollection {
    private List<String> notes = new ArrayList<>();

    public void addNote(String note) { notes.add(note); }

    // Створюємо ітератор для цієї колекції
    public NoteIterator createIterator() {
        return new StandardIterator(this);
    }

    public List<String> getNotes() { return notes; }
}
