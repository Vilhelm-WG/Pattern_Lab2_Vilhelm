package structural.composite;

import java.util.ArrayList;
import java.util.List;

// Гамма або Акорд (Композит, який містить інші ноти)
public class Accord implements Playable {
    private String scaleName;
    private List<Playable> notes = new ArrayList<>();

    public Accord(String scaleName) {
        this.scaleName = scaleName;
    }

    public void addNote(Playable note) {
        notes.add(note);
    }

    @Override
    public void play() {
        System.out.println("\n--- Відтворюється: " + scaleName + " ---");
        for (Playable note : notes) {
            note.play();
        }
        System.out.println("-----------------------------------");
    }
}