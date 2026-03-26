package behavioral.strategy;

public class StaccatoStrategy implements PlayStrategy {
    public void play(String note, String note2) { System.out.println("Граємо різко і коротко (Staccato): " + note + " "+ note2); }
}


