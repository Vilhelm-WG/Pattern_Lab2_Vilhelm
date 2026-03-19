package structural;

// Імпортуємо наші класи з підпакетів
import structural.composite.Note;
import structural.composite.Playable;
import structural.composite.Scale;
import structural.decorator.FlatDecorator;
import structural.decorator.SharpDecorator;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Патерн Composite (Компонувальник) ===");

        // Створюємо чисті ноти
        Playable doNote = new Note("До (C)");
        Playable miNote = new Note("Мі (E)");
        Playable solNote = new Note("Соль (G)");

        // Збираємо їх у мажорний акорд
        Scale cMajorChord = new Scale("Акорд До-мажор (C Major)");
        cMajorChord.addNote(doNote);
        cMajorChord.addNote(miNote);
        cMajorChord.addNote(solNote);
        cMajorChord.play();


        System.out.println("\n=== 2. Патерн Decorator (Декоратор) ===");

        // Звичайна нота
        Playable reNote = new Note("Ре (D)");
        reNote.play();

        // Обгортаємо ноту в Дієз
        Playable reSharp = new SharpDecorator(new Note("Ре (D)"));
        reSharp.play();

        // Обгортаємо ноту в Бемоль
        Playable miFlat = new FlatDecorator(new Note("Мі (E)"));
        miFlat.play();


        System.out.println("\n=== Мікс патернів: Гамма з альтерованими нотами ===");
        Scale customScale = new Scale("Фрагмент з дієзами");
        customScale.addNote(doNote);
        customScale.addNote(new SharpDecorator(doNote)); // До-дієз
        customScale.addNote(reNote);
        customScale.play();
    }
}