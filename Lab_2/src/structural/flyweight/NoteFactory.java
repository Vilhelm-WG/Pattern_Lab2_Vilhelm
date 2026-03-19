package structural.flyweight;

import structural.composite.Note;
import structural.composite.Playable;

import java.util.HashMap;
import java.util.Map;

public class NoteFactory {
    // Тут ми будемо зберігати (кешувати) вже створені ноти
    private static final Map<String, Playable> noteCache = new HashMap<>();

    public static Playable getNote(String name) {
        Playable note = noteCache.get(name);

        // Якщо такої ноти ще немає в пам'яті — створюємо її
        if (note == null) {
            System.out.println("[Flyweight Factory] -> Виділяємо пам'ять для нової ноти: " + name);
            note = new Note(name);
            noteCache.put(name, note);
        }

        // Якщо вона вже є — просто повертаємо існуючу
        return note;
    }
}