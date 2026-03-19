package structural.decorator;

import structural.composite.Playable;

// Зниження на півтона (Бемоль)
public class FlatDecorator extends NoteDecorator {
    public FlatDecorator(Playable note) {
        super(note);
    }

    @Override
    public void play() {
        System.out.print("[Бемоль ♭] Знижено -> ");
        super.play();
    }
}