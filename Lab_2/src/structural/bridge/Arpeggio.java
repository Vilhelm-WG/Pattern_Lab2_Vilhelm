package structural.bridge;

// Конкретна абстракція: наприклад, перебір нот (Арпеджіо)
public class Arpeggio extends Melody {
    private String[] notes;

    public Arpeggio(Instrument instrument, String... notes) {
        super(instrument);
        this.notes = notes;
    }

    @Override
    public void playMelody() {
        System.out.println("Граємо музичний малюнок (Арпеджіо):");
        for (String note : notes) {
            // Мелодія не знає, ЯК звучить нота, вона просто просить інструмент її зіграти
            instrument.playSound(note);
        }
    }
}