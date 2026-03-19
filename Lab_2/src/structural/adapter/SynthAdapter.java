package structural.adapter;

import structural.composite.Playable;

// Наш Адаптер. Він реалізує НАШ інтерфейс Playable,
// але всередині себе викликає методи ЧУЖОГО синтезатора, перекладаючи дані.
public class SynthAdapter implements Playable {
    private ThirdPartySynth synth;
    private String noteName;

    public SynthAdapter(ThirdPartySynth synth, String noteName) {
        this.synth = synth;
        this.noteName = noteName;
    }

    @Override
    public void play() {
        // Перекладаємо людську назву ноти у фізичну частоту
        double hz = convertNoteToHz(noteName);
        System.out.print("Адаптер переклав '" + noteName + "' -> ");

        // Викликаємо метод несумісного об'єкта
        synth.playFrequency(hz);
    }

    // Допоміжний метод-перекладач (спрощено для прикладу)
    private double convertNoteToHz(String note) {
        if (note.contains("Ля") || note.contains("A")) return 440.00;
        if (note.contains("До") || note.contains("C")) return 261.63;
        if (note.contains("Ре") || note.contains("D")) return 293.66;
        if (note.contains("Мі") || note.contains("E")) return 329.63;
        return 0.0; // Частота невідома
    }
}