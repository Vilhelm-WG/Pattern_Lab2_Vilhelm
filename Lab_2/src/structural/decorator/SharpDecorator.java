package structural.decorator;

import structural.composite.Playable;

// Підвищення на півтона (Дієз)
public class SharpDecorator extends NoteDecorator {
    public SharpDecorator(Playable note) {
        super(note);
    }

    @Override
    public void play() {
        System.out.print("[Дієз ♯] Підвищено -> ");
        super.play();
    }
}