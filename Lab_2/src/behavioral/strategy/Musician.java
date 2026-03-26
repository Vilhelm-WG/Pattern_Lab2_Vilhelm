package behavioral.strategy;

public class Musician {
    private PlayStrategy strategy;

    public void setStrategy(PlayStrategy strategy) {
        this.strategy = strategy;
    }

    public void performNote(String note, String note2) {
        if (strategy == null) {
            System.out.println("Музикант не знає, як грати!");
        } else {
            strategy.play(note, note2);
        }
    }
}
