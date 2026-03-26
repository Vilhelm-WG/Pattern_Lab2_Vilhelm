package behavioral.chain;

public class Reverb extends AudioEffect {
    protected String applyEffect(String signal) { return signal + " -> [Реверберація: ефект великого залу]"; }
}
