package behavioral.state;

public class Guitar {
    private GuitarState state;

    public Guitar() { this.state = new TunedState(); } // Початковий стан
    public void setState(GuitarState state) { this.state = state; }

    public void play() { state.playChord(this); }
}
