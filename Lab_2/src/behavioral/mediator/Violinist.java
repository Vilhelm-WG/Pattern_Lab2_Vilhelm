package behavioral.mediator;

public class Violinist extends Musician {
    public Violinist(Conductor conductor) { super(conductor); }
    public void startPlaying() {
        System.out.println("Скрипаль: Я готовий грати вступ.");
        conductor.notify(this, "вступ_готовий");
    }
    public void playMainTheme() { System.out.println("Скрипаль: Грає головну тему."); }
}
