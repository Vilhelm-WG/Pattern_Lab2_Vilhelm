package structural.bridge;

public class Piano implements Instrument {
    @Override
    public void playSound(String note) {
        System.out.println("[Піаніно] б'є молоточком по струні: " + note);
    }
}