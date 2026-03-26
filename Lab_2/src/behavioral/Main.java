package behavioral;

import behavioral.strategy.*;
import behavioral.observer.*;
import behavioral.state.*;
import behavioral.command.*;
import behavioral.memento.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Strategy (Стратегія) ===");
        Musician violinist = new Musician();
        violinist.setStrategy(new LegatoStrategy());
        violinist.performNote("До", "Ре");
        violinist.setStrategy(new StaccatoStrategy());
        violinist.performNote("Ре", "Мі");

        System.out.println("\n=== 2. Observer (Спостерігач) ===");
        Metronome metronome = new Metronome();
        metronome.subscribe(new Drummer());
        metronome.subscribe(new Guitarist());
        metronome.nextBeat(); // Такт 1
        metronome.nextBeat(); // Такт 2

        System.out.println("\n=== 3. State (Стан) ===");
        Guitar myGuitar = new Guitar();
        myGuitar.play(); // Грає чисто і розстроюється
        myGuitar.play(); // Вже фальшивить

        System.out.println("\n=== 4. Command (Команда) ===");
        Sequencer logicPro = new Sequencer();
        logicPro.recordCommand(new PlayNoteCommand("Мі"));
        logicPro.recordCommand(new PlayNoteCommand("Соль"));
        logicPro.playTrack();

        System.out.println("\n=== 5. Memento (Зберігач) ===");
        SheetMusic sheet = new SheetMusic();
        EditorHistory history = new EditorHistory();

        sheet.addNote("До");
        history.save(sheet); // Зберегли стан

        sheet.addNote("Ре"); // Додали випадкову ноту
        sheet.show(); // До Ре

        System.out.println("Робимо Undo...");
        history.undo(sheet);
        sheet.show(); // Знову тільки До
    }
}