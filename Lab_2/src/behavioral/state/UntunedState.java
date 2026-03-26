package behavioral.state;

public class UntunedState implements GuitarState {
    public void playChord(Guitar guitar) {
        System.out.println("Гітара звучить фальшиво. Потрібно налаштувати.");
    }
}
