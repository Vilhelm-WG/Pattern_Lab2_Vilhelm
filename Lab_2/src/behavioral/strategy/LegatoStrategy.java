package behavioral.strategy;

public class LegatoStrategy implements PlayStrategy {
    public void play(String note, String note2) { System.out.println("Граємо плавно і зв'язно (Legato): " + note + " " + note2); }
}
