package structural.bridge;

public class Violin implements Instrument {
    @Override
    public void playSound(String note) {
        System.out.println("[Скрипка] плавно тягне смичком: " + note);
    }
}