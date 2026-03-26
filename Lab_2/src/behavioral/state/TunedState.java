package behavioral.state;

public class TunedState implements GuitarState {
    public void playChord(Guitar guitar) {
        System.out.println("Гітара звучить ідеально чисто!");
        // Після довгої гри гітара може розстроїтися
        guitar.setState(new UntunedState());
    }
}
