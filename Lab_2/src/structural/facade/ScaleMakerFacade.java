package structural.facade;

// Імпортуємо всі потрібні деталі з інших пакунків
import structural.composite.Note;
import structural.composite.Playable;
import structural.composite.Scale;
import structural.decorator.FlatDecorator;

public class ScaleMakerFacade {

    // Метод 1: Створення простої мажорної гами
    public Playable makeCMajorScale() {
        Scale cMajor = new Scale("Гамма До-мажор (C Major)");
        cMajor.addNote(new Note("До (C)"));
        cMajor.addNote(new Note("Ре (D)"));
        cMajor.addNote(new Note("Мі (E)"));
        cMajor.addNote(new Note("Фа (F)"));
        cMajor.addNote(new Note("Соль (G)"));
        cMajor.addNote(new Note("Ля (A)"));
        cMajor.addNote(new Note("Сі (B)"));
        cMajor.addNote(new Note("До (C) - Октава"));
        return cMajor;
    }
    public Playable makeCMinorScale() {
        Scale cMinor = new Scale("Гамма натуральний До-мінор (C Minor)");
        cMinor.addNote(new Note("До (C)"));
        cMinor.addNote(new Note("Ре (D)"));

        // 3 ступінь (Мі) стає Мі-бемолем
        cMinor.addNote(new FlatDecorator(new Note("Мі (E)")));

        cMinor.addNote(new Note("Фа (F)"));
        cMinor.addNote(new Note("Соль (G)"));

        // 6 і 7 ступені (Ля і Сі) стають бемолями
        cMinor.addNote(new FlatDecorator(new Note("Ля (A)")));
        cMinor.addNote(new FlatDecorator(new Note("Сі (B)")));

        cMinor.addNote(new Note("До (C) - Октава"));
        return cMinor;
    }

}