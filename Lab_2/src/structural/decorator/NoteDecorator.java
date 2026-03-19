package structural.decorator;

import structural.composite.Playable;

// Базовий обгортач для ноти
public abstract class NoteDecorator implements Playable {
    protected Playable wrappedNote;

    public NoteDecorator(Playable note) {
        this.wrappedNote = note;
    }

    @Override
    public void play() {
        wrappedNote.play();
    }
}