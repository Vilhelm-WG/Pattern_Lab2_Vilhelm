package behavioral.template;

public abstract class SongProduction {

    // Шаблонний метод (final, щоб підкласи не зламали послідовність)
    public final void produceSong() {
        compose();
        recordInstruments();
        mix();
        master();
        System.out.println("Пісня готова до релізу!\n");
    }
    private void compose() { System.out.println("1. Написання мелодії та гармонії."); }
    private void master() { System.out.println("4. Фінальний мастеринг треку для стрімінгів."); }

    // Кроки, які підкласи ПОВИННІ реалізувати по-своєму
    protected abstract void recordInstruments();
    protected abstract void mix();
}