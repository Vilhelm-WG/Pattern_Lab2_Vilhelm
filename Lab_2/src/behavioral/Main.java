package behavioral;

import behavioral.chain.AudioEffect;
import behavioral.chain.Equalizer;
import behavioral.chain.Reverb;
import behavioral.iterator.NoteIterator;
import behavioral.iterator.SheetMusicCollection;
import behavioral.mediator.OrchestraConductor;
import behavioral.mediator.Pianist;
import behavioral.mediator.Violinist;
import behavioral.strategy.*;
import behavioral.observer.*;
import behavioral.state.*;
import behavioral.command.*;
import behavioral.memento.*;
import behavioral.template.ElectronicSong;
import behavioral.template.SongProduction;
import behavioral.visitor.*;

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

        System.out.println("\n=== 6. Iterator (Ітератор) ===");
        SheetMusicCollection melody = new SheetMusicCollection();
        melody.addNote("До"); melody.addNote("Ре"); melody.addNote("Мі");
        NoteIterator iterator = melody.createIterator();
        System.out.print("Читаємо партитуру: ");
        while(iterator.hasNext()) { System.out.print(iterator.nextNote() + " "); }
        System.out.println();

        System.out.println("\n=== 7. Template Method (Шаблонний метод) ===");
        SongProduction myHit = new ElectronicSong();
        myHit.produceSong(); // Алгоритм працює сам

        System.out.println("=== 8. Mediator (Посередник) ===");
        OrchestraConductor conductor = new OrchestraConductor();
        Violinist violinist1 = new Violinist(conductor);
        Pianist pianist1 = new Pianist(conductor);
        conductor.setMusicians(violinist1, pianist1);//
        violinist1.startPlaying(); // Скрипаль каже, що готовий, а диригент керує рештою

        System.out.println("\n=== 9. Chain of Responsibility (Ланцюжок) ===");
        AudioEffect board = new Equalizer();
        board.linkWith(new Reverb()); // Збираємо педалі в ланцюг
        board.process("Чистий звук гітари");

        System.out.println("\n=== 10. Visitor (Відвідувач) ===");
        MusicalElement singleNote = new NoteElement("Ля");
        MusicalElement fullChord = new ChordElement("Am (Ля-мінор)");
        Visitor midiExporter = new MidiExportVisitor();

        // Передаємо експортера у наші елементи
        singleNote.accept(midiExporter);
        fullChord.accept(midiExporter);
    }
}