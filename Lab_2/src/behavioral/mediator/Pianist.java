package behavioral.mediator;

public class Pianist extends Musician {
    public Pianist(Conductor conductor) { super(conductor); }
    public void playAccompaniment() { System.out.println("Піаніст: Грає акомпанемент."); }
}
