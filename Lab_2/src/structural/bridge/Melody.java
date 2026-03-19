package structural.bridge;

// Абстракція (Abstraction): Музична форма, яка містить посилання на інструмент
public abstract class Melody {
    protected Instrument instrument; // Це і є наш "Міст"

    public Melody(Instrument instrument) {
        this.instrument = instrument;
    }

    // Дозволяємо змінити інструмент прямо під час виконання програми
    public void setInstrument(Instrument instrument) {
        this.instrument = instrument;
    }

    public abstract void playMelody();
}